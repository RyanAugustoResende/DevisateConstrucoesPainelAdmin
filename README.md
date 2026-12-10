# Devisate Construções: Painel Administrativo

Painel administrativo de desktop, feito em Java, para a **Devisate Construções**, um sistema de locação de equipamentos de construção.

Ele faz parte do projeto [locacao-devisate](https://github.com/byfranca/locacao-devisate), desenvolvido em PHP. Os dois usam o **mesmo banco de dados MySQL**, então o que é cadastrado no sistema web aparece no painel.

## Para que serve

O painel permite que o administrador acompanhe as informações da empresa. Ele é somente para consulta: não cadastra, edita nem exclui dados.

- **Dashboard:** total de equipamentos, clientes e locações, com gráficos de locações por mês e por categoria
- **Equipamentos:** lista com imagem, categoria, marca, modelo, estoque e preços, com pesquisa por nome
- **Clientes:** lista dos clientes, com pesquisa por nome, e-mail ou documento

As áreas de Empréstimos e Manutenções aparecem no menu, mas ainda não estão disponíveis.

## Tecnologias

- Java 25
- JavaFX
- MySQL
- Maven

## Como rodar

1. Instale o Java 25.
2. Tenha o banco de dados do projeto [locacao-devisate](https://github.com/byfranca/locacao-devisate) criado e em funcionamento.
3. Copie o arquivo `.env.example`, renomeie a cópia para `.env` e preencha com os dados do banco:

   ```env
   DB_URL=jdbc:mysql://localhost:3306/nome_do_banco
   DB_USER=seu_usuario
   DB_PASSWORD=sua_senha
   ```

4. Na pasta do projeto, execute:

   ```bash
   # Windows
   mvnw.cmd clean javafx:run
 
   # Linux ou macOS
   ./mvnw clean javafx:run
   ```

## Sobre o projeto

Trabalho acadêmico do curso técnico em Desenvolvimento de Sistemas.

## **Autores**
| [<img src="https://github.com/byFranca.png" width="80" style="border-radius:50%"/>](https://github.com/byFranca) | [<img src="https://github.com/RyanAugustoResende.png" width="80" style="border-radius:50%"/>](https://github.com/RyanAugustoResende) | [<img src="https://github.com/apothesi.png" width="80" style="border-radius:50%"/>](https://github.com/apothesi)|
|:---:|:---:|:---:|
| **Miguel França** | **Ryan Resende** | **Murilo Souza Targa** |
| [github.com/byFranca](https://github.com/byFranca) | [github.com/RyanAugustoResende](https://github.com/RyanAugustoResende) | [github.com/apothesi](https://github.com/apothesi)|