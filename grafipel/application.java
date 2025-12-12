package grafipel;

public class application {
    public static void main(String[] args) {
        person[]person = new person[2];
        book[]b = new book[3];

        person[0] = new person("Lais", "F", 17);
        person[1] = new person("Bruno", "F", 17);

        b[0] = new book("Verity", "Colleen Hoover", 320, person[0].getName());
        b[1] = new book("Diario de Anne Frank", "Anne Frank", 283, person[1].getName());
        b[2] = new book("Os Mistérios do Universo", "Ibere Thenorio", 224, person[0].getName());

        b[0].open();
        b[0].flip(96);
        b[0].nextPage(); //folhar para a próxima página
        System.out.println(b[0].details());
    }
}
