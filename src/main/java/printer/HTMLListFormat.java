package printer;

public class HTMLListFormat implements ListFormat {
    @Override
    public String getBeginList() {
        return "<ul>";
    }

    @Override
    public String getEndList() {
        return "</ul>";
    }

    @Override
    public String getBeginItem() {
        return "<li>";
    }

    @Override
    public String getEndItem() {
        return "</li>";
    }
}

