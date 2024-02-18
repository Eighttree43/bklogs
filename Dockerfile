FROM dragonwell-registry.cn-hangzhou.cr.aliyuncs.com/dragonwell/dragonwell:11
LABEL authors="八棵树"
COPY target/*.jar /tmp/app.jar
COPY src/main/resources/*.yml /tmp/config/
EXPOSE 9082
ENTRYPOINT ["java","-jar","/tmp/app.jar","--spring.config.location=/tmp/config/application.yml"]
