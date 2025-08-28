package e4;

public final class h implements Comparable {
    public final int score;
    public final d style;

    public h(int v, d d0) {
        super();
        this.score = v;
        this.style = d0;
    }

    public int compareTo(h h0) {
        return this.score - h0.score;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((h)object0));
    }
}

