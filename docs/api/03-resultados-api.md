# Resultados dos Testes - API Testing - Restful-Booker

| ID | Cenário | Status | Status HTTP obtido | Evidência | Bug vinculado |
|---|---|---|---|---|---|
| CT-API-001 | Health check | Passou | 201 | evidencias/api/auth/CT-API-001-health-ping.png | - |
| CT-API-002 | Criar token | Passou | 200 | evidencias/api/auth/CT-API-002-auth-criar-token.png | - |
| CT-API-003 | Credenciais inválidas | Passou | 200 | evidencias/api/auth/CT-API-003-auth-credenciais-invalidas.png | - |
| CT-API-004 | Listar reservas | Passou | 200 | evidencias/api/booking/CT-API-004-listar-bookings.png | - |
| CT-API-005 | Criar reserva | Passou | 200 | evidencias/api/booking/CT-API-005-criar-booking.png | - |
| CT-API-006 | Consultar reserva criada | Passou | 200 | evidencias/api/booking/CT-API-006-consultar-booking-criado.png | - |
| CT-API-007 | Atualizar reserva completa | Passou | 200 | evidencias/api/booking/CT-API-007-atualizar-booking-completo.png | - |
| CT-API-008 | Atualizar reserva parcial | Passou | 200 | evidencias/api/booking/CT-API-008-atualizar-booking-parcial.png | - |
| CT-API-009 | Deletar reserva | Passou | 201 | evidencias/api/booking/CT-API-009-deletar-booking.png | - |
| CT-API-010 | Consultar reserva deletada | Passou | 404 | evidencias/api/booking/CT-API-010-consultar-booking-deletado.png | - |
| CT-API-011 | Criar reserva sem firstname | Falhou | 500 | evidencias/api/validacoes/CT-API-011-criar-sem-firstname.png | BUG-API-001 |
| CT-API-012 | Criar reserva sem lastname | Falhou | 500 | evidencias/api/validacoes/CT-API-012-criar-sem-lastname.png | BUG-API-001 |
| CT-API-013 | Criar reserva sem totalprice | Falhou | 500 | evidencias/api/validacoes/CT-API-013-criar-sem-totalprice.png | BUG-API-001 |
| CT-API-014 | Criar reserva com datas inválidas | Falhou | 200 | evidencias/api/validacoes/CT-API-014-criar-datas-invalidas.png | BUG-API-002 |
| CT-API-015 | Buscar por firstname | Passou | 200 | evidencias/api/booking/CT-API-015-filtrar-por-firstname.png | - |
| CT-API-016 | Buscar por datas | Falhou | 200 | evidencias/api/booking/CT-API-016-filtrar-por-datas.png | BUG-API-003 |
| CT-API-017 | Atualizar sem token | Passou | 403 | evidencias/api/seguranca/CT-API-017-atualizar-sem-token.png | - |
| CT-API-018 | Deletar sem token | Passou | 403 | evidencias/api/seguranca/CT-API-018-deletar-sem-token.png | - |
| CT-API-019 | Teste Performance | Passou | N/A | evidencias/api/performance/CT-API-019-performance-runner.png | - |

## Resumo

| Métrica | Quantidade |
|---|---:|
| Total de casos | 19 |
| Passou | 14 |
| Falhou | 5 |
| Pendente | 0 |

