package androidx.compose.material3;

public final class b implements R1 {
    public final int a;
    public final U2 b;

    public b(U2 u20, int v) {
        this.a = v;
        this.b = u20;
        super();
    }

    @Override  // androidx.compose.material3.R1
    public final float offset() {
        return this.a == 0 ? AppBarKt.SingleRowTopAppBar.3.invoke$lambda$1$lambda$0(this.b) : AppBarKt.TwoRowsTopAppBar.6.invoke$lambda$3$lambda$2$lambda$1(this.b);
    }
}

