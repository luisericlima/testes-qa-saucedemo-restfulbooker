# Casos de Teste - UI Testing - Sauce Demo

Este documento estrutura os cenários manuais em formato BDD, utilizando **Dado, Quando e Então**.

## Convenção de status

- **Pendente:** ainda não executado
- **Passou:** resultado obtido igual ao esperado
- **Falhou:** resultado obtido diferente do esperado
- **Bloqueado:** não foi possível executar por impedimento externo

---

## Fluxo de autenticação

### CT-UI-001 - Login com usuário válido standard_user

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Login Cenário Positivo |
**Cenário:**

**Dado** que o usuário acessa a página de login do Sauce Demo  
**E** digita o usuário `standard_user`  
**E** digita a senha `secret_sauce`  
**Quando** clicar no botão **Login**  
**Então** o sistema deve redirecionar o usuário para a página `/inventory.html`  
**E** deve exibir a página de produtos  
**E** o título `Products` deve estar visível.

**Dados de teste:**

| Campo | Valor |
|---|---|
| Usuário | `standard_user` |
| Senha | `secret_sauce` |

**Resultado obtido:** Foi logado com usuário e senha válidos, após realizar login, foi redirecionado para a tela de Produtos cujo está no endpoint `/inventory.html`.    
**Status:** Passou  

---

### CT-UI-002 - Login com usuário bloqueado

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Login Cenário Negativo |

**Cenário:**

**Dado** que o usuário acessa a página de login do Sauce Demo  
**E** digita o usuário `locked_out_user`  
**E** digita a senha `secret_sauce`  
**Quando** clicar no botão **Login**  
**Então** o sistema não deve permitir o acesso  
**E** deve exibir uma mensagem informando que o usuário está bloqueado.

**Dados de teste:**

| Campo | Valor |
|---|---|
| Usuário | `locked_out_user` |
| Senha | `secret_sauce` |

**Resultado obtido:** Foi digitado usuário e senha de uma conta que está bloqueada, a aplicação reconheceu isso e não permitiu o login com esse usuário.  
**Status:** Passou  

---

### CT-UI-003 - Login com senha inválida

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Login Cenário Negativo |

**Cenário :**

**Dado** que o usuário acessa a página de login do Sauce Demo  
**E** informa o usuário `standard_user`  
**E** informa a senha `senha_invalida`  
**Quando** clicar no botão **Login**  
**Então** o sistema não deve realizar o login  
**E** deve exibir uma mensagem de erro de credenciais inválidas equivalente.

**Dados de teste:**

| Campo | Valor |
|---|---|
| Usuário | `standard_user` |
| Senha | `senha_invalida` |

**Resultado obtido:** Foi enviado usuário com senha inválida, a aplicação não permitiu o login e retornou uma mensagem informando a senha inválida.  
**Status:** Passou  

---

### CT-UI-004 - Login com problem_user

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Cenário Exploratório |
| Escopo | Login com diferentes tipos de usuários |

**Cenário:**

**Dado** que o usuário acessa a página de login do Sauce Demo  
**E** informa o usuário `problem_user`  
**E** informa a senha `secret_sauce`  
**Quando** clicar no botão **Login**  
**Então** o sistema deve permitir o acesso à página de produtos  
**E**  exibir corretamente os produtos.

**Dados de teste:**

| Campo | Valor |
|---|---|
| Usuário | `problem_user` |
| Senha | `secret_sauce` |

**Resultado obtido:**  
O login foi realizado com sucesso e o usuário foi redirecionado para a página de produtos. Porém, todos os produtos foram exibidos com a mesma imagem, não correspondendo visualmente aos itens exibidos.

**Resultado esperado:**  
Cada produto deveria exibir sua imagem correspondente, de acordo com o item listado.    
**Status:** Falhou  

---

### CT-UI-005 - Login com performance_glitch_user

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Performance |
| Escopo | Login com diferentes tipos de usuários |

**Cenário:**

**Dado** que o usuário acessa a página de login do Sauce Demo  
**E** informa o usuário `performance_glitch_user`  
**E** informa a senha `secret_sauce`  
**Quando** clicar no botão **Login**  
**Então** o sistema deve permitir o acesso à página de produtos  
**E** o tempo percebido de carregamento deve ser registrado.

**Dados de teste:**

| Campo | Valor |
|---|---|
| Usuário | `performance_glitch_user` |
| Senha | `secret_sauce` |

