FROM sbtscala/scala-sbt:eclipse-temurin-25.0.5_8_1.13.1_3.10.1 AS build
WORKDIR /app
COPY project ./project
COPY build.sbt build.sbt.lock ./
COPY .code_quality ./.code_quality
COPY src ./src
RUN sbt -batch stage

FROM eclipse-temurin:25-jre
RUN useradd --system --uid 10001 --no-create-home app
WORKDIR /app
COPY --from=build /app/target/universal/stage /app
ENV PORT=8000
EXPOSE 8000
USER 10001
ENTRYPOINT ["/app/bin/web-scala-http4s"]
