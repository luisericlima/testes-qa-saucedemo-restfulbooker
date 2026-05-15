## BUG-UI-001 - Checkout marca todos os campos como inválidos quando apenas um campo obrigatório está ausente

| Campo | Detalhe |
|---|---|
| ID | BUG-UI-001 |
| Casos relacionados | CT-UI-016, CT-UI-017, CT-UI-018 |
| Funcionalidade | Checkout |
| Tela | Checkout: Your Information |
| Prioridade | Média |
| Status | Aberto |

### Descrição

Ao tentar avançar no checkout com apenas um campo obrigatório ausente, a aplicação exibe corretamente a mensagem de erro correspondente ao campo vazio. Porém, visualmente, todos os campos do formulário são destacados como inválidos, inclusive os campos preenchidos corretamente.

### Cenários impactados

| Caso | Campo ausente | Mensagem exibida | Comportamento visual observado |
|---|---|---|---|
| CT-UI-016 | `First Name` | `Error: First Name is required` | Todos os campos foram marcados como inválidos |
| CT-UI-017 | `Last Name` | `Error: Last Name is required` | Todos os campos foram marcados como inválidos |
| CT-UI-018 | `Postal Code` | `Error: Postal Code is required` | Todos os campos foram marcados como inválidos |

### Resultado esperado

A aplicação deveria destacar visualmente apenas o campo obrigatório ausente ou inválido, mantendo os campos preenchidos corretamente sem indicação de erro.

### Resultado obtido

A aplicação bloqueou corretamente o avanço e exibiu a mensagem adequada, porém marcou visualmente todos os campos como inválidos.

### Evidências
![alt text](../evidencias/ui/checkout/CT-UI-016-checkout-sem-first-name.png)
![alt text](../evidencias/ui/checkout/CT-UI-017-checkout-sem-last-name.png)
![alt text](../evidencias/ui/checkout/CT-UI-018-checkout-sem-postal-code.png)

### Impacto

Esse comportamento pode confundir o usuário, pois campos preenchidos corretamente aparentam estar incorretos. Isso prejudica a experiência do usuário e pode dificultar a correção do formulário por parte do usuário.

### Sugestão de melhoria

Corrigir a validação visual do formulário para destacar como erro apenas o campo obrigatório que está ausente ou inválido.