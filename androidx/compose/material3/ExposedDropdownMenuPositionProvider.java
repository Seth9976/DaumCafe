package androidx.compose.material3;

import U7.p;
import androidx.compose.material3.internal.H;
import androidx.compose.material3.internal.I;
import androidx.compose.material3.internal.J;
import androidx.compose.runtime.a2;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.t;
import g0.A;
import g0.B;
import g0.e;
import g0.u;
import g0.v;
import g0.x;
import g0.y;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class ExposedDropdownMenuPositionProvider implements t {
    public static final int $stable;
    public final e a;
    public final int b;
    public final a2 c;
    public final int d;
    public final p e;
    public final H f;
    public final H g;
    public final H h;
    public final H i;
    public final I j;
    public final I k;
    public final I l;
    public final I m;

    public ExposedDropdownMenuPositionProvider(e e0, int v, a2 a20, int v1, p p0) {
        super();
        this.a = e0;
        this.b = v;
        this.c = a20;
        this.d = v1;
        this.e = p0;
        this.f = J.startToAnchorStart$default(J.INSTANCE, 0, 1, null);
        this.g = J.endToAnchorEnd$default(J.INSTANCE, 0, 1, null);
        this.h = J.leftToWindowLeft$default(J.INSTANCE, 0, 1, null);
        this.i = J.rightToWindowRight$default(J.INSTANCE, 0, 1, null);
        this.j = J.topToAnchorBottom$default(J.INSTANCE, 0, 1, null);
        this.k = J.bottomToAnchorTop$default(J.INSTANCE, 0, 1, null);
        this.l = J.INSTANCE.topToWindowTop(v1);
        this.m = J.INSTANCE.bottomToWindowBottom(v1);
    }

    public ExposedDropdownMenuPositionProvider(e e0, int v, a2 a20, int v1, p p0, int v2, s s0) {
        if((v2 & 4) != 0) {
            a20 = null;
        }
        if((v2 & 8) != 0) {
            v1 = e0.roundToPx-0680j_4(MenuKt.getMenuVerticalMargin());
        }
        if((v2 & 16) != 0) {
            p0 = androidx.compose.material3.ExposedDropdownMenuPositionProvider.2.INSTANCE;
        }
        this(e0, v, a20, v1, p0);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg0/x;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Lg0/x;Lg0/x;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ExposedDropdownMenuPositionProvider.2 extends Lambda implements p {
            public static final androidx.compose.material3.ExposedDropdownMenuPositionProvider.2 INSTANCE;

            static {
                androidx.compose.material3.ExposedDropdownMenuPositionProvider.2.INSTANCE = new androidx.compose.material3.ExposedDropdownMenuPositionProvider.2();
            }

            public androidx.compose.material3.ExposedDropdownMenuPositionProvider.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((x)object0), ((x)object1));
                return L.INSTANCE;
            }

            public final void invoke(x x0, x x1) {
            }
        }

    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        int v5;
        a2 a20 = this.c;
        if(a20 != null) {
            a20.getValue();
        }
        long v2 = B.IntSize(A.getWidth-impl(v), A.getHeight-impl(v) + this.b);
        H h0 = u.getX-impl(x0.getCenter-nOcc-ac()) >= A.getWidth-impl(v2) / 2 ? this.i : this.h;
        List list0 = h0.listOf(new H[]{this.f, this.g, h0});
        int v3 = list0.size();
        for(int v4 = 0; true; ++v4) {
            v5 = 0;
            if(v4 >= v3) {
                break;
            }
            int v6 = ((H)list0.get(v4)).position-95KtPRI(x0, v2, A.getWidth-impl(v1), layoutDirection0);
            if(v4 == h0.getLastIndex(list0) || v6 >= 0 && A.getWidth-impl(v1) + v6 <= A.getWidth-impl(v2)) {
                v5 = v6;
                break;
            }
        }
        int v7 = 0;
        I i0 = u.getY-impl(x0.getCenter-nOcc-ac()) >= A.getHeight-impl(v2) / 2 ? this.m : this.l;
        List list1 = h0.listOf(new I[]{this.j, this.k, i0});
        int v8 = list1.size();
        for(int v9 = 0; v9 < v8; ++v9) {
            int v10 = ((I)list1.get(v9)).position-JVtK1S4(x0, v2, A.getHeight-impl(v1));
            if(v9 == h0.getLastIndex(list1) || v10 >= 0 && A.getHeight-impl(v1) + v10 <= A.getHeight-impl(v2)) {
                v7 = v10;
                break;
            }
        }
        long v11 = v.IntOffset(v5, v7);
        x x1 = y.IntRect-VbeCjmY(v11, v1);
        this.e.invoke(x0, x1);
        return v11;
    }

    public final e getDensity() {
        return this.a;
    }

    public final a2 getKeyboardSignalState() {
        return this.c;
    }

    public final p getOnPositionCalculated() {
        return this.e;
    }

    public final int getTopWindowInsets() {
        return this.b;
    }

    public final int getVerticalMargin() {
        return this.d;
    }
}

