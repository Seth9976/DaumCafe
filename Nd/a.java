package nd;

import kotlin.L;

public final class a implements U7.a {
    public final int b;
    public final c c;

    public a(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                c c1 = this.c;
                U7.a a1 = c1.c;
                if(a1 != null) {
                    a1.invoke();
                }
                c1.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
            case 1: {
                c c2 = this.c;
                U7.a a2 = c2.d;
                if(a2 != null) {
                    a2.invoke();
                }
                c2.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
            default: {
                c c0 = this.c;
                U7.a a0 = c0.e;
                if(a0 != null) {
                    a0.invoke();
                }
                c0.dismissAllowingStateLoss();
                return L.INSTANCE;
            }
        }
    }
}

