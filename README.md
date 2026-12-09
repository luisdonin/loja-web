# loja-web

Loja Web do Projeto Prático 2 (TSIN36B).

Sistema síncrono, **sem suporte a comunicação assíncrona**: não conhece o RabbitMQ. Exibe um catálogo local de produtos, consulta endereços por CEP via REST e grava cada compra confirmada no MongoDB com status `AGUARDANDO_PAGAMENTO` — o Change Stream do Gerenciador de Eventos dá continuidade ao fluxo.

## Páginas e endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/` | Catálogo de produtos (Thymeleaf) |
| GET | `/cep/{cep}` | Preenchimento automático do endereço |
| POST | `/compras` | Confirmação da compra (persistência no MongoDB) |

Porta: `8080`
