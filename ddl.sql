CREATE DATABASE library;

USE library;

DROP TABLE author;
DROP TABLE book;

CREATE TABLE author
(
    id INT(11) AUTO_INCREMENT NOT NULL,
    name VARCHAR(45),
    primary key(id)
);
CREATE TABLE book
(
    id int(11) NOT NULL AUTO_INCREMENT,
    name VARCHAR(45),
    author_id int(11),
    primary key(id)
);
