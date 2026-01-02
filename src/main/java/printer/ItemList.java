package printer;

import java.util.ArrayList;
import java.util.List;

public class ItemList {
    private List<String> items;
    private ListFormat format;

    public ItemList() { items = new ArrayList<String>(); }

    public void add(String item) { items.add(item); }

    public void printHTML() {
        System.out.print("<ul>");
        for (String i : items) System.out.print("<li>"+i+"</li>");
        System.out.print("</ul>");
    }

    public void printLaTeX() {
        System.out.println("\\begin{itemize}");
        for (String i : items) System.out.println("\\item "+i);
        System.out.println("\\end{itemize}");
    }
    
    public void print(ListFormat format) {
        this.format = format;
        System.out.println(format.getBeginList());
        for (String item : items) {
            System.out.println(format.getBeginItem() + item + format.getEndItem());
        }
        System.out.println(format.getEndList());
    }
    
}

//public class ItemList {
//    private List<String> items;
//    private ListFormat format;
//
//    // ... (constructeur, méthodes add, etc.)
//

//}