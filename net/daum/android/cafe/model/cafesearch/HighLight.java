package net.daum.android.cafe.model.cafesearch;

public class HighLight {
    private int end;
    private int start;

    public HighLight(int v, int v1) {
        super();
        this.start = v;
        this.end = v1;
    }

    public int getEnd() {
        return this.end;
    }

    public int getStart() {
        return this.start;
    }
}

