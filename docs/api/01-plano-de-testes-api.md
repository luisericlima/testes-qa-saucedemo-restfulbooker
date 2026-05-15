# Plano de Testes - API Testing - Restful-Booker

## 1. Objetivo

Validar os principais endpoints da API Restful-Booker, cobrindo autenticação, CRUD de reservas, filtros, tratamento de erros, validações obrigatórias, segurança e performance.

## 2. Escopo

- Health check
- Autenticação
- Listagem de reservas
- Filtros por nome e data
- Criação de reserva
- Consulta de reserva por ID
- Atualização total de reserva
- Atualização parcial de reserva
- Exclusão de reserva
- Validação de campos obrigatórios
- Testes negativos
- Testes de segurança 
- Performance atráves do Postman Runner

### Fora de escopo (Não realizado)

- Validação direta em banco de dados

## 3. Ambiente

| Item | Valor |
|---|---|
| API | Restful-Booker |
| Base URL | https://restful-booker.herokuapp.com |
| Ferramenta | Postman |
| Environment | Restful Booker - Test |
| Data da execução | 13/05/2026 |
| Responsável | Luis Eric |


## 4. Dados de teste

```json
{
  "username": "admin",
  "password": "password123"
}
```

## 5. Estratégia de testes

A execução será feita usando a collection no Postman. Os requests possuem scripts de validações, sendo eles:

- Validar status code
- Capturar token
- Capturar bookingid criado
- Validar campos principais da resposta

## 6. Necessários para execução

- Postman instalado
- Collection importada
- Environment importado e selecionado
- API acessível

## 7. Registros e obrigações

- Todos os cenários obrigatórios executados
- Evidências salvas
- Bugs documentados
- Riscos e melhorias documentados
- Resultados documentados
