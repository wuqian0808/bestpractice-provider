#!/bin/sh

pidFile="bizapp.pid"
pidTmpFile="bizapp.tmp.pid"

if [ -f "$pidFile" ]
then
    rm -f $pidFile
fi

jarName=$(ls provider-app| grep -E provider-app-.+\.jar$)
JAVA_OPTS="${JAVA_OPTS:--Xms512M -Xmx512M}"
JVM_OPS="${JVM_OPS:--XX:+UseG1GC -XX:ErrorFile=./biz_err_pid%p.log -XX:-OmitStackTraceInFastThrow  -XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0}"
LOG4J2_ARGS="${LOG4J2_ARGS:--DAsyncLogger.RingBufferSize=2048 -DAsyncLoggerConfig.RingBufferSize=2048 -Dlog4j2.AsyncQueueFullPolicy=Discard -Dlog4j2.DiscardThreshold=ERROR}"
DEBUG_OPTS=""
JMX_OPTS=""
JDBC_OPTS=""
APP_EXTRA_OPTS="${APP_EXTRA_OPTS}:-"
NACOS_CONFIG="${NACOS_CONFIG:--DNACOS_SERVER_ADDR=127.0.0.1:8848 -DNACOS_NAMESPACE=bestpractice -DCONFIG_GROUP=group1}"
nohup java  ${JAVA_OPTS} ${JVM_OPS} ${LOG4J2_ARGS} ${DEBUG_OPTS} ${JMX_OPTS} ${JDBC_OPTS} ${NACOS_CONFIG} ${APP_EXTRA_OPTS} -jar provider-app/$jarName >./biz.out 2>&1 &
#临时pid文件，用于解决启动失败但是仍有进程存在的情况
echo $! > ${pidTmpFile}
echo "Biz app has been started"


# NACOS_SERVER_ADDR=49.235.150.226:8848
