// Sinh file spec Markdown cho từng task, nhóm theo đợt, từ data.js.
// Cách dùng: node build_spec_md.js [thư mục ra] [danh sách đợt]
//   node build_spec_md.js ../spec 1,2,3
// Thư mục của từng đợt (giai-doan-N/) bị xoá và sinh lại toàn bộ; không sửa tay file trong đó.

const fs = require("fs");
const path = require("path");
const { PHAN_HE, UC } = require("./data.js");

const OUT = path.resolve(process.argv[2] || path.join(__dirname, "../spec"));
const DOTS = (process.argv[3] || "1,2,3").split(",").map(Number);

const DOT_NAME = {
  1: "Nền tảng và tài khoản",
  2: "Thiết bị, danh mục và mượn – trả",
  3: "Bảo trì, kiểm kê và báo cáo",
};

const byId = Object.fromEntries(UC.map(u => [u.id, u]));
const phByMa = Object.fromEntries(PHAN_HE.map(p => [p.ma, p]));
const depsOf = u => (u.deps.match(/(UC|T)-\d+/g) || []);

const slug = s => s.normalize("NFD").replace(/[̀-ͯ]/g, "").replace(/đ/g, "d").replace(/Đ/g, "D")
  .toLowerCase().replace(/[^a-z0-9]+/g, "-").replace(/^-|-$/g, "").slice(0, 60).replace(/-+$/, "");
const fileOf = u => `${u.id}-${slug(u.name)}.md`;
const inScope = u => DOTS.includes(u.dot);

// Link tương đối từ file spec của task `from` tới task `to`
function linkTask(id, fromDot) {
  const t = byId[id];
  if (!t) return `${id} (không có trong data.js)`;
  const label = `${id} ${t.name}`;
  if (!inScope(t)) return `${label} (đợt ${t.dot}, chưa có file spec)`;
  const rel = t.dot === fromDot ? fileOf(t) : `../giai-doan-${t.dot}/${fileOf(t)}`;
  return `[${label}](${rel})`;
}
const esc = s => String(s || "—").replace(/\|/g, "\\|");
const list = (arr, prefix = "-") => arr.length ? arr.map((s, i) => `${prefix === "1." ? `${i + 1}.` : prefix} ${s}`).join("\n") : "Không có.";

const usedBy = {};
UC.forEach(u => depsOf(u).forEach(d => (usedBy[d] = usedBy[d] || []).push(u.id)));

function renderTask(u) {
  const ph = phByMa[u.ph];
  const deps = depsOf(u);
  const later = deps.filter(d => byId[d] && byId[d].dot > u.dot);
  const tests = [
    ...u.ac.map(a => `Tiêu chí nghiệm thu: ${a}`),
    ...u.alt.map(a => `Ngoại lệ: ${a}`),
  ];
  if (u.screen && u.screen !== "—")
    tests.push("Phân quyền: vai trò khác và người chưa đăng nhập bị chặn; thao tác ghi dữ liệu thiếu quyền bị từ chối.");

  return `# ${u.id}: ${u.name}

| | |
| --- | --- |
| Phân hệ | ${ph.ma}. ${esc(ph.ten)} |
| Module | \`${ph.module}\` |
| Tác nhân | ${esc(u.actor)} |
| Loại | ${esc(u.loai)} |
| Đợt | ${u.dot} – ${DOT_NAME[u.dot]} |
| Màn hình | ${esc(u.screen)} |
| Bảng dữ liệu | ${esc(u.tables)} |

## Phụ thuộc

${deps.length ? list(deps.map(d => linkTask(d, u.dot))) : "Không có."}
${later.length ? `
> **Chú ý:** task này phụ thuộc ${later.join(", ")} thuộc đợt sau. Trưởng nhóm cần quyết định trước khi giao.
` : ""}
Được dùng bởi: ${(usedBy[u.id] || []).map(id => linkTask(id, u.dot)).join(", ") || "không task nào."}

## Mô tả

${u.desc}

## Điều kiện trước

${list(u.pre)}

## Luồng chính

${list(u.flow, "1.")}

## Luồng thay thế / ngoại lệ

${list(u.alt)}

## Tiêu chí nghiệm thu

${u.ac.map(a => `- [ ] ${a}`).join("\n")}

## Test tối thiểu

Mỗi dòng dưới đây cần ít nhất một test (unit cho DAO/Service, instrumentation cho luồng chính):

${tests.map(t => `- [ ] ${t}`).join("\n")}

## Định nghĩa hoàn thành

Theo QĐ-14 trong [QUY_TAC_DA_CHOT.md](../../QUY_TAC_DA_CHOT.md).
`;
}

// Sắp task theo thứ tự phụ thuộc (topo), giữ thứ tự trong data.js khi ngang hàng
function topo(tasks) {
  const ids = new Set(tasks.map(t => t.id));
  const done = new Set(), out = [];
  const visit = (t, stack = new Set()) => {
    if (done.has(t.id) || stack.has(t.id)) return;
    stack.add(t.id);
    depsOf(t).filter(d => ids.has(d)).forEach(d => visit(byId[d], stack));
    done.add(t.id); out.push(t);
  };
  tasks.forEach(t => visit(t));
  return out;
}

fs.mkdirSync(OUT, { recursive: true });
const scope = UC.filter(inScope);
const ordered = DOTS.flatMap(d => topo(scope.filter(u => u.dot === d)));

for (const d of DOTS) {
  const dir = path.join(OUT, `giai-doan-${d}`);
  fs.rmSync(dir, { recursive: true, force: true });
  fs.mkdirSync(dir);
  scope.filter(u => u.dot === d).forEach(u => fs.writeFileSync(path.join(dir, fileOf(u)), renderTask(u), "utf8"));
}

const rows = ordered.map((u, i) => {
  const later = depsOf(u).filter(x => byId[x] && byId[x].dot > u.dot);
  return `| ${i + 1} | [${u.id}](giai-doan-${u.dot}/${fileOf(u)}) | ${esc(u.name)} | ${u.dot} | ${u.ph} | ${esc(u.loai)} | ${esc(u.deps)}${later.length ? ` ⚠ ${later.join(", ")} thuộc đợt sau` : ""} |`;
});

fs.writeFileSync(path.join(OUT, "README.md"), `<!-- Sinh tự động bằng docs/_nguon/build_spec_md.js. Không sửa tay. -->

# Spec theo task – đợt ${DOTS.join(", ")}

Mỗi task một file, sinh từ \`docs/_nguon/data.js\`. Đây là chỗ dev đọc ở bước B2 của [WORKFLOW.md](../WORKFLOW.md).

Bảng xếp theo đợt; trong mỗi đợt xếp theo thứ tự phụ thuộc. Làm từ trên xuống, và task chỉ bắt đầu khi các task nó phụ thuộc đã “Đã kiểm thử” hoặc “Hoàn thành”. Dòng có ⚠ là task phụ thuộc vào task của đợt sau, cần trưởng nhóm quyết định trước khi giao.

| # | Mã | Tên | Đợt | Phân hệ | Loại | Phụ thuộc |
| --- | --- | --- | --- | --- | --- | --- |
${rows.join("\n")}
`, "utf8");

console.log(`${scope.length} file spec → ${OUT}`);
