package androidx.compose.ui.text.font;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h0 implements q {
    public static final int $stable;
    public final int a;
    public final T b;
    public final int c;
    public final P d;
    public final int e;

    public h0(int v, T t0, int v1, P p0, int v2, int v3, s s0) {
        if((v3 & 2) != 0) {
            t0 = T.Companion.getNormal();
        }
        if((v3 & 4) != 0) {
            v1 = H.Companion.getNormal-_-LCdwA();
        }
        if((v3 & 8) != 0) {
            p0 = Q.INSTANCE.Settings-6EWAqTQ(t0, v1, new L[0]);
        }
        if((v3 & 16) != 0) {
            v2 = E.Companion.getAsync-PKNRLFQ();
        }
        this(v, t0, v1, p0, v2, null);
    }

    public h0(int v, T t0, int v1, P p0, int v2, s s0) {
        super();
        this.a = v;
        this.b = t0;
        this.c = v1;
        this.d = p0;
        this.e = v2;
    }

    public final h0 copy-F3nL8kk(int v, T t0, int v1, int v2, P p0) {
        return new h0(v, t0, v1, p0, v2, null);
    }

    public static h0 copy-F3nL8kk$default(h0 h00, int v, T t0, int v1, int v2, P p0, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = h00.a;
        }
        if((v3 & 2) != 0) {
            t0 = h00.getWeight();
        }
        if((v3 & 4) != 0) {
            v1 = h00.getStyle-_-LCdwA();
        }
        if((v3 & 8) != 0) {
            v2 = h00.getLoadingStrategy-PKNRLFQ();
        }
        if((v3 & 16) != 0) {
            p0 = h00.d;
        }
        return h00.copy-F3nL8kk(v, t0, v1, v2, p0);
    }

    public final h0 copy-RetOiIg(int v, T t0, int v1) {
        return h0.copy-F3nL8kk$default(this, v, t0, v1, this.getLoadingStrategy-PKNRLFQ(), null, 16, null);
    }

    public static h0 copy-RetOiIg$default(h0 h00, int v, T t0, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = h00.a;
        }
        if((v2 & 2) != 0) {
            t0 = h00.getWeight();
        }
        if((v2 & 4) != 0) {
            v1 = h00.getStyle-_-LCdwA();
        }
        return h00.copy-RetOiIg(v, t0, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h0)) {
            return false;
        }
        if(this.a != ((h0)object0).a) {
            return false;
        }
        if(!A.areEqual(this.getWeight(), ((h0)object0).getWeight())) {
            return false;
        }
        if(!H.equals-impl0(this.getStyle-_-LCdwA(), ((h0)object0).getStyle-_-LCdwA())) {
            return false;
        }
        return A.areEqual(this.d, ((h0)object0).d) ? E.equals-impl0(this.getLoadingStrategy-PKNRLFQ(), ((h0)object0).getLoadingStrategy-PKNRLFQ()) : false;
    }

    @Override  // androidx.compose.ui.text.font.q
    public int getLoadingStrategy-PKNRLFQ() {
        return this.e;
    }

    public static void getLoadingStrategy-PKNRLFQ$annotations() {
    }

    public final int getResId() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.q
    public int getStyle-_-LCdwA() {
        return this.c;
    }

    public final P getVariationSettings() {
        return this.d;
    }

    @Override  // androidx.compose.ui.text.font.q
    public T getWeight() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + (E.hashCode-impl(this.getLoadingStrategy-PKNRLFQ()) + (H.hashCode-impl(this.getStyle-_-LCdwA()) + (this.getWeight().hashCode() + this.a * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.getWeight() + ", style=" + H.toString-impl(this.getStyle-_-LCdwA()) + ", loadingStrategy=" + E.toString-impl(this.getLoadingStrategy-PKNRLFQ()) + ')';
    }
}

