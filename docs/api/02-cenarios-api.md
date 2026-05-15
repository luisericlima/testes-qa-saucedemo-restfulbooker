# Cenários de Teste - API Testing - Restful-Booker

Este documento é estrutura dos cenários de testes da API, utilizando BDD; **Dado, Quando e Então**.

### Payload base para criação

```json
{
  "firstname": "Luis",
  "lastname": "QA",
  "totalprice": 250,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2026-06-01",
    "checkout": "2026-06-05"
  },
  "additionalneeds": "Testes"
}
```
---

## CT-API-001 - Health check

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/ping` |
| Prioridade | Alta |

**Cenário :**

**Dado** que a API Restful-Booker está disponível  
**Quando** executar uma requisição `GET` para o endpoint `/ping`  
**Então** a API deve responder com status HTTP `201`  

**Resultado obtido:** API retornou status code 201.  
**Status:** Passou  

---

## CT-API-002 - Criar token de autenticação

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/auth` |
| Prioridade | Crítica |
| Tipo | Cenário Positivo Autenticação |

**Cenário:**

**Dado** que o usuário possui credenciais válidas da API  
**E** o body contém username e password válidas  
**Quando** executar uma requisição `POST` para o endpoint `/auth`  
**Então** a API deve responder com status HTTP `200`  
**E** a resposta deve conter o campo `token`  

**Resultado obtido:** API retornou com sucesso o token.  
**Status:** Passou  

---

