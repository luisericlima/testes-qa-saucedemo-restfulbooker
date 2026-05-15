## BUG-API-002 - API permite criar reserva com checkout anterior ao checkin

| Campo | Detalhe |
|---|---|
| ID | BUG-API-002 |
| Caso relacionado | CT-API-014 |
| Método | POST |
| Endpoint | `/booking` |
| Severidade | Alta |
| Prioridade | Alta |
| Status | Aberto |

### Descrição

Ao tentar criar uma reserva com `checkin` posterior ao `checkout`, a API permite a criação da reserva e retorna `200 OK`.

### Request

```http
POST /booking
Content-Type: application/json
Accept: application/json
```
``` json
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
### Resultado esperado

A API deveria rejeitar a criação da reserva com um erro de validação, como 400 Bad Request, informando que o checkout não pode ser anterior ao checkin.

### Resultado obtido

A API retornou 200 OK e criou a reserva normalmente, mesmo com o período inválido.

### Evidência
![alt text](../evidencias/api/validacoes/CT-API-014-criar-datas-invalidas.png)

### Impacto

A API permite cadastrar reservas com período inválido, o que pode gerar inconsistência nos dados e falhas na regra de disponibilidade.

### Sugestão de correção

Implementar validação de regra de negócio para garantir que a data de checkout seja posterior à data de checkin antes de criar a reserva.