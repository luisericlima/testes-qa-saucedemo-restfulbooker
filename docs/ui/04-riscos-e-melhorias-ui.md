# Riscos e Sugestões de Melhorias - UI Testing - Sauce Demo

## 1. Riscos identificados

| ID | Risco | Impacto | Probabilidade | Mitigação |
|---|---|---|---|---|
| R-UI-001 | Usuários de teste com comportamento propositalmente instável | Pode gerar falhas esperadas | Alta | Mapear usuário utilizado e evidênciar |
| R-UI-002 | Falta de validações no checkout | Pode permitir dados inconsistentes | Média | Ampliar validação de campos |
| R-UI-003 | Possíveis problemas de acessibilidade | Pode limitar uso por teclado/leitores | Média | Executar Lighthouse realizar correções apontadas |
| R-UI-004 | Lentidão com performance_glitch_user | Pode afetar experiência | Alta | Medir tempo apontado e documentar dados |

## 2. Sugestões de melhorias

| ID | Melhoria | Justificativa |
|---|---|---|
| M-UI-001 | Exibir mensagens de erro mais detalhadas no login | Melhora clareza para o usuário |
| M-UI-002 | Validar formato de CEP/código postal | Evita dados inválidos no checkout |
| M-UI-003 | Melhorar feedback visual de foco | Apoia acessibilidade por teclado |
| M-UI-004 | Exibir estado vazio do carrinho com mensagem clara | Melhora experiência do usuário quando carrinho está sem itens |
