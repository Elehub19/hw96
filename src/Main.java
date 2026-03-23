public static void main(String[] args) {
    String firstName1 = "Александр";
    String lastName1 = "Пушкин";
    String firstName2 = "Константин";
    String lastName2 = "Паустовский";

    String title1 = "Сказка о рыбаке и рыбке";
    String title2 = "Золотая роза";

    int publicationYear1 = 1833;
    int publicationYear2 = 1955;

    String[] firstNames = {"Александр", "Константин"};
    String[] lastNames = {"Пушкин", "Паустовский"};
    String[] titles = {"Сказка о рыбаке и рыбке", "Золотая роза"};
    int[] publicatons = {1833, 1955};

    for (int i = 0; i < firstNames.length; i++) {
        System.out.println("Автор - " + firstNames[i] + " " + lastNames[i] +
                ". Название - " + titles[i] + ". Год издания - " + publicatons[i]);
    }
    Book author2 = new Book("Константин Паустовский", "Золотая роза", 1955);
    System.out.println("author2.title = " + author2.getTitle());
    author2.setPublicationYear(1956);
    System.out.println("author2.getPublication = " + author2.getPublicationYear());

}

}