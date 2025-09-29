# Proyecto Pokémon WS

Este documento proporciona instrucciones para compilar, ejecutar y probar el servicio web basado en Spring Boot, incluyendo despliegue en Docker, escaneo con Sonar, acceso a Swagger y Cucumber, consumo de SOAP, ejecución con Maven, y consultas en la base de datos H2.

## Descripcion

Servicio SOAP que consume PokeAPI en tiempo real y expone métodos `abilities`, `base_experience`,
`held_items`, `id`, `name`, `location_area_encounters`. Registra logs en BD (H2).

## 1. Ejecutar con Maven (Spring Boot)
```bash
mvn clean spring-boot:run
```
La aplicación se iniciará en `http://localhost:8080/ws`.

## 2. Despliegue en Docker

```bash
mvn clean package -DskipTests
docker build -t ws-pokemon .
docker run -p 8080:8080 ws-pokemon
```
Para `docker-compose`:

```bash
docker-compose up --build
```

## 3. Escaneo con SonarQube / SonarCloud

```bash
mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000/ -Dsonar.token=<TOKEN> 
```
El reporte de cobertura se genera en `target/site/jacoco-report/index.html`.

## 4. Ver Swagger (REST API)
Accede a:

```
http://localhost:8080/swagger-ui.html
```
o, dependiendo de la configuración de SpringDoc:

```
http://localhost:8080/swagger-ui/index.html
```

## 5. Ver pruebas Cucumber
Los escenarios Cucumber se encuentran en:

```
src/test/resources/features
```
Ejecutar con:

```bash
mvn clean test -Pcucumber-report
```
El reporte de cobertura se genera en `target/cucumber/cucumber.html`.

## 6. Consumo del servicio SOAP
El WSDL está disponible en:

```
http://localhost:8080/ws/pokemon.wsdl
```
Ejemplo de request SOAP (GetAbilities):

**Request**

``` xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://pokeapi.co/ws-pokemon">
   <soapenv:Header/>
   <soapenv:Body>
      <ws:getAbilitiesRequest>
         <ws:name>pikachu</ws:name>
      </ws:getAbilitiesRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

**Ejemplo `curl`**

``` bash
curl -X POST http://localhost:8080/ws   -H "Content-Type: text/xml; charset=utf-8"   --data @abilities-request.xml
```

## 7. Base de datos H2
Consola web en:

```
http://localhost:8080/h2-console
```
- JDBC URL: `jdbc:h2:mem:pokemon`
- Usuario: `sa`
- Password: `password`

Puedes ejecutar queries directamente en la consola.

### 7.1 Query Consulta

``` sql
SHOW TABLES;
SELECT * FROM TA_LOGS;      
SELECT COUNT(*) FROM TA_LOGS;
```

Si estas usando el **file-based** en H2 en lugar de en memoria, la URL podría ser:\
`jdbc:h2:file:/data/pokemon;DB_CLOSE_ON_EXIT=FALSE` (Montar un volumen en Docker para persistir).


## Endpoints útiles
- SOAP WSDL: `http://localhost:8080/ws/pokemon.wsdl`
- Swagger (observabilidad REST): `http://localhost:8080/swagger-ui/index.html`
- Logs REST: `GET http://localhost:8080/observability/logs`


## Estrategia de Branching (GitFlow)
- `main`, `develop`, `feature/*`, `release/*`, `hotfix/*`.
- PRs requieren build verde, tests y Quality Gate.
- Conventional Commits + SemVer.