**Resultado obtido:**  
A aplicação realizou o login com sucesso utilizando o usuário `performance_glitch_user` e redirecionou para a página de produtos. Porém, foi observado tempo de carregamento superior ao esperado, com aproximadamente `5 segundos` até a conclusão do login.  
**Status:** Passou

**Observação:**  
Apesar da lentidão, o fluxo não foi bloqueado e o usuário conseguiu acessar a aplicação. O comportamento foi registrado como ponto de atenção de performance, pois pode impactar negativamente a experiência do usuário em cenários de login.   

**Métrica observada:**  
No DevTools, foi identificado `Interaction to Next Paint (INP)` de aproximadamente `5.032 ms`.

---

## Navegação

### CT-UI-006 - Abrir menu lateral

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Navegação entre páginas |

**Cenário:**

**Dado** que o usuário está autenticado no Sauce Demo  
**E** está na página de produtos  
**Quando** clicar no menu lateral  
**Então** o menu deve ser aberto  
**E** as opções `All Items`, `About`, `Logout` e `Reset App State` devem estar visíveis.

**Resultado obtido:** Quando clicado na barra lateral, as opções esperadas foram exibidas corretamente  
**Status:** Passou

---

### CT-UI-007 - Navegar para detalhe de produto

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Positivo |
| Escopo | Navegação entre páginas |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** clicar no nome de um produto  
**Então** o sistema deve abrir a página de detalhe do produto  
**E** deve exibir nome, imagem, descrição, preço  e botão Add to cart
**Quando** clicar em **Back to products**  
**Então** o sistema deve retornar para a listagem de produtos.

**Resultado obtido:** Quando clicado no nome do produto, ele exibiu corretamente as informações esperadas, e, ao clicar no botão Back to products,redirecionou para a página de produtos.  
**Status:** Passou  

---

## Produtos e ordenação

### CT-UI-008 - Ordenar produtos por nome A-Z

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Ordenação e filtragem de produtos |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** selecionar a ordenação **Name (A to Z)**  
**Então** os produtos devem ser exibidos em ordem alfabética crescente.

**Resultado obtido:** Ao clicar na filtragem A to Z a aplicação exibiu corretamente os produtos respeitando a ordenação selecionada.  
**Status:** Passou  

---

### CT-UI-009 - Ordenar produtos por nome Z-A

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escp´p | Ordenação e filtragem de produtos |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** selecionar a ordenação **Name (Z to A)**  
**Então** os produtos devem ser exibidos em ordem alfabética decrescente.

**Resultado obtido:** Ao selecionar a ordenação Z to A o sistema ordenou corretamente respeitando a que foi selecionada.  
**Status:** Passou  

---

### CT-UI-010 - Ordenar produtos por menor preço

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Ordenação e filtragem de produtos |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** selecionar a ordenação **Price (low to high)**  
**Então** os produtos devem ser exibidos do menor para o maior preço.

**Resultado obtido:** Ao selecionar a ordenação low to high o sistema ordenou corretamente respeitando a que foi selecionada do menor valor para o maior.  
**Status:** Passou  

---

### CT-UI-011 - Ordenar produtos por maior preço

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Ordenação e filtragem de produtos |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** selecionar a ordenação **Price (high to low)**  
**Então** os produtos devem ser exibidos do maior para o menor preço.

**Resultado obtido:** Ao selecionar a ordenação high to low o sistema ordenou corretamente respeitando a que foi selecionada do maior valor para o menor.  
**Status:** Passou  

---

## Carrinho

### CT-UI-012 - Adicionar item ao carrinho

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Gestão do carrinho |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** está na página de produtos  
**Quando** clicar em **Add to cart** em um produto  
**Então** o botão deve alterar para **Remove**  
**E** o contador do carrinho deve exibir `1`  
**Quando** acessar o carrinho  
**Então** o produto adicionado deve estar listado.

**Resultado obtido:** Na página de produtos, foi clicado no botão Add to cart, o nome do botão atualizou para remove e exibiu uma contagem no ícone de carrinho, quando foi clicado no ícone do carrinho, a aplicação redirecionou para a página de carrinho onde foi listado o produto adicionado anteriormente.  
**Status:** Passou  

---

### CT-UI-013 - Remover item do carrinho pela listagem

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Remoção de itens do carrinho |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**Quando** clicar em **Remove** na página de produtos  
**Então** o item deve ser removido do carrinho  
**E** o contador do carrinho deve ser atualizado ou removido.

