# Microservicio Spring Boot

Este proyecto es un microservicio desarrollado con Java y Spring Boot que expone 4 endpoints REST:

- `GET` con `PathVariable`
- `POST` con `RequestBody`
- `PUT` con `RequestBody`

---

## Tecnologías

- Java 17
- Spring Boot 3
- maven
- Spring Web

---

### Ejecucion de endPoints

EndPoint para generar Token
curl --location 'localhost:8080/login' \
--header 'Content-Type: application/json' \
--header 'Cookie: JSESSIONID=B82331A5F035E730CA18308B5D0D2022' \
--data '{
    "usuario":"roy",
    "password":"123"

}'
###########################################################33
EndPoint crear Orden
curl --location 'localhost:8080/api/orden/crear' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer {{TOKEN}}' \
--header 'Cookie: JSESSIONID=B82331A5F035E730CA18308B5D0D2022' \
--data '{
    "ordenId":1,
    "sucursalId":1,
    "date":"2026-05-28",
    "total":725.5


}'
###########################################################33
EndPoint Actualizar producto

curl --location --request PUT 'localhost:8080/api/producto/update' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer {{TOKEN}}' \
--header 'Cookie: JSESSIONID=B82331A5F035E730CA18308B5D0D2022' \
--data '{

    "codigo":"17193",
    "precio":99.99

}'
###########################################################33
EndPoint consultar Orden

curl --location 'localhost:8080/api/orden/consulta/1' \
--header 'Authorization: Bearer {{TOKEN}}' \
--header 'Cookie: JSESSIONID=67CA82C8DC9537650D35A78700FCB388'
