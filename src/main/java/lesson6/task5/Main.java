package lesson6.task5;

import entity.Author;

public class Main {
    public static void main(String[] args) {
        AuthorHelper authorHelper = new AuthorHelper();
        Author author = new Author();
        author.setName("Leo");
        author.setLastName("Leon");
        authorHelper.saveAuthor(author);
        Author author2 = new Author();
        author2.setName("John");
        author2.setLastName("Doe");
        authorHelper.saveAuthor(author2);
        authorHelper.getAuthorList().forEach(System.out::println);
        authorHelper.deleteCriteria();
        authorHelper.deleteCriteriaLogic();
        Author author3 = new Author();
        author3.setName("john");
        author3.setLastName("Travolta");
        authorHelper.saveAuthor(author3);
        System.out.println("Number of updated rows: " + authorHelper.updateName(author3));

    }
}
