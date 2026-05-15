## BUG-API-001 - API retorna 500 ao receber payload com campos obrigatórios ausentes

| Campo | Detalhe |
|---|---|
| ID | BUG-API-001 |
| Casos relacionados | CT-API-011, CT-API-012, CT-API-013 |
| Método | POST |
| Endpoint | `/booking` |
| Prioridade | Alta |
| Status | Aberto |

### Descrição

Ao tentar criar uma reserva com campos obrigatórios ausentes, a API retorna `500 Internal Server Error` em vez de retornar uma resposta personalizada de validação.

### Cenários impactados

| Caso | Campo ausente | Status obtido | Mensagem obtida |
|---|---|---|---|
| CT-API-011 | `firstname` | `500 Internal Server Error` | `"Internal Server Error"` |
| CT-API-012 | `lastname` | `500 Internal Server Error` | `"Internal Server Error"` |
| CT-API-013 | `totalprice` | `500 Internal Server Error` | `"Internal Server Error"` |

### Resultado esperado

A API deveria rejeitar a criação da reserva com um erro controlado, como `400 Bad Request`, informando claramente qual campo obrigatório está ausente.

### Resultado obtido

A API retornou `500 Internal Server Error` para payloads sem campos obrigatórios.

### Evidências
![alt text](../evidencias/api/validacoes/CT-API-011-criar-sem-firstname.png)
![alt text](../evidencias/api/validacoes/CT-API-012-criar-sem-lastname.png)
![alt text](../evidencias/api/validacoes/CT-API-013-criar-sem-totalprice.png)
### Impacto

Esse comportamento compromete o  tratamento de erros da API expondo erro interno do servidor para entradas inválidas e com isso afetando negativamente a experiência de quem precisa utilizar o endpoint.

### Sugestão de correção

Implementar validação de payload antes do processamento da reserva, retornando mensagens padronizadas para campos obrigatórios ausentes, por exemplo:

```json
{
  "error": "Bad Request",
  "message": "The field firstname is required"
}
```