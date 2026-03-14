# TODO REST API implementation

## Requirements

Linux:

```sh
# Install required packages (fedora)
run0 dns install maven java-latest-openjdk

# Create repository
mvn archetype:generate \
  -DgroupId=com.avisiedo.api \
  -DartifactId=todos \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DinteractiveMode=false
```

## Getting started

- Clean repository builds: `mvn clean`
- Compile source code: `mvn compile`
- Run unit tests: `mvn test`
- Build artifact: `mvn package`
- Run additional checks: `mvn verify`
- Levanta servidor web: `mvn spring-boot:run`
- Crea imagen docker: `mvn spring-boot:build-image`

Helpers:

- Show dependency tree: `mvn dependency:tree`
- Show resulting pom.xml: `mvn help:effective-pom`
- Run specific test: `mvn test -Dtest=ClassName`

- Quick day to day command: `mvn clean test spring-boot:run`