**Resultado obtido:** Foi clicado no botão Remove, após, foi trocado o atual nome para Add to cart e o contador no ícone de carrinho foi removido.  
**Status:** Passou  

---

### CT-UI-014 - Remover item dentro do carrinho

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Remoção de itens do carrinho |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**E** está na página do carrinho  
**Quando** clicar em **Remove**  
**Então** o produto deve ser removido da tela do carrinho  
**E** o carrinho deve ficar vazio.

**Resultado obtido:** Botão remove clicado, após, o item foi removido da lista e o contador do carrinho foi removido.  
**Status:** Passou  

---

## Checkout

### CT-UI-015 - Fluxo completo de compra com sucesso

| Campo | Detalhe |
|---|---|
| Prioridade | Crítica |
| Tipo | Cenário Positivo |
| Escopo | Fluxo completo de compra |

**Cenário:**

**Dado** que o usuário está autenticado com `standard_user`  
**E** possui um produto adicionado ao carrinho  
**Quando** acessar o carrinho  
**E** clicar em **Checkout**  
**E** preencher First Name com `Luis Eric`  
**E** preencher Last Name com `QA`  
**E** preencher Postal Code com `62320-000`  
**E** clicar em **Continue**  
**Então** o sistema deve exibir o resumo do pedido  
**Quando** clicar em **Finish**  
**Então** a compra deve ser finalizada com sucesso  
**E** a mensagem `Thank you for your order!` deve ser exibida.

**Dados de teste:**

| Campo | Valor |
|---|---|
| First Name | `Luis Eric` |
| Last Name | `QA` |
| Postal Code | `62320-000` |

**Resultado obtido:** Nome, sobrenome e código postal preenchidos corretamente, botão continue clicado, após, foi redirecionado para a tela de resumo do pedido e botão Finish foi clicado, após, foi exibido a confirmação do pedido conforme esperado.  
**Status:** Passou  


---

### CT-UI-016 - Checkout sem preencher First Name

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Negativo |
| Escopo | Processo de checkout |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**E** está na tela de checkout  
**Quando** deixar o campo First Name vazio  
**E** preencher Last Name com `QA`  
**E** preencher Postal Code com `62320-000`  
**E** clicar em **Continue**  
**Então** o sistema deve impedir o avanço  
**E** deve exibir mensagem de erro informando que First Name é obrigatório.

**Resultado obtido:**  
A aplicação impediu corretamente o avanço no checkout e exibiu a mensagem `Error: First Name is required`. Porém, além do campo ausente, todos os campos do formulário foram marcados visualmente como inválidos.

**Resultado esperado:**  
A aplicação deveria impedir o avanço e destacar visualmente apenas o campo `First Name`, que é o campo obrigatório ausente.  
**Status:** Falhou

**Observação:**  
A regra de bloqueio funcionou corretamente, mas houve inconsistência visual na validação dos campos.  

---

### CT-UI-017 - Checkout sem preencher Last Name

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Negativo |
| Escopo | Processo de checkout |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**E** está na tela de checkout  
**Quando** preencher First Name com `Luis Eric`  
**E** deixar o campo Last Name vazio  
**E** preencher Postal Code com `62320-000`  
**E** clicar em **Continue**  
**Então** o sistema deve impedir o avanço  
**E** deve exibir mensagem de erro informando que Last Name é obrigatório.

**Resultado obtido:**  
A aplicação impediu corretamente o avanço no checkout e exibiu a mensagem `Error: Last Name is required`. Porém, além do campo ausente, todos os campos do formulário foram marcados visualmente como inválidos.

**Resultado esperado:**  
A aplicação deveria impedir o avanço e destacar visualmente apenas o campo `Last Name`, que é o campo obrigatório ausente.  
**Status:** Falhou

**Observação:**  
A regra de bloqueio funcionou corretamente, mas houve inconsistência visual na validação dos campos.  

---

### CT-UI-018 - Checkout sem preencher Postal Code

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Negativo |
| Escopo | Processo de checkout |

**Cenário :**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**E** está na tela de checkout  
**Quando** preencher First Name com `Luis Eric`  
**E** preencher Last Name com `QA`  
**E** deixar o campo Postal Code vazio  
**E** clicar em **Continue**  
**Então** o sistema deve impedir o avanço  
**E** deve exibir mensagem de erro informando que Postal Code é obrigatório.

**Resultado obtido:**  
A aplicação impediu corretamente o avanço no checkout e exibiu a mensagem `Error: Postal Code is required`. Porém, além do campo ausente, todos os campos do formulário foram marcados visualmente como inválidos.

**Resultado esperado:**  
A aplicação deveria impedir o avanço e destacar visualmente apenas o campo `Postal Code`, que é o campo obrigatório ausente.  
**Status:** Falhou

**Observação:**  
A regra de bloqueio funcionou corretamente, mas houve inconsistência visual na validação dos campos.  

---

### CT-UI-019 - Cancelar checkout

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Cenário Positivo |
| Escopo | Processo de checkout |

**Cenário:**

**Dado** que o usuário está autenticado  
**E** possui um produto adicionado ao carrinho  
**E** iniciou o processo de checkout  
**Quando** clicar em **Cancel**  
**Então** o sistema deve retornar para a tela anterior esperada  
**E** a compra não deve ser finalizada.

**Resultado obtido:** Quando foi clicado no botão Cancel, a aplicação redirecionou para a tela anterior que é a tela de carrinho e não finalizou a compra.  
**Status:** Passou  

---

## Logout

### CT-UI-020 - Realizar logout

| Campo | Detalhe |
|---|---|
| Prioridade | Alta |
| Tipo | Cenário Positivo |
| Escopo | Logout |

**Cenário:**

**Dado** que o usuário está autenticado no Sauce Demo  
**Quando** abrir o menu lateral  
**E** clicar em **Logout**  
**Então** o sistema deve redirecionar para a página de login  
**E** o acesso às páginas internas deve exigir autenticação.

**Resultado obtido:** Após clicar no logout a aplicação encerrou a seção e deslogou o usuário e redirecionou para a tela de login.  
**Status:** Passou  

---

## Responsividade

### CT-UI-021 - Validar layout em resolução mobile

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Responsividade |
| Escopo | Testes de responsividade |

**Cenário :**

**Dado** que o usuário abriu o Sauce Demo no navegador  
**E** ativou o modo responsivo no DevTools  
**E** selecionou a resolução mobile `375x667`  
**Quando** navegar pelos fluxos de login, produtos, carrinho e checkout  
**Então** os elementos devem permanecer visíveis e utilizáveis  
**E** não deve haver sobreposição impeditiva.

**Resultado obtido:** A aplicação se adaptou corretamente ao tamanho mobile.  
**Status:** Passou  


---

### CT-UI-022 - Validar layout em tablet

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Responsividade |
| Escopo | Testes de responsividade |

**Cenário :**

**Dado** que o usuário abriu o Sauce Demo no navegador  
**E** ativou o modo responsivo no DevTools  
**E** selecionou a resolução tablet `768x1024`  
**Quando** navegar pelos principais fluxos da aplicação  
**Então** o layout deve se adaptar sem perda funcional  
**E** os elementos devem permanecer acessíveis.

**Resultado obtido:** A aplicação se adaptou corretamente ao tamanho de um tablet.    
**Status:** Passou  

---

## Acessibilidade

### CT-UI-023 - Navegação básica por teclado

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Acessibilidade |
| Escopo | Testes de acessibilidade |

**Cenário:**

**Dado** que o usuário acessou o Sauce Demo  
**Quando** navegar pela aplicação utilizando a tecla Tab  
**E** acionar elementos interativos com Enter ou Espaço  
**Então** o foco deve estar visível  
**E** a ordem de tabulação deve ser lógica  
**E** os elementos interativos devem ser acionáveis por teclado.

**Resultado obtido:**  
A análise do Lighthouse retornou pontuação de acessibilidade `96`, porém identificou que o documento não possui um ponto de referência principal.

**Resultado esperado:**  
A página deveria possuir uma estrutura semântica adequada, incluindo um ponto de referência para facilitar a navegação por leitores de tela e tecnologias assistivas.  
**Status:** Falhou

---

### CT-UI-024 - Verificação básica com Lighthouse ou axe DevTools

| Campo | Detalhe |
|---|---|
| Prioridade | Média |
| Tipo | Acessibilidade |
| Escopo | Testes de acessibilidade |

**Cenário:**

**Dado** que o usuário abriu o Sauce Demo no navegador  
**E** possui Lighthouse disponível  
**Quando** executar a análise de acessibilidade na página de login  
**E** executar a análise de acessibilidade na página de produtos  
**Então** Deverá ter uma avaliação acima de 70 


**Resultado obtido:** A aplicação tem uma avaliação de 96 com base no Lighthouse mas com observação ao ponto de foco de elemento que não possui.   
**Status:** Passou  

