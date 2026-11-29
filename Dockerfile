FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY src src
RUN mkdir out && find src -name '*.java' > sources.txt && javac --release 21 --add-modules jdk.httpserver -d out @sources.txt
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/out out
COPY public public
ENV PORT=8080 DATA_DIR=/app/data
EXPOSE 8080
CMD ["java","--add-modules","jdk.httpserver","-cp","out","com.medsphere.web.Main"]
