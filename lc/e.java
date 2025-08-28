package lc;

public final class e implements Runnable {
    public final l b;
    public final int c;
    public final int d;
    public final boolean e;

    public e(l l0, int v, int v1, boolean z) {
        super();
        this.b = l0;
        this.c = v;
        this.d = v1;
        this.e = z;
    }

    @Override
    public final void run() {
        l l0 = this.b;
        n n0 = l0.t.getScheduleListView(this.c);
        if(n0 != null) {
            int v = l0.c.getTotalScrollRange();
            n0.showEmptyLayout(this.d, this.e, v);
        }
    }
}

