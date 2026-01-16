FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

RUN apt-get update \
    && apt-get install -y --no-install-recommends g++ \
    && rm -rf /var/lib/apt/lists/*

COPY pom.xml ./
COPY src ./src
COPY dinamicLibraryforLRU.cpp ./dinamicLibraryforLRU.cpp

RUN g++ -shared -fPIC -O2 -o libnativelib.so dinamicLibraryforLRU.cpp

RUN mvn -q test

RUN mvn -q package


FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*jar-with-dependencies*.jar /app/app.jar
COPY --from=build /app/libnativelib.so /app/native/libnativelib.so

RUN groupadd -r app \
    && useradd -r -g app -d /app -s /usr/sbin/nologin app \
    && mkdir -p /app/native \
    && chown -R app:app /app

ENV LD_LIBRARY_PATH=/app/native

EXPOSE 8080

USER app

CMD ["java", "-jar", "/app/app.jar"]
