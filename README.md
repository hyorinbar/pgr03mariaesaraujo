Os dois construtores de Usuario permitem criar usuários em diferentes situações.
O construtor simplificado é utilizado para novos cadastros, enquanto o completo permite criar um usuário já com seus perfis e vínculos.

### Task 02 — Remoção da estrutura antiga

Foram removidas as classes e os testes relacionados à implementação antiga de persistência, que não serão mais utilizados após a adoção do Spring Data JPA.

O arquivo `pom.xml` também foi atualizado para incluir as dependências necessárias aos testes do Spring Boot.

**Resumo das alterações (`git diff --stat HEAD`):**

- 3 arquivos alterados;
- 31 linhas adicionadas;
- 118 linhas removidas.