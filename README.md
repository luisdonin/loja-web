# loja-web

Loja Web do Projeto Prático 2 (TSIN36B).

Sistema síncrono, **sem suporte a comunicação assíncrona**: não conhece o RabbitMQ. Exibe e permite gerenciar produtos persistidos no MongoDB, consulta endereços por CEP via REST e grava cada compra confirmada no MongoDB com status `AGUARDANDO_PAGAMENTO` — o Change Stream do Gerenciador de Eventos dá continuidade ao fluxo. Na primeira execução, o catálogo vazio é preenchido com os produtos definidos em `src/main/resources/produtos.json`.

## Páginas e endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/` | Catálogo de produtos (Thymeleaf) |
| GET | `/cep/{cep}` | Preenchimento automático do endereço |
| POST | `/compras` | Confirmação da compra (persistência no MongoDB) |
| GET | `/api/produtos` | Lista os produtos |
| GET | `/api/produtos/{id}` | Consulta um produto |
| POST | `/api/produtos` | Cadastra um produto |
| PUT | `/api/produtos/{id}` | Atualiza um produto |
| DELETE | `/api/produtos/{id}` | Exclui um produto |

A tela inicial permite cadastrar, editar e excluir produtos. O endpoint `POST` e o `PUT` recebem JSON com `nome`, `urlImagem` (opcional), `preco` e `quantidadeEmEstoque`.

Porta: `8080`
