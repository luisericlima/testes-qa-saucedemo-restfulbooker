# Variáveis de Ambiente - API Testing

Environment: **Restful Booker - Manual QA**

| Variável | Valor inicial | Uso |
|---|---|---|
| `baseUrl` | `https://restful-booker.herokuapp.com` | URL base da API |
| `username` | `admin` | Usuário de autenticação |
| `password` | `password123` | Senha de autenticação |
| `token` | vazio | Token retornado no `/auth` |
| `bookingId` | vazio | ID da reserva criada |
| `firstname` | `Luis Eric` | Nome usado nos testes |
| `lastname` | `QA` | Sobrenome usado nos testes |
| `checkin` | `2026-06-01` | Data de check-in |
| `checkout` | `2026-06-05` | Data de check-out |

## Observações

- A variável `token` é preenchida automaticamente pelo request `AUTH - Criar token`.
- A variável `bookingId` é preenchida automaticamente pelo request `BOOKING - Criar reserva`.
- Caso o ambiente da API seja resetado, execute novamente o fluxo de criação de reserva.
