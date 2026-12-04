FROM alpine:3.20

RUN apk add --no-cache bash sqlite tzdata

ENV TZ=Asia/Ho_Chi_Minh

RUN addgroup -g 1000 app && adduser -D -u 1000 -G app app

WORKDIR /work

COPY sql/ /work/sql/
COPY create_db.sh shell.sh /work/

RUN chmod +x /work/create_db.sh /work/shell.sh \
    && mkdir -p /work/data \
    && chown -R app:app /work

USER app

CMD ["sleep", "infinity"]
