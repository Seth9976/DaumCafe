package net.daum.android.cafe.model.cafesearch;

public class SearchOption {
    private String name;
    private String optionKey;

    public SearchOption(String s, String s1) {
        super();
        this.name = s;
        this.optionKey = s1;
    }

    public String getName() {
        return this.name;
    }

    public String getOptionKey() {
        return this.optionKey;
    }
}

