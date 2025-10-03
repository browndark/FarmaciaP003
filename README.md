# MedsFX (v0)

Primeiro passo (branch 1): app JavaFX mínimo em MVC com tabela e formulário simples.

## Rodar
- Requisitos: JDK 17+, Maven 3.9+
- `mvn javafx:run`

## Próximos branches
1. **branch-01-model-cli** (este v0): MVC + tabela + CRUD em memória.
2. **branch-02-persistencia-csv**: carregar/salvar `src/main/resources/data/medicamentos.csv` com `;`.
3. **branch-03-relatorios-ui**: relatórios com Stream API (estoque baixo, vencimento 30 dias, total por fornecedor etc.) e validações.
