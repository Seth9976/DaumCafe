package b1;

import androidx.glance.appwidget.protobuf.S0;

public final class k extends S0 implements m {
    public k clearLayout() {
        this.c();
        l.x(((l)this.c));
        return this;
    }

    public k clearLayoutIndex() {
        this.c();
        l.z(((l)this.c));
        return this;
    }

    @Override  // b1.m
    public o getLayout() {
        return ((l)this.c).getLayout();
    }

    @Override  // b1.m
    public int getLayoutIndex() {
        return ((l)this.c).getLayoutIndex();
    }

    @Override  // b1.m
    public boolean hasLayout() {
        return ((l)this.c).hasLayout();
    }

    public k mergeLayout(o o0) {
        this.c();
        l.w(((l)this.c), o0);
        return this;
    }

    public k setLayout(n n0) {
        this.c();
        l.v(((l)this.c), ((o)n0.build()));
        return this;
    }

    public k setLayout(o o0) {
        this.c();
        l.v(((l)this.c), o0);
        return this;
    }

    public k setLayoutIndex(int v) {
        this.c();
        l.y(v, ((l)this.c));
        return this;
    }
}

