package androidx.recyclerview.widget;

public final class a0 extends c0 {
    public a0() {
        super();
    }

    @Override  // androidx.recyclerview.widget.c0
    public int getSpanIndex(int v, int v1) {
        return v % v1;
    }

    @Override  // androidx.recyclerview.widget.c0
    public int getSpanSize(int v) {
        return 1;
    }
}

