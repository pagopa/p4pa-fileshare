# p4pa-fileshare

This application belong to the **inbound/outbound** tier of the **Piattaforma Unitaria** product.

See [PU Microservice Architecture](https://raw.githubusercontent.com/pagopa/p4pa-doc/refs/heads/main/reference/technical-docs/Architettura_microservizi.pdf) for more details.

See [p4pa-doc](https://github.com/pagopa/p4pa-doc) for further documentation.

## 🧱 Role

* To handle upload and download of files;
  * It authorizes requests retrieving user info through [p4pa-auth](https://github.com/pagopa/p4pa-auth);


## 🌐 APIs
See [OpenAPI](openapi/generated.openapi.json), exposed through the following path:
* `/swagger-ui/index.html`

### 📌 Relevant APIs
* `POST /organization/{organizationId}/ingestionflowfiles`: To upload an ingestion flow file and ask its processing;
* `GET /organization/{organizationId}/ingestionflowfiles/{ingestionFlowFileId}`: To download an ingestion flow file;
* `GET /organization/{organizationId}/ingestionflowfiles/{ingestionFlowFileId}/errors`: To download an error file related to an ingestion flow file processed;
* `GET /organization/{organizationId}/ingestionflowfiles/{ingestionFlowFileId}/notice`: TO download notices generated through the processing of a DP_INSTALLMENTS ingestion flow file;
* `GET /organization/{organizationId}/ingestionflowfiles/{ingestionFlowFileId}/iuv`: TO download IUVs file generated through the processing of a DP_INSTALLMENTS ingestion flow file;
* `GET /organization/{organizationId}/exportfiles/{exportFileId}`: To download a previous requested export file;
* `POST /organization/{organizationId}/send-files/{sendNotificationId}`: To upload SEND requested attachment.

### 📌 Common HTTP status returned:
* `200`: Successful operation;
* `401`: Invalid access token provided, thus a new login is required;
* `403`: Trying to access a not authorized resource.

## 🔎 Monitoring
See available actuator endpoints through the following path:
* `/actuator`

### 📌 Relevant endpoints
* Health (provide an accessToken to see details): `/actuator/health`
  * Liveness: `/actuator/health/liveness`
  * Readiness: `/actuator/health/readiness`
* Metrics: `/actuator/metrics`
  * Prometheus: `/actuator/prometheus`

Further endpoints are exposed through the JMX console.

## ✏️ Logging
See [log configured pattern](/src/main/resources/logback-spring.xml).

## 🔗 Dependencies

### 🗄️ Resources
* Shared folder

### 🧩 Microservices
* [p4pa-auth](https://github.com/pagopa/p4pa-auth):
  * To validate access token and retrieve user info;
* [p4pa-organization](https://github.com/pagopa/p4pa-organization):
  * To validate organization status;
* [p4pa-process-executions](https://github.com/pagopa/p4pa-process-executions):
  * To start file ingestion processing;
  * To retrieve ingestion file info;
  * To retrieve export info;
* [p4pa-send-notification](https://github.com/pagopa/p4pa-send-notification):
  * To validate SEND file (sha);
  * To start SEND notification process.
* [p4pa-debt-positions](https://github.com/pagopa/p4pa-debt-positions):
  * To retrieve RT file path.

## 🔧 Configuration

See [application.yml](src/main/resources/application.yml) for each configurable property.

### 📌 Relevant configurations

#### 🌐 Application Server
| ENV                        | DESCRIPTION                       | DEFAULT |
|----------------------------|-----------------------------------|---------|
| SERVER_PORT                | Application server listening port | 8080    |
| MULTIPART_MAX_FILE_SIZE    | Max file size                     | 50MB    |
| MULTIPART_MAX_REQUEST_SIZE | Max request size                  | 50MB    |

#### ✏️ Logging
| ENV                                   | DESCRIPTION                                                                                                                                            | DEFAULT |
|---------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------|---------|
| LOG_LEVEL_ROOT                        | Base level                                                                                                                                             | INFO    |
| LOG_LEVEL_PAGOPA                      | Base level of custom classes                                                                                                                           | INFO    |
| LOG_LEVEL_SPRING                      | Level applied to Spring framework                                                                                                                      | INFO    |
| LOG_LEVEL_SPRING_BOOT_AVAILABILITY    | To print availability events                                                                                                                           | DEBUG   |
| LOGGING_LEVEL_API_REQUEST_EXCEPTION   | Level applied to APIs exception                                                                                                                        | INFO    |
| LOG_LEVEL_PERFORMANCE_LOG             | Level applied to [PerformanceLog](https://raw.githubusercontent.com/pagopa/p4pa-doc/refs/heads/main/reference/technical-docs/Logging.pdf)              | INFO    |
| LOG_LEVEL_PERFORMANCE_LOG_API_REQUEST | Level applied to [API Performance Log](https://raw.githubusercontent.com/pagopa/p4pa-doc/refs/heads/main/reference/technical-docs/Logging.pdf)         | INFO    |
| LOG_LEVEL_PERFORMANCE_LOG_REST_INVOKE | Level applied to [REST invoke Performance Log](https://raw.githubusercontent.com/pagopa/p4pa-doc/refs/heads/main/reference/technical-docs/Logging.pdf) | INFO    |

#### 🔁 Integrations

##### 🗄️ Resources
| ENV                | DESCRIPTION                                           | DEFAULT |
|--------------------|-------------------------------------------------------|---------|
| SHARED_FOLDER_ROOT | Absolute path towards shared folder on file system    | /shared |
| TMP_FOLDER         | Absolute path towards temporary folder on file system | /tmp    |

##### 🔗 REST
| ENV                                               | DESCRIPTION                               | DEFAULT |
|---------------------------------------------------|-------------------------------------------|---------|
| DEFAULT_REST_CONNECTION_POOL_SIZE                 | Default connection pool size              | 10      |
| DEFAULT_REST_CONNECTION_POOL_SIZE_PER_ROUTE       | Default connection pool size per route    | 5       |
| DEFAULT_REST_CONNECTION_POOL_TIME_TO_LIVE_MINUTES | Default connection pool TTL (minutes)     | 10      |
| DEFAULT_REST_TIMEOUT_CONNECT_MILLIS               | Default connection timeout (milliseconds) | 120000  |
| DEFAULT_REST_TIMEOUT_READ_MILLIS                  | Default read timeout (milliseconds)       | 120000  |

##### 🧩 Microservices
| ENV                                      | DESCRIPTION                                         | DEFAULT |
|------------------------------------------|-----------------------------------------------------|---------|
| AUTH_BASE_URL                            | Auth microservice URL                               |         |
| AUTH_MAX_ATTEMPTS                        | Auth API max attempts                               | 3       |
| AUTH_WAIT_TIME_MILLIS                    | Auth retry waiting time (milliseconds)              | 500     |
| AUTH_PRINT_BODY_WHEN_ERROR               | To print body when an error occurs                  | true    |
| ORGANIZATION_BASE_URL                    | Organization microservice URL                       |         |
| ORGANIZATION_MAX_ATTEMPTS                | Organization API max attempts                       | 3       |
| ORGANIZATION_WAIT_TIME_MILLIS            | Organization retry waiting time (milliseconds)      | 500     |
| ORGANIZATION_PRINT_BODY_WHEN_ERROR       | To print body when an error occurs                  | true    |
| PROCESS_EXECUTIONS_BASE_URL              | ProcessExecutions microservice URL                  |         |
| PROCESS_EXECUTIONS_MAX_ATTEMPTS          | ProcessExecutions API max attempts                  | 3       |
| PROCESS_EXECUTIONS_WAIT_TIME_MILLIS      | ProcessExecutions retry waiting time (milliseconds) | 500     |
| PROCESS_EXECUTIONS_PRINT_BODY_WHEN_ERROR | To print body when an error occurs                  | true    |
| SEND_NOTIFICATION_BASE_URL               | SendNotification microservice URL                   |         |
| SEND_NOTIFICATION_MAX_ATTEMPTS           | SendNotification API max attempts                   | 3       |
| SEND_NOTIFICATION_WAIT_TIME_MILLIS       | SendNotification retry waiting time (milliseconds)  | 500     |
| SEND_NOTIFICATION_PRINT_BODY_WHEN_ERROR  | To print body when an error occurs                  | true    |
| DEBT_POSITIONS_BASE_URL                  | DebtPositions microservice URL                      |         |
| DEBT_POSITIONS_MAX_ATTEMPTS              | DebtPositions API max attempts                      | 3       |
| DEBT_POSITIONS_WAIT_TIME_MILLIS          | DebtPositions retry waiting time (milliseconds)     | 500     |
| DEBT_POSITIONS_PRINT_BODY_WHEN_ERROR     | To print body when an error occurs                  | true    |

##### 🌀 KAFKA
| ENV                                 | DESCRIPTION                                                        | DEFAULT  |
|-------------------------------------|--------------------------------------------------------------------|----------|
| KAFKA_BINDER_BROKER                 | Comma separated list of brokers to which the Kafka binder connects |          |
| KAFKA_CONFIG_METADATA_CLUSTER_CHECK_ENABLED | To enable connectio metadata validation request toward broker      | false    |
| KAFKA_CONFIG_SASL_MECHANISM         | SASL mechanism                                                     | PLAIN    |
| KAFKA_CONFIG_SECURITY_PROTOCOL      | Security protocol                                                  | SASL_SSL |

###### 📤 KAFKA PRODUCERS
| ENV                                   | DESCRIPTION                                       | DEFAULT |
|---------------------------------------|---------------------------------------------------|---------|
| KAFKA_AUDIT_TOPIC                     | Topic where to publish audit event                |         |
| KAFKA_AUDIT_PRODUCER_SASL_JAAS_CONFIG | JAAS Config string used to perform authentication |         |
| KAFKA_AUDIT_RETRIES                   | Max retries                                       | 180000  |
| KAFKA_AUDIT_REQUEST_TIMEOUT_MS        | Request timeout (milliseconds)                    | 60000   |

#### 💼 Business logic
| ENV                         | DESCRIPTION                                                                | DEFAULT |
|-----------------------------|----------------------------------------------------------------------------|---------|
| ENABLE_KAFKA_AUDIT_APPENDER | If true, it will send audit data towards kafka topic ($KAFKA_AUDIT_TOPIC). | true    |

#### 🔑 keys
| ENV                   | DESCRIPTION                                               | DEFAULT |
|-----------------------|-----------------------------------------------------------|---------|
| FILE_ENCRYPT_PASSWORD | Base64 encoded key (256 bit) used to encrypt/decrypt file |         |

## 🛠️ Getting Started

### 📝 Prerequisites

Ensure the following tools are installed on your machine:

1. **Java 21+**
2. **Gradle** (or use the Gradle wrapper included in the repository)
3. **Docker** (to build and run on an isolated environment, optional)

### 🔐 Write Locks

```sh
./gradlew dependencies --write-locks
```

### ❇️ Check for updates

```sh
./gradlew dependencyUpdates
```

### ⚙️ Build

```sh
./gradlew clean build
```

### 🧪 Test

#### 📌 JUnit
```sh
./gradlew test
```

### 🚀 Run local

```sh
./gradlew bootRun
```

### 🐳 Build & run through Docker
```sh
docker build -t <APP_NAME> .
docker run --env-file <ENV_FILE> <APP_NAME>
```

### ⚖️ Generate dependencies licenses
```sh
./gradlew generateLicenseReport
```
