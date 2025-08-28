package b1;

import androidx.glance.appwidget.protobuf.S0;
import java.util.Collections;
import java.util.List;

public final class h extends S0 implements j {
    public h addAllLayout(Iterable iterable0) {
        this.c();
        i.y(((i)this.c), iterable0);
        return this;
    }

    public h addLayout(int v, k k0) {
        this.c();
        i.x(((i)this.c), v, ((l)k0.build()));
        return this;
    }

    public h addLayout(int v, l l0) {
        this.c();
        i.x(((i)this.c), v, l0);
        return this;
    }

    public h addLayout(k k0) {
        this.c();
        i.w(((i)this.c), ((l)k0.build()));
        return this;
    }

    public h addLayout(l l0) {
        this.c();
        i.w(((i)this.c), l0);
        return this;
    }

    public h clearLayout() {
        this.c();
        i.z(((i)this.c));
        return this;
    }

    public h clearNextIndex() {
        this.c();
        i.C(((i)this.c));
        return this;
    }

    @Override  // b1.j
    public l getLayout(int v) {
        return ((i)this.c).getLayout(v);
    }

    @Override  // b1.j
    public int getLayoutCount() {
        return ((i)this.c).getLayoutCount();
    }

    @Override  // b1.j
    public List getLayoutList() {
        return Collections.unmodifiableList(((i)this.c).getLayoutList());
    }

    @Override  // b1.j
    public int getNextIndex() {
        return ((i)this.c).getNextIndex();
    }

    public h removeLayout(int v) {
        this.c();
        i.A(((i)this.c), v);
        return this;
    }

    public h setLayout(int v, k k0) {
        this.c();
        i.v(((i)this.c), v, ((l)k0.build()));
        return this;
    }

    public h setLayout(int v, l l0) {
        this.c();
        i.v(((i)this.c), v, l0);
        return this;
    }

    public h setNextIndex(int v) {
        this.c();
        i.B(((i)this.c), v);
        return this;
    }
}

