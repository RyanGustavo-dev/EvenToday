# Visão do Produto

O EvenToday é uma plataforma de eventos e venda de ingressos: organizadores cadastram eventos, locais e tipos de ingresso, e compradores consultam os eventos e compram seus ingressos.

**Problema.** Quem organiza evento pequeno ou médio hoje vende por WhatsApp ou planilha, ou paga taxas altas para plataformas grandes. No primeiro caso, perde o controle de quantos ingressos existem e de quem pagou. No segundo, abre mão de parte do que arrecada.

**Proposta.** Uma plataforma com taxa de serviço menor e transparente, mostrada ao comprador antes do pagamento, para que organizadores e compradores paguem um valor mais justo.

**Por que é interessante tecnicamente.** Vender ingresso é um problema de consistência: dois compradores não podem levar o último ingresso, um pagamento repetido não pode cobrar duas vezes e uma reserva que expira precisa devolver o estoque. O projeto também começa como um monólito modular, estruturado para um dia virar microsserviços.

## Atores do sistema inteiro

| Ator | O que faz |
| --- | --- |
| Visitante | Consulta eventos publicados, sem precisar de conta |
| Organizador | Cria e gerencia seus locais, eventos e tipos de ingresso; acompanha as vendas pelo dashboard |
| Comprador | Compra ingressos e consulta os seus |
| Admin | Dá suporte a organizadores e compradores: edita dados a pedido, suspende evento ou organização que viole as regras e define a taxa de serviço. Toda ação dele fica registrada |
| Staff de portaria | Valida os ingressos na entrada do evento |
| Gateway de pagamento (sistema externo) | Processa cobranças e avisa o resultado |

## Escopo da fase 1: catálogo de eventos

### Dentro
- Cadastro e consulta de locais
- Cadastro e gestão de eventos, incluindo publicar e cancelar
- Cadastro de tipos de ingresso de cada evento
- Consulta pública (listagem e detalhe) dos eventos publicados
- Validação de entrada e erros em formato padronizado
- Migrations, testes, documentação e CI

### Fora (entra nas fases seguintes)
- Login, cadastro de usuários e papéis, incluindo o admin (fase 2)
- Organizações e evento com dono (fase 2)
- Lotes de preço e janela de venda (fase 3)
- Compra, reserva e controle de estoque (fase 4)
- Pagamento simulado (fase 5)
- Emissão de ingresso, QR Code e e-mails (fase 6)
- Check-in e reembolso (fase 7)
- Dashboard do organizador (fase a definir)

### Fora do sistema inteiro (nem na v1.0)
Front-end, pagamento real com gateway de verdade, assentos marcados, app mobile, cupons e revenda de ingressos.

## Premissas
1. Na fase 1 não existe login, então a API é aberta: qualquer um cadastra e edita. Isso serve só para desenvolvimento, e a fase 2 protege as rotas.
2. O local é compartilhado: pode receber eventos de qualquer organizador. Só ganha dono quando existirem organizações.
3. O visitante vê apenas eventos publicados. Rascunho só aparece para quem gerencia.
4. Um mesmo usuário pode ser comprador e organizador.

## Glossário

- **Evento**: algo que acontece numa data e hora definidas, num local, criado por um organizador. Tem nome, descrição e uma situação (rascunho, publicado, cancelado...).
- **Local**: lugar físico onde eventos acontecem, com nome e endereço. Um local pode receber vários eventos.
- **TipoIngresso**: categoria de ingresso de um evento (pista, camarote...), com preço e quantidade. É o que está à venda. Se meia e inteira são dois tipos ou uma modalidade do mesmo tipo ainda está em aberto.]
- **Ingresso**: documento individual, emitido depois da compra, com código único. Dá direito à entrada de uma pessoa e pertence a um comprador e a um TipoIngresso.
- **Pedido (compra)**: ato de um comprador reservar e pagar um ou mais ingressos de um mesmo evento. Um pedido com 3 ingressos é uma compra só.
- **Taxa de serviço**: valor cobrado pela plataforma sobre a venda, mostrado ao comprador antes do pagamento.
- **Usuário**: pessoa com conta, com papel de Admin, Organizador ou Comprador.
- **Visitante**: pessoa sem conta que apenas consulta eventos.