# Riscos e Sugestões de Melhorias - API Testing - Restful-Booker

## 1. Riscos identificados

| ID | Risco | Impacto | Probabilidade | Mitigação |
|---|---|---|---|---|
| R-API-001 | Dados resetados periodicamente | IDs podem deixar de existir | Alta | Criar reserva durante os testes |
| R-API-002 | Falta de validações obrigatórias | Dados inválidos podem ser aceitos | Média | Executar cenários negativos |
| R-API-003 | Respostas inconsistentes de status code | Dificulta integração do serviço | Média | Documentar alterações de um para o outro |


## 2. Sugestões de melhorias

| ID | Melhoria | Justificativa |
|---|---|---|
| M-API-001 | Padronizar códigos HTTP para erros | Facilita consumo da API |
| M-API-002 | Retornar mensagens de erro estruturadas | Melhora diagnóstico |
| M-API-003 | Validar obrigatoriedade e tipo dos campos | Evitar dados inválidos |
| M-API-004 | Validar regra checkout maior que checkin | Evitar reserva inconsistente |
| M-API-005 | Usar autenticação com expiração explícita | Melhora a segurança |
