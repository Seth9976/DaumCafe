package androidx.fragment.app;

import java.util.ArrayList;

public final class w0 implements v0 {
    public final String a;
    public final int b;
    public final int c;
    public final A0 d;

    public w0(A0 a00, String s, int v, int v1) {
        super();
        this.d = a00;
        this.a = s;
        this.b = v;
        this.c = v1;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        J j0 = this.d.A;
        return j0 == null || this.b >= 0 || this.a != null || !j0.getChildFragmentManager().popBackStackImmediate() ? this.d.O(arrayList0, arrayList1, this.a, this.b, this.c) : false;
    }
}