## CT-API-003 - Autenticação com credenciais inválidas

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/auth` |
| Prioridade | Alta |
| Tipo | Cenário Negativo Autenticação |

**Cenário BDD:**

**Dado** que o usuário informa credenciais inválidas  
**E** o body contém um `username` inválido  
**E** o body contém uma `password` inválida  
**Quando** executar uma requisição `POST` para o endpoint `/auth`  
**Então** a API não deve retornar um token válido  
**E** a resposta deve indicar falha de autenticação.

**Resultado obtido:** API não retornou token, no body ela trouxe um reason com valor Bad Credentials.  
**Status:** Passou  
**Observação:**  Seguindo boas práticas, deveria retornar status code 401 Unauthorized e um response body mais informativo.

---

## CT-API-004 - Listar IDs de reservas

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Tipo | Cenário Positivo listagem de reservas |

**Cenário:**

**Dado** que a API Restful-Booker está disponível  
**Quando** executar uma requisição `GET` para o endpoint `/booking`  
**Então** a API deve responder com status HTTP `200`  
**E** a resposta deve retornar uma lista  
**E** cada item da lista deve conter o campo `bookingid`, quando houver reservas cadastradas.

**Resultado obtido:** Foi retornado uma lista com atributo bookingid com ID.  
**Status:** Passou 

---

## CT-API-005 - Criar reserva

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Crítica |
| Tipo | Cenário Positivo Criação Reserva |

**Cenário:**

**Dado** que o usuário possui um payload válido de reserva  
**E** o body contém `firstname`, `lastname`, `totalprice`, `depositpaid`, `bookingdates` e `additionalneeds`  
**Quando** executar uma requisição `POST` para o endpoint `/booking`  
**Então** a API deve responder com status HTTP `200`  
**E** a resposta deve conter o campo `bookingid`  
**E** os dados retornados devem refletir o payload enviado  

**Resultado obtido:** Request Body preenchido corretamente e enviado, no response body foi retornado o bookingId com as informações que foram enviadas no request body, o status code retornado foi 200 (OK).  
**Status:** Passou  

---

## CT-API-006 - Consultar reserva criada por ID

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Crítica |
| Tipo | Cenário Positivo Consulta Reserva |

**Cenário:**

**Dado** que existe uma reserva criada com ID armazenado na variável `bookingId`  
**Quando** executar uma requisição `GET` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve responder com status HTTP `200`  
**E** deve retornar os dados da reserva correspondente ao ID consultado.

**Resultado obtido:** Id enviado na URL como path params. Foi retornado no response body a reserva conforme foi feita na rota de criar reserva da respectiva reserva.  
**Status:** Passou  

---

## CT-API-007 - Atualizar reserva completa

| Campo | Detalhe |
|---|---|
| Método | PUT |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Alta |
| Tipo | Cenário Positivo atualizar reserva completa|

**Cenário:**

**Dado** que existe uma reserva criada com ID passado 
**E** envio um token válido da respectiva conta
**E** envio um payload completo de atualização  
**Quando** executar a requisição `PUT` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve responder com status HTTP `200`  
**E** os dados da reserva devem ser atualizados conforme o payload enviado  
**E** os campos obrigatórios devem permanecer presentes na resposta.

**Resultado obtido:** Foi passado um payload com todos os dados alterados e enviado a requisição, o sistema alterou com sucesso, retornando assim 200 e os novos dados enviados como response body.  
**Status:** Passou  


---

## CT-API-008 - Atualizar reserva parcialmente

| Campo | Detalhe |
|---|---|
| Método | PATCH |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Alta |
| Tipo | Cenário Positivo Atualizar reserva |

**Cenário:**

**Dado** que existe uma reserva criada com ID passado  
**E** envio um token válido da respectiva conta  
**E** envio um payload com alguns valores alterados  
**Quando** executar uma requisição `PATCH` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve responder com status HTTP `200`  
**E** somente os campos enviados devem ser alterados  
**E** os demais campos da reserva devem ser preservados.

**Resultado obtido:**  
Ao executar uma requisição `PATCH` para o endpoint `/booking/{{bookingId}}`, a API retornou status HTTP `200 OK` e atualizou parcialmente os campos enviados no payload.   
**Status:** Passou  

---

## CT-API-009 - Deletar reserva

| Campo | Detalhe |
|---|---|
| Método | DELETE |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Crítica |
| Tipo | Positivo Consulta de Reserva |

**Cenário:**

**Dado** que existe uma reserva criada com ID passado  
**E** passo um token valido da respectiva conta do ID 
**Quando** executar uma requisição `DELETE` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve responder com status HTTP `201`  
**E** a reserva deve ser removida.

**Resultado obtido:** ID passado como path param, requisição enviada, retornou status code 201 com response body Created.  
**Status:** Passou  

---

## CT-API-010 - Consultar reserva deletada

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Alta |
| Tipo | Cenário Negativo Consulta de Reserva |

**Cenário:**

**Dado** que uma reserva foi deletada anteriormente  
**E** passo o ID da reserva deletada `bookingId`  
**Quando** executar uma requisição `GET` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve retornar status 404 indicando que a reserva não existe  

**Resultado obtido:** Retornou status code 404, com response body Not Found.  
**Status:** Passou 

---

## CT-API-011 - Criar reserva sem firstname

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Tipo | Validação de campos obrigatórios. Negativo |

**Cenário:**

**Dado** que o usuário possui um payload de reserva sem o campo `firstname`  
**Quando** executar uma requisição `POST` para o endpoint `/booking`  
**Então** a API deveria rejeitar a criação da reserva  
**E** deveria retornar uma mensagem ou status de erro indicando campo obrigatório ausente  

**Resultado esperado:** A API deveria rejeitar a requisição com erro de validação, retornando status HTTP 400 Bad Request ou equivalente, com mensagem informando que o campo firstname é obrigatório.

**Resultado obtido:** A API retornou status HTTP 500 Internal Server Error com a mensagem "Internal Server Error".    
**Status:** Falhou

---

## CT-API-012 - Criar reserva sem lastname

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Tipo | Validação de campos obrigatórios. Negativo |

**Cenário :**

**Dado** que o usuário possui um payload de reserva sem o campo `lastname`  
**Quando** executar uma requisição `POST` para o endpoint `/booking`  
**Então** a API deveria rejeitar a criação da reserva  
**E** deveria retornar uma mensagem ou status de erro indicando campo obrigatório ausente  


**Resultado obtido:** Ao enviar uma requisição `POST` para o endpoint `/booking` sem o campo `lastname`, a API retornou status HTTP `500 Internal Server Error` com a mensagem `"Internal Server Error"`.

**Resultado esperado:** A API deveria validar a ausência do campo obrigatório `lastname` e retornar um erro controlado, como `400 Bad Request`, com mensagem clara informando o campo ausente.  
**Status:** Falhou  

---

## CT-API-013 - Criar reserva sem totalprice

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Tipo | Validação de campos obrigatórios. Negativo |

**Cenário:**

**Dado** que o usuário possui um payload de reserva sem o campo `totalprice`  
**Quando** executar uma requisição `POST` para o endpoint `/booking`  
**Então** a API deveria rejeitar a criação da reserva  
**E** deveria retornar uma mensagem ou status de erro indicando campo obrigatório ausente

**Resultado obtido:** Ao enviar uma requisição `POST` para o endpoint `/booking` sem o campo `totalprice`, a API retornou status HTTP `500 Internal Server Error` com a mensagem `"Internal Server Error"`.

**Resultado esperado:** A API deveria validar a ausência do campo obrigatório `totalprice` e retornar um erro controlado, como `400 Bad Request`, com mensagem clara informando o campo ausente.    
**Status:** Falhou  

---

## CT-API-014 - Criar reserva com datas inválidas

| Campo | Detalhe |
|---|---|
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Tipo | Validação de dados Negativo |

**Cenário :**

**Dado** que o usuário possui um payload de reserva com `checkin` posterior ao `checkout`  
**Quando** executar uma requisição `POST` para o endpoint `/booking`  
**Então** a API deveria rejeitar a criação da reserva  
**E** deveria retornar erro de regra de negócio pois o período é inválido  

**Payload enviado:**

```json
{
  "firstname": "Luis",
  "lastname": "QA",
  "totalprice": 250,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2026-06-10",
    "checkout": "2026-06-01"
  },
  "additionalneeds": "TesteCheckIn"
}
```

**Resultado obtido:** Ao enviar uma requisição POST para o endpoint /booking com checkin posterior ao checkout, a API permitiu a criação da reserva e retornou status HTTP 200 OK, incluindo um bookingid na resposta.

**Resultado esperado:** A API deveria rejeitar a criação da reserva, retornando um erro controlado, como 400 Bad Request, com mensagem informando que a data de checkout não pode ser anterior à data de checkin. 
**Status:** Falhou  

---

## CT-API-015 - Buscar reservas por firstname

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/booking?firstname=Luis` |
| Prioridade | Média |
| Tipo | Filtragem Positivo|

