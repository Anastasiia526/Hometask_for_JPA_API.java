Create database book_author;

USE book_author;

DROP TABLE author1;
DROP TABLE book1;
DROP TABLE book1_author1;

CREATE TABLE author1
(
    id INT(11) PRIMARY KEY NOT NULL AUTO_INCREMENT,
    name VARCHAR(45)
);
CREATE TABLE book1
(
    id INT(11) PRIMARY KEY NOT NULL AUTO_INCREMENT,
    name VARCHAR(45),
    author1_id INT(11)
);

CREATE TABLE book1_author1
(
book1_id int(11),
author1_id int(11),
primary key(author1_id, book1_id),
foreign key(book1_id) references book1 (id) ON DELETE CASCADE,
foreign key(author1_id) references author1 (id) ON DELETE CASCADE
);

INSERT INTO author1 (name) VALUE ('Leo');
INSERT INTO author1 (name) VALUE ('Fyodor');
INSERT INTO book1 (name) VALUE ('War and Peace');
INSERT INTO book1 (name) VALUE ('Crime and Punishment');

INSERT INTO book1_author1 (book1_id, author1_id) VALUES (1, 1);
INSERT INTO book1_author1 (book1_id, author1_id) VALUES (2, 1);

SELECT b.name, a.name FROM book1 b
JOIN book1_author1 ba ON b.id = ba.book1_id
JOIN author1 a ON ba.author1_id = a.id
order by b.name;