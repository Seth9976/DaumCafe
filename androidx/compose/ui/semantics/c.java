package androidx.compose.ui.semantics;

public final class c {
    public static final int $stable;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public c(int v, int v1, int v2, int v3) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
    }

    public final int getColumnIndex() {
        return this.c;
    }

    public final int getColumnSpan() {
        return this.d;
    }

    public final int getRowIndex() {
        return this.a;
    }

    public final int getRowSpan() {
        return this.b;
    }
}

