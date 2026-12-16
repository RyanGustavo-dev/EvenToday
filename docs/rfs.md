# Documento de Requisitos — EvenToday

## 1. Requisitos Funcionais (RF)

### RF001 — Gerenciar eventos

O sistema deve permitir criar, consultar, atualizar e excluir eventos.

**Critérios de aceite:**
- Deve permitir cadastrar um evento informando nome, descrição, capacidade, data, status e local.
- Deve permitir consultar todos os eventos cadastrados.
- Deve permitir consultar um evento específico pelo seu identificador.
- A consulta de um evento deve apresentar suas informações e os tipos de ingresso associados.
- Deve permitir atualizar os dados de um evento existente.
- Deve permitir excluir um evento cadastrado.
- Deve validar os campos obrigatórios durante o cadastro.

### RF002 — Gerenciar locais

O sistema deve permitir criar, consultar, atualizar e excluir locais onde os eventos serão realizados.

**Critérios de aceite:**
- Deve permitir cadastrar um local informando nome, logradouro, bairro, cidade e estado.
- Deve permitir consultar todos os locais cadastrados.
- Deve permitir consultar um local específico pelo seu identificador.
- Deve permitir atualizar os dados de um local existente.
- Deve permitir excluir um local cadastrado.
- Deve validar o preenchimento dos campos obrigatórios.

### RF003 — Gerenciar tipos de ingresso

O sistema deve permitir criar, consultar, atualizar e excluir tipos de ingresso associados aos eventos.

**Critérios de aceite:**
- Deve permitir cadastrar um tipo de ingresso informando valor, modalidade, categoria e evento associado.
- Deve permitir consultar todos os tipos de ingresso cadastrados.
- Deve permitir consultar um tipo de ingresso específico pelo seu identificador.
- Deve permitir atualizar os dados de um tipo de ingresso existente.
- Deve permitir excluir um tipo de ingresso cadastrado.
- Deve permitir identificar a qual evento cada tipo de ingresso pertence.
- Deve validar a existência do evento informado durante o cadastro.

---

## 2. Regras de Negócio (RN)

### RN001 — Data do evento

A data informada para um evento deve ser futura em relação à data atual.

### RN002 — Capacidade do evento

A capacidade máxima de participantes deve ser definida no cadastro do evento.

### RN003 — Status do evento

Um evento deve possuir um status válido dentre as opções disponíveis:
- DISPONIVEL
- CANCELADO
- ESGOTADO
- PAUSADO
- RASCUNHO

### RN004 — Associação entre evento e local

Todo evento deve estar associado a um local cadastrado no sistema.

### RN005 — Associação entre evento e tipo de ingresso

Todo tipo de ingresso deve estar associado a um evento existente.

### RN006 — Valor do tipo de ingresso

Todo tipo de ingresso deve possuir um valor informado.

### RN007 — Capacidade e tipos de ingresso

A capacidade de participantes pertence ao evento. Os tipos de ingresso representam categorias ou modalidades de ingresso e não possuem quantidade individual definida nesta etapa do sistema.

---

## 3. Requisitos Não Funcionais (RNF)

### RNF001 — Arquitetura da aplicação

O sistema deve ser desenvolvido utilizando a linguagem Java e o framework Spring Boot.

### RNF002 — Persistência de dados

O sistema deve utilizar banco de dados relacional para armazenar as informações de eventos, locais e tipos de ingresso.

### RNF003 — Gerenciamento de banco de dados

O controle e versionamento das alterações na estrutura do banco de dados devem ser realizados utilizando Flyway.

### RNF004 — Identificação de registros

Os registros das entidades principais devem possuir identificadores únicos do tipo UUID.

### RNF005 — Validação de dados

O sistema deve utilizar mecanismos de validação para impedir o recebimento de dados inválidos ou que não atendam aos campos obrigatórios.

### RNF006 — Tratamento de erros

O sistema deve possuir tratamento centralizado de exceções, retornando respostas HTTP adequadas para erros de validação e operações inválidas.

### RNF007 — API

A aplicação deve disponibilizar suas funcionalidades por meio de uma API REST, utilizando os métodos HTTP adequados para cada operação.

---

## 4. Observações sobre o escopo

Este documento descreve os requisitos da etapa atual do EvenToday.

Funcionalidades como autenticação de usuários, compra de ingressos, processamento de pagamentos, geração de QR Code e validação de entrada em eventos não fazem parte do escopo documentado nesta etapa.

Essas funcionalidades poderão ser adicionadas em versões futuras do sistema.