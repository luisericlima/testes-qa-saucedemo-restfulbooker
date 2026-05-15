## BUG-UI-002 - Problemas de acessibilidade na página de login

| Campo | Detalhe |
|---|---|
| ID | BUG-UI-002 |
| Casos relacionados | CT-UI-023 |
| Funcionalidade | Login |
| Tela | Página de login |
| Prioridade | Média |
| Status | Aberto |

### Descrição

Foram identificados problemas de acessibilidade na página de login do Sauce Demo. Durante a navegação por teclado, o foco visual não é apresentado de forma clara.

### Cenário impactado

| Caso | Problema identificado |
|---|---|
| CT-UI-023 | Elemento em foco não é exibido de forma clara durante navegação por teclado |

### Resultado esperado

A aplicação deveria exibir foco visível em todos os elementos interativos acessados via teclado e possuir estrutura semântica adequada para navegação por tecnologias assistivas.

### Resultado obtido

A aplicação não apresentou foco visual claro durante a navegação por teclado

### Evidências
![alt text](../evidencias/ui/acessibilidade/CT-UI-023-navegacao-teclado.png)
![alt text](../evidencias/ui/acessibilidade/CT-UI-023-navegacao-teclado2.png)

### Impacto

Esses problemas podem dificultar ou impedir a navegação de usuários que dependem do teclado, leitores de tela ou outras tecnologias assistivas.

### Sugestão de melhoria

Adicionar estilos visuais claros para o estado de foco dos elementos interativos e estruturar a página com elementos semânticos HTML, como `<main>`, `<header>` e `<footer>`.