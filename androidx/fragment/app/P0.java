package androidx.fragment.app;

import java.util.ArrayList;

public final class p0 implements v0 {
    public final String a;
    public final A0 b;

    public p0(A0 a00, String s) {
        super();
        this.b = a00;
        this.a = s;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        return this.b.R(this.a, arrayList0, arrayList1) ? this.b.O(arrayList0, arrayList1, this.a, -1, 1) : false;
    }
}

