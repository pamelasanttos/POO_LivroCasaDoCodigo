INSERT INTO propriedade (nome, valor, descricao, categoria) VALUES
('server.port', '8080', 'Porta padrão do servidor', 'servidor'),
('spring.datasource.url', 'jdbc:h2:mem:meuBancoDeDados', 'URL do banco H2', 'banco'),
('spring.h2.console.enabled', 'true', 'Console H2 habilitado', 'banco'),
('spring.jpa.show-sql', 'true', 'Mostra SQL no console', 'jpa'),
('spring.thymeleaf.cache', 'false', 'Desativa cache do Thymeleaf', 'frontend');
