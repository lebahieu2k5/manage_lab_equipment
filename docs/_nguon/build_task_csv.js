// Sinh bảng phân công task dạng CSV (UTF-8 BOM) từ data.js.
// Cách dùng: node build_task_csv.js ../Phan_cong_task_QLCSVC_Lab.csv
// Các cột Dev, Tester, Tình trạng, Hạn để trống cho nhóm tự điền.

const fs = require("fs");
const path = require("path");
const { PHAN_HE, UC } = require("./data.js");

const OUT = path.resolve(process.argv[2] || path.join(__dirname, "../Phan_cong_task_QLCSVC_Lab.csv"));
const DOT_NAME = { 1: "Nền tảng và tài khoản", 2: "Thiết bị, danh mục và mượn – trả", 3: "Bảo trì, kiểm kê và báo cáo" };
const byId = Object.fromEntries(UC.map(u => [u.id, u]));
const phByMa = Object.fromEntries(PHAN_HE.map(p => [p.ma, p]));
const depsOf = u => (u.deps.match(/(UC|T)-\d+/g) || []);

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

const q = v => `"${String(v ?? "").replace(/"/g, '""')}"`;
const rows = [["STT", "Mã", "Tên", "Đợt", "Tên đợt", "Phân hệ", "Loại", "Phụ thuộc", "Dev", "Tester", "Tình trạng", "Hạn", "Ghi chú"]];

const dots = [...new Set(UC.map(u => u.dot))].sort((a, b) => a - b);
const ordered = dots.flatMap(d => topo(UC.filter(u => u.dot === d)));
ordered.forEach((u, i) => {
  rows.push([
    i + 1, u.id, u.name, u.dot, DOT_NAME[u.dot], `${u.ph}. ${phByMa[u.ph].ten}`,
    u.loai, u.deps === "—" ? "" : u.deps, "", "", "Chưa giao", "", ""
  ]);
});

const csv = "\uFEFF" + rows.map(r => r.map(q).join(",")).join("\r\n") + "\r\n";
fs.writeFileSync(OUT, csv, "utf8");
console.log(`${rows.length - 1} task → ${OUT}`);
