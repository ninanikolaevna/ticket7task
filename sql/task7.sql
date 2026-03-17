-- ==========================================
-- Билет №7 - Решение задачи
-- ==========================================

-- Таблица авторов
CREATE TABLE author (
                        id INT PRIMARY KEY,
                        name VARCHAR(100)
);

-- Таблица книг
CREATE TABLE book (
                      name VARCHAR(200),
                      author_id INT,
                      FOREIGN KEY (author_id) REFERENCES author(id)
);

-- Тестовые данные
INSERT INTO author (id, name) VALUES
                                  (1, 'Лев Толстой'),
                                  (2, 'Федор Достоевский');

INSERT INTO book (name, author_id) VALUES
                                       ('Война и мир', 1),
                                       ('Анна Каренина', 1),
                                       ('Преступление и наказание', 2);

-- РЕШЕНИЕ: все книги Льва Толстого
SELECT
    b.name AS book_name
FROM
    book b
        INNER JOIN author a ON b.author_id = a.id
WHERE
    a.name = 'Лев Толстой';