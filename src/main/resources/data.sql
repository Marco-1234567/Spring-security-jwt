

INSERT INTO roles (name) VALUES ("USER"), ("ADMIN");


INSERT INTO users(username, password) VALUES
("admin", "$2a$12$7aQ76cmIuLSCPFecN2dVHu344jfRjENyypppP7HEs9lxVUr1SIS2K"),
("user", "$2a$12$Q1.YOj5NDy9ofRygC9Ru4uBly8bvduHHvx1IHkYdWVzaAKNdIYd0e");


INSERT INTO user_roles(user_id, role_id) VALUES
(1, 2),
(2, 1);

