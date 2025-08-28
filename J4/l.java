package j4;

import D0.d;
import java.util.ArrayList;
import java.util.Collections;

public final class L {
    public final int a;
    public final ArrayList b;
    public final K[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public static final d h;
    public static final d i;

    static {
        L.h = new d(10);
        L.i = new d(11);
    }

    public L(int v) {
        super();
        this.a = v;
        this.c = new K[5];
        this.b = new ArrayList();
        this.d = -1;
    }

    public void addSample(int v, float f) {
        K k0;
        ArrayList arrayList0 = this.b;
        if(this.d != 1) {
            Collections.sort(arrayList0, L.h);
            this.d = 1;
        }
        int v1 = this.g;
        K[] arr_k = this.c;
        if(v1 > 0) {
            this.g = v1 - 1;
            k0 = arr_k[v1 - 1];
        }
        else {
            k0 = new K();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        int v2 = this.e;
        this.e = v2 + 1;
        k0.index = v2;
        k0.weight = v;
        k0.value = f;
        arrayList0.add(k0);
        this.f += v;
        while(true) {
            int v3 = this.f;
            int v4 = this.a;
            if(v3 <= v4) {
                break;
            }
            int v5 = v3 - v4;
            K k1 = (K)arrayList0.get(0);
            int v6 = k1.weight;
            if(v6 <= v5) {
                this.f -= v6;
                arrayList0.remove(0);
                int v7 = this.g;
                if(v7 >= 5) {
                    continue;
                }
                this.g = v7 + 1;
                arr_k[v7] = k1;
            }
            else {
                k1.weight = v6 - v5;
                this.f -= v5;
            }
        }
    }

    public float getPercentile(float f) {
        ArrayList arrayList0 = this.b;
        if(this.d != 0) {
            Collections.sort(arrayList0, L.i);
            this.d = 0;
        }
        float f1 = f * ((float)this.f);
        int v1 = 0;
        for(int v = 0; v < arrayList0.size(); ++v) {
            K k0 = (K)arrayList0.get(v);
            v1 += k0.weight;
            if(((float)v1) >= f1) {
                return k0.value;
            }
        }
        return arrayList0.isEmpty() ? NaNf : ((K)net.daum.android.cafe.widget.errorlayout.d.b(arrayList0, 1)).value;
    }

    public void reset() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}

