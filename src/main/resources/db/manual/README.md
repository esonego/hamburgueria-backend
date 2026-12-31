# Migração do fluxo de pedidos

O script `001_fluxo_pedidos.sql` é manual. Antes de iniciar a nova versão, faça backup do banco e pare as instâncias antigas da aplicação. Execute o script no banco correto com `psql` e `ON_ERROR_STOP=1`.

O script preserva a tabela legada `bedidas`, copia os registros para `bebidas` e interrompe a transação se houver conflitos de IDs ou itens com uma combinação inválida de produtos. Resolva esses conflitos antes de executar novamente. O script preenche preços históricos ausentes com os preços atuais do catálogo, pois os valores originais não podem ser recuperados automaticamente.

A aplicação usa `ddl-auto=validate`. A migração deve ser concluída antes de iniciar a aplicação.

## Contrato de pedidos

`POST /pedidos` aceita cliente opcional e uma lista opcional de itens. Cada item deve informar exatamente um dos campos `lanche` ou `bebida`. A quantidade padrão é 1. Os adicionais são IDs, por exemplo `"adicionais": [1, 2]`.

Os preços dos produtos e adicionais são registrados na inclusão do item. A quantidade multiplica o preço do produto e dos adicionais. Ao editar a quantidade, os preços dos vínculos existentes são preservados. Alterar o produto registra o preço atual do novo produto.

`GET /adicionais?lancheId=1` retorna os adicionais universais e os específicos do lanche. No cadastro de adicional, omitir `lanche` define disponibilidade universal.

`GET /pedidos/{id}/resumo` retorna itens e `totalPedido`. O campo `totalAtual` permanece disponível como alias do total registrado.

`PATCH /pedidos/{id}/finalizar` finaliza um pedido com pelo menos um item. A operação é idempotente. Pedidos finalizados e seus itens não podem ser alterados ou excluídos.
