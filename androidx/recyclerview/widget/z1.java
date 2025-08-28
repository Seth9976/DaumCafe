package androidx.recyclerview.widget;

import androidx.collection.G;
import androidx.collection.z0;

public final class Z1 {
    public final z0 a;
    public final G b;

    public Z1() {
        super();
        this.a = new z0();
        this.b = new G();
    }

    public final void a(z1 z10, X0 x00) {
        z0 z00 = this.a;
        X1 x10 = (X1)z00.get(z10);
        if(x10 == null) {
            x10 = X1.a();
            z00.put(z10, x10);
        }
        x10.c = x00;
        x10.a |= 8;
    }

    public final X0 b(z1 z10, int v) {
        X0 x00;
        z0 z00 = this.a;
        int v1 = z00.indexOfKey(z10);
        if(v1 < 0) {
            return null;
        }
        X1 x10 = (X1)z00.valueAt(v1);
        if(x10 != null) {
            int v2 = x10.a;
            if((v2 & v) != 0) {
                int v3 = v2 & ~v;
                x10.a = v3;
                if(v == 4) {
                    x00 = x10.b;
                }
                else if(v == 8) {
                    x00 = x10.c;
                }
                else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if((v3 & 12) == 0) {
                    z00.removeAt(v1);
                    x10.a = 0;
                    x10.b = null;
                    x10.c = null;
                    X1.d.release(x10);
                }
                return x00;
            }
        }
        return null;
    }

    public final void c(z1 z10) {
        X1 x10 = (X1)this.a.get(z10);
        if(x10 == null) {
            return;
        }
        x10.a &= -2;
    }

    public final void d(z1 z10) {
        G g0 = this.b;
        for(int v = g0.size() - 1; v >= 0; --v) {
            if(z10 == g0.valueAt(v)) {
                g0.removeAt(v);
                break;
            }
        }
        X1 x10 = (X1)this.a.remove(z10);
        if(x10 != null) {
            x10.a = 0;
            x10.b = null;
            x10.c = null;
            X1.d.release(x10);
        }
    }

    public void onViewDetached(z1 z10) {
        this.c(z10);
    }
}

