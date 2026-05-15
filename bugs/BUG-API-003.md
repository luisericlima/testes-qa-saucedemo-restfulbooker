## BUG-API-003 - Filtro de reservas por datas não retorna reserva existente

| Campo | Detalhe |
|---|---|
| ID | BUG-API-003 |
| Caso relacionado | CT-API-016 |
| Método | GET |
| Endpoint | `/booking?checkin=2026-06-01&checkout=2026-06-05` |
| Prioridade | Média |
| Status | Aberto |

### Descrição

Após criar uma reserva com `checkin` igual a `2026-06-01` e `checkout` igual a `2026-06-05`, a consulta pelo filtro de datas retornou lista vazia, mesmo existindo uma reserva compatível com o intervalo informado.

### Resultado esperado

A API deveria retornar uma lista contendo as reservas compatíveis com os parâmetros `checkin` e `checkout`.

### Resultado obtido

A API retornou status HTTP `200 OK`, porém com response body vazio:

```json
[]
```

### Evidências
![alt text](../evidencias/api/booking/CT-API-016-filtrar-por-datas.png)
![alt text](../evidencias/api/booking/CT-API-016-filtrar-por-datas2.png)

### Impacto
A falha no filtro por datas pode impedir consumidores da API de localizar reservas existentes por período, afetando buscas, relatórios e integrações que dependem desse critério.

### Sugestão de correção

Revisar a implementação do filtro por checkin e checkout, garantindo que reservas existentes dentro do intervalo informado sejam retornadas corretamente.