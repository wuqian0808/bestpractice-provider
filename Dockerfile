FROM crpi-waa4b6bi2q6ahea5.cn-hangzhou.personal.cr.aliyuncs.com/wuqiandemoa/demo:jdk1701
ENV TZ=Asia/Shanghai
RUN groupadd -r app && useradd -r -g app app
WORKDIR /app
COPY --from=build /workspace/provider-app/target/provider-app-*.jar /app/provider-app/app.jar
COPY scripts/start.sh /app/start.sh
RUN chmod 755 /app/start.sh && chown -R app:app /app
USER app
EXPOSE 8081
ENTRYPOINT ["/app/start.sh"]
