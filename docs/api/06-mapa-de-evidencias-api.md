# Mapa de Evidências - API Testing - Restful-Booker

| Caso | Pasta | Nome do arquivo | O que foi evidenciado |
|---|---|---|---|
| CT-API-001 | `evidencias/api/auth/` | `CT-API-001-health-ping.png` | Print do Postman mostrando request `GET /ping`, status `201` e response. |
| CT-API-002 | `evidencias/api/auth/` | `CT-API-002-auth-criar-token.png` | Print do Postman mostrando status `200`, campo `token` na resposta e variável `token` preenchida. |
| CT-API-003 | `evidencias/api/auth/` | `CT-API-003-auth-credenciais-invalidas.png` | Print do Postman mostrando tentativa com credenciais inválidas e ausência de token válido. |
| CT-API-004 | `evidencias/api/booking/` | `CT-API-004-listar-bookings.png` | Print do Postman mostrando `GET /booking`, status `200` e lista com `bookingid`. |
| CT-API-005 | `evidencias/api/booking/` | `CT-API-005-criar-booking.png` | Print do Postman mostrando `POST /booking`, status `200`, `bookingid` e payload retornado. |
| CT-API-006 | `evidencias/api/booking/` | `CT-API-006-consultar-booking-criado.png` | Print do Postman mostrando `GET /booking/{{bookingId}}`, status `200` e dados da reserva. |
| CT-API-007 | `evidencias/api/booking/` | `CT-API-007-atualizar-booking-completo.png` | Print do Postman mostrando `PUT /booking/{{bookingId}}`, status `200` e dados atualizados. |
| CT-API-008 | `evidencias/api/booking/` | `CT-API-008-atualizar-booking-parcial.png` | Print do Postman mostrando `PATCH /booking/{{bookingId}}`, status `200` e response body completo incluindo os campos que foram alterados |
| CT-API-009 | `evidencias/api/booking/` | `CT-API-009-deletar-booking.png` | Print do Postman mostrando `DELETE /booking/{{bookingId}}` e status `201`. |
| CT-API-010 | `evidencias/api/booking/` | `CT-API-010-consultar-booking-deletado.png` | Print do Postman mostrando consulta do ID deletado e status `404` ou comportamento observado. |
| CT-API-011 | `evidencias/api/validacoes/` | `CT-API-011-criar-sem-firstname.png` | Print do Postman mostrando request sem `firstname`, status `500` retornado e response. |
| CT-API-012 | `evidencias/api/validacoes/` | `CT-API-012-criar-sem-lastname.png` | Print do Postman mostrando request sem `lastname`, status `500` retornado e response. |
| CT-API-013 | `evidencias/api/validacoes/` | `CT-API-013-criar-sem-totalprice.png` | Print do Postman mostrando request sem `totalprice`, status `500` retornado e response. |
| CT-API-014 | `evidencias/api/validacoes/` | `CT-API-014-criar-datas-invalidas.png` | Print do Postman mostrando request com `checkout` anterior ao `checkin`, status `200` retornado e response. |
| CT-API-015 | `evidencias/api/booking/` | `CT-API-015-filtrar-por-firstname.png` | Print do Postman mostrando filtro por `firstname`, status `200` e lista retornada. |
| CT-API-016 | `evidencias/api/booking/` | `CT-API-016-filtrar-por-datas.png` | Print do Postman mostrando filtro por `checkin` e `checkout`, status `200` e lista vazia retornada. |
| CT-API-017 | `evidencias/api/seguranca/` | `CT-API-017-atualizar-sem-token.png` | Print do Postman mostrando tentativa de `PUT` sem token e status `403` de rejeição. |
| CT-API-018 | `evidencias/api/seguranca/` | `CT-API-018-deletar-sem-token.png` | Print do Postman mostrando tentativa de `DELETE` sem token e status `403` de rejeição. |
| CT-API-019 | `evidencias/api/performance/` | `CT-API-019-performance-runner.png` | Print do Collection Runner mostrando iterações, falhas e tempos de resposta. |
