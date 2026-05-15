## BUG-UI-003 - Produtos exibem a mesma imagem após login com problem_user

| Campo | Detalhe |
|---|---|
| ID | BUG-UI-003 |
| Caso relacionado | CT-UI-004 |
| Funcionalidade | Login / Listagem de produtos |
| Usuário utilizado | `problem_user` |
| Tela | Products |
| Prioridade | Média |
| Status | Aberto |

### Descrição

Após realizar login com o usuário `problem_user`, a aplicação redireciona corretamente para a página de produtos. Porém, todos os produtos são exibidos com a mesma imagem.

### Resultado esperado

Cada produto deveria exibir sua imagem correspondente.

### Resultado obtido

Todos os produtos foram exibidos com a mesma imagem, por mais que eles possuamm nomes, descrições e preços diferentes.

### Evidência
![alt text](../evidencias/ui/login/CT-UI-004-login-problem-user.png)

### Impacto

A inconsistência visual pode confundir o usuário, dificultar a identificação dos produtos e prejudicar a experiência de compra.

### Sugestão de correção

Verificar o carregamento das imagens vinculadas aos produtos para o usuário `problem_user`, garantindo que cada item utilize a imagem correta.