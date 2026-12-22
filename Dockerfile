FROM europe-north1-docker.pkg.dev/cgr-nav/pull-through/nav.no/jre:openjdk-25
WORKDIR /app
COPY build/libs/hm-personhendelse-all.jar app.jar
ENV TZ="Europe/Oslo"
EXPOSE 8080
CMD ["-Dorg.apache.avro.SERIALIZABLE_PACKAGES=no.nav.person", "-jar", "app.jar"]
