package androidx.fragment.app;

import java.util.ArrayList;

public final class y0 implements v0 {
    public final String a;
    public final A0 b;

    public y0(A0 a00, String s) {
        super();
        this.b = a00;
        this.a = s;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        return this.b.R(this.a, arrayList0, arrayList1);
    }
}

