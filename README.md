# bestpractice-provider

Provider side sample for Java 17, Spring Boot 3.5.15, Dubbo 3.3.6 and Nacos 2.5.3.

## Modules

- `provider-api`: Dubbo contracts and DTOs only.
- `provider-hello-impl`: `HelloCascadeService#hellocasecade` implementation.
- `provider-biz-impl`: `PriceService#price` implementation.
- `provider-app`: Spring Boot startup module.

## Build

```bash
mvn -B -ntp clean package
```

## Run

```bash
NACOS_SERVER_ADDR=127.0.0.1:8848 java -jar provider-app/target/provider-app-1.0.0-SNAPSHOT.jar
```

## Nacos config center

The application uses `spring-cloud-starter-alibaba-nacos-config` and imports Nacos config through `spring.config.import`.

Create these Nacos configs under `NACOS_GROUP` (`DEFAULT_GROUP` by default):

- `bestpractice-provider.yml`: shared provider config.
- `bestpractice-provider-dev.yml`: environment config selected by `APP_ENV=dev`.

An importable sample is available at `nacos/bestpractice-provider-dev.yml`.

Common environment variables:

- `NACOS_SERVER_ADDR`: Nacos server address, defaults to `127.0.0.1:8848`.
- `NACOS_NAMESPACE`: Nacos namespace id, defaults to `public`.
- `NACOS_GROUP`: Nacos group, defaults to `DEFAULT_GROUP`.
- `APP_ENV`: Spring profile and Nacos profile suffix, defaults to `dev`.

Health and metrics:

- `/actuator/health/readiness`
- `/actuator/health/liveness`
- `/actuator/prometheus`
- `/actuator/nacosconfig`
