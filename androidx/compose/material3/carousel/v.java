package androidx.compose.material3.carousel;

import Z7.B;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.A0;
import kotlin.collections.h0;

public final class v implements t {
    public int a;
    public float b;
    public int c;
    public final ArrayList d;

    public v() {
        super();
        this.a = -1;
        this.c = -1;
        this.d = new ArrayList();
    }

    public static ArrayList a(int v, float f, int v1, int v2, float f1, float f2, float f3, ArrayList arrayList0) {
        float f5;
        u u0 = (u)arrayList0.get(v);
        ArrayList arrayList1 = new ArrayList();
        float f4 = u0.getSize();
        if(Float.compare(f - f4 / 2.0f, 0.0f) >= 0 || f + f4 / 2.0f <= 0.0f) {
            float f6 = u0.getSize();
            f5 = f - f6 / 2.0f >= f2 || f + f6 / 2.0f <= f2 ? 0.0f : u0.getSize() / 2.0f + f - f2;
        }
        else {
            f5 = f - u0.getSize() / 2.0f;
        }
        arrayList1.add(new p(u0.getSize(), f, f, v1 <= v && v <= v2, u0.isAnchor(), true, f5));
        float f7 = f - f1 / 2.0f - f3;
        float f8 = f7;
        Iterator iterator0 = B.downTo(v - 1, 0).iterator();
        while(iterator0.hasNext()) {
            int v3 = ((A0)iterator0).nextInt();
            u u1 = (u)arrayList0.get(v3);
            float f9 = f7 - u1.getSize() / 2.0f;
            float f10 = u1.getSize() / 2.0f;
            arrayList1.add(0, new p(u1.getSize(), f9, f8 - f1 / 2.0f, v1 <= v3 && v3 <= v2, u1.isAnchor(), false, (f9 - f10 >= 0.0f || f9 + f10 <= 0.0f ? 0.0f : Math.abs(f9 - u1.getSize() / 2.0f))));
            f7 -= u1.getSize() + f3;
            f8 -= f1 + f3;
        }
        float f11 = f + f1 / 2.0f + f3;
        float f12 = f11;
        Iterator iterator1 = B.until(v + 1, arrayList0.size()).iterator();
        while(iterator1.hasNext()) {
            int v4 = ((A0)iterator1).nextInt();
            u u2 = (u)arrayList0.get(v4);
            float f13 = u2.getSize() / 2.0f + f11;
            float f14 = u2.getSize() / 2.0f;
            arrayList1.add(new p(u2.getSize(), f13, f12 + f1 / 2.0f, v1 <= v4 && v4 <= v2, u2.isAnchor(), false, (f13 - f14 >= f2 || f13 + f14 <= f2 ? 0.0f : u2.getSize() / 2.0f + f13 - f2)));
            f11 += u2.getSize() + f3;
            f12 += f1 + f3;
        }
        return arrayList1;
    }

    @Override  // androidx.compose.material3.carousel.t
    public void add(float f, boolean z) {
        ArrayList arrayList0 = this.d;
        arrayList0.add(new u(f, z));
        if(f > this.b) {
            this.a = h0.getLastIndex(arrayList0);
            this.b = f;
        }
    }

    public final int b() {
        int v;
        for(v = this.a; v < h0.getLastIndex(this.d) && ((u)this.d.get(v + 1)).getSize() == this.b; ++v) {
        }
        return v;
    }

    public final r createWithAlignment-waks0t8(float f, float f1, int v) {
        float f2 = 0.0f;
        int v1 = this.b();
        int v2 = v1 - this.a;
        this.c = this.a;
        c c0 = d.Companion;
        if(d.equals-impl0(v, c0.getCenter-NUL3oTo())) {
            if(f1 != 0.0f && v2 % 2 + (((v2 % 2 ^ 2) & (-(v2 % 2) | v2 % 2)) >> 0x1F & 2) != 0) {
                f2 = f1 / 2.0f;
            }
            return new r(v.a(this.c, f / 2.0f - this.b / 2.0f * ((float)v2) - f2, this.a, v1, this.b, f, f1, this.d));
        }
        return d.equals-impl0(v, c0.getEnd-NUL3oTo()) ? new r(v.a(this.c, f - this.b / 2.0f, this.a, v1, this.b, f, f1, this.d)) : new r(v.a(this.c, this.b / 2.0f, this.a, v1, this.b, f, f1, this.d));
    }

    public final r createWithPivot(float f, float f1, int v, float f2) {
        return new r(v.a(v, f2, this.a, this.b(), this.b, f, f1, this.d));
    }
}