**Cenário:**

**Dado** que possui reservas cadastradas para o firstName Luis  
**Quando** executar uma requisição `GET` para o endpoint `/booking?firstname=Luis`  
**Então** a API deve responder com status HTTP `200`  
**E** deve retornar uma lista de reservas compatíveis com o filtro, caso existam registros com o firstname correspondente.

**Resultado obtido:** A api retornou o bookingid da reserva que possui o firstname Luis.

**Status:** Passou  

---

## CT-API-016 - Buscar reservas por datas

| Campo | Detalhe |
|---|---|
| Método | GET |
| Endpoint | `/booking?checkin=2026-06-01&checkout=2026-06-05` |
| Prioridade | Média |
| Tipo | Filtragem Positivo |

**Cenário:**

**Dado** que existem reservas cadastradas na API  
**Quando** executar uma requisição `GET` para o endpoint `/booking?checkin=2026-06-01&checkout=2026-06-05`  
**Então** a API deve responder com status HTTP `200`  
**E** deve retornar uma lista de reservas compatíveis com o intervalo de datas, caso existam registros entre essas datas.

**Resultado obtido:**  
Foi criada uma reserva com `checkin` igual a `2026-06-01` e `checkout` igual a `2026-06-05`. Porém, ao consultar o endpoint `/booking?checkin=2026-06-01&checkout=2026-06-05`, a API retornou status HTTP `200 OK` com uma lista vazia `[]`.  
**Resultado esperado:**  
A API deveria retornar uma lista contendo ao menos a reserva criada com as datas informadas no filtro.
**Status:** Falhou

---

## CT-API-017 - Atualizar reserva sem token

| Campo | Detalhe |
|---|---|
| Método | PUT |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Alta |
| Tipo | Segurança |

**Cenário:**

**Dado** que existe uma reserva criada com ID válido
**E** o usuário não envia token de autenticação na requisição  
**Quando** enviar a requisição `PUT` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve rejeitar a atualização  
**E** deve retornar status HTTP `403` ou `401`

**Resultado obtido:** Foi enviado a requisição sem o token de autorização, foi retornado 403 com response body Forbidden.  
**Status:** Passou  

---

## CT-API-018 - Deletar reserva sem token

| Campo | Detalhe |
|---|---|
| Método | DELETE |
| Endpoint | `/booking/{{bookingId}}` |
| Prioridade | Alta |
| Tipo | Segurança |

**Cenário:**

**Dado** que existe uma reserva criada com ID válido     
**E** o usuário não envia token de autenticação na requisição  
**Quando** executar uma requisição `DELETE` para o endpoint `/booking/{{bookingId}}`  
**Então** a API deve rejeitar a exclusão  
**E** deve retornar status HTTP `403` ou `401`. 

**Resultado obtido:** Foi enviado a requisição para deletar sem token e o sistema retornou 403 com response body Forbidden.

**Status:** Passou  

---

## CT-API-019 - Teste Performance Utilizando Postman Runner

| Campo | Detalhe |
|---|---|
| Ferramenta | Postman Collection Runner |
| Iterações usadas | 10 |
| Prioridade | Baixa |

**Cenário:**

**Dado** que a collection da Restful-Booker está importada no Postman   
**Quando** executar os requests principais no Collection Runner com 10 iterações  
**Então** os requests devem responder sem falhas

**Resultado obtido:** O teste de perfomance foi executado no Postman Collection Runner com 10 iterações, utilizando apenas alguns endpoints selecionados como health check, autenticação, criação, consulta, atualização completa e exclusão de reserva. As requisições ocorreram sem falhas. O tempo médio de resposta foi 127 milissegundos. foi feita 10 repetições das requests, onde levou aproximadamente 51s para terminar tudo. 

**Status:** Passou  

