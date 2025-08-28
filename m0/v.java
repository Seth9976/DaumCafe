package m0;

public final class v {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public v() {
        super();
    }

    public int height() {
        return this.bottom - this.top;
    }

    public int width() {
        return this.right - this.left;
    }
}

