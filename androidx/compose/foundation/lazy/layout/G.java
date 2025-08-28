package androidx.compose.foundation.lazy.layout;

public final class g {
    public static final int $stable;
    public final int a;
    public final int b;
    public final Object c;

    public g(int v, int v1, Object object0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = object0;
        if(v < 0) {
            throw new IllegalArgumentException(("startIndex should be >= 0, but was " + v).toString());
        }
        if(v1 <= 0) {
            throw new IllegalArgumentException(("size should be >0, but was " + v1).toString());
        }
    }

    public final int getSize() {
        return this.b;
    }

    public final int getStartIndex() {
        return this.a;
    }

    public final Object getValue() {
        return this.c;
    }
}

