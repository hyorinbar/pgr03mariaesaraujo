Os dois construtores de Usuario permitem criar usuários em diferentes situações.
O construtor simplificado é utilizado para novos cadastros, enquanto o completo permite criar um usuário já com seus perfis e vínculos.

### Task 02 — Remoção da estrutura antiga

Foram removidas as classes e os testes relacionados à implementação antiga de persistência, que não serão mais utilizados após a adoção do Spring Data JPA.

O arquivo `pom.xml` também foi atualizado para incluir as dependências necessárias aos testes do Spring Boot.

**Resumo das alterações (`git diff --stat HEAD`):**

- 3 arquivos alterados;
- 31 linhas adicionadas;
- 118 linhas removidas.

# Atividade 24 – Lombok e Logs

Nesta atividade, fiz algumas alterações no projeto para utilizar o Lombok e implementar logs.

### 1. Lombok

Adicionei a dependência do Lombok no `pom.xml` e configurei o processamento de anotações no Maven.

Nas entidades, utilizei anotações como `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@ToString` e `@EqualsAndHashCode`, conforme necessário.

### 2. Services e Controllers

Utilizei `@RequiredArgsConstructor` nas classes de serviços e controladores, deixando os atributos de dependência como `final`. Assim, não foi mais necessário escrever os construtores manualmente nessas classes.

### 3. Logs

Adicionei `@Slf4j` na classe `UsuarioService` e utilizei `log.info()` para registrar operações de cadastro, atualização e exclusão de usuários.

### 4. Hibernate

Desativei a exibição dos comandos SQL do Hibernate no console para deixar a saída mais organizada.

### 5. Testes

Depois das alterações, executei o Clean and Build pelo NetBeans e o resultado foi `BUILD SUCCESS`. Também executei a aplicação para verificar se os logs estavam aparecendo corretamente.

### 6. Capturas de tela

As imagens desta atividade estão salvas nesta pasta, mostrando a tela inicial da aplicação e os registros de log no console.