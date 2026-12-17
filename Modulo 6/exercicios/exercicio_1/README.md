# Exercício Spring Boot: catálogo de produtos

API REST em camadas com controller, service, repository, entidade e DTOs. Os dados ficam em memória e são perdidos quando a aplicação é encerrada.

## Executar

Abra este diretório como projeto Maven no IntelliJ, recarregue o `pom.xml` e execute `Application.java`.

## Rotas

- `GET /produtos` — lista os produtos.
- `GET /produtos/{id}` — consulta um produto.
- `POST /produtos` — cadastra um produto. Corpo: `{"nome":"Caderno","preco":19.90}`.
- `PATCH /produtos/{id}` — atualiza um ou ambos os campos. Exemplo: `{"preco":21.50}`.
- `DELETE /produtos/{id}` — exclui o produto.

O identificador é gerado automaticamente. Preços negativos, nomes vazios e IDs inexistentes retornam erros HTTP apropriados.
