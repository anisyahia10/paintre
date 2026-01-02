package printer;
import java.util.List.*;
public class Main {
    public static void main(String[] args) {
        ItemList list = new ItemList();
        list.add("Maison");
        list.add("Immeuble");
        list.add("Hutte");

        list.print(new HTMLListFormat());
        System.out.println();
        list.print(new LaTeXListFormat());
    }
}