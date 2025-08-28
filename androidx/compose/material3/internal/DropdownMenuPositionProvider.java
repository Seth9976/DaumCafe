package androidx.compose.material3.internal;

import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.material3.MenuKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.t;
import g0.A;
import g0.e;
import g0.m;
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

public final class DropdownMenuPositionProvider implements t {
    public static final int $stable;
    public final long a;
    public final e b;
    public final int c;
    public final p d;
    public final H e;
    public final H f;
    public final H g;
    public final H h;
    public final I i;
    public final I j;
    public final I k;
    public final I l;
    public final I m;

    public DropdownMenuPositionProvider(long v, e e0, int v1, p p0, int v2, s s0) {
        if((v2 & 4) != 0) {
            v1 = e0.roundToPx-0680j_4(MenuKt.getMenuVerticalMargin());
        }
        if((v2 & 8) != 0) {
            p0 = androidx.compose.material3.internal.DropdownMenuPositionProvider.2.INSTANCE;
        }
        this(v, e0, v1, p0, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg0/x;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Lg0/x;Lg0/x;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.internal.DropdownMenuPositionProvider.2 extends Lambda implements p {
            public static final androidx.compose.material3.internal.DropdownMenuPositionProvider.2 INSTANCE;

            static {
                androidx.compose.material3.internal.DropdownMenuPositionProvider.2.INSTANCE = new androidx.compose.material3.internal.DropdownMenuPositionProvider.2();
            }

            public androidx.compose.material3.internal.DropdownMenuPositionProvider.2() {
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

    public DropdownMenuPositionProvider(long v, e e0, int v1, p p0, s s0) {
        super();
        this.a = v;
        this.b = e0;
        this.c = v1;
        this.d = p0;
        int v2 = e0.roundToPx-0680j_4(m.getX-D9Ej5fM(v));
        this.e = J.INSTANCE.startToAnchorStart(v2);
        this.f = J.INSTANCE.endToAnchorEnd(v2);
        this.g = J.INSTANCE.leftToWindowLeft(0);
        this.h = J.INSTANCE.rightToWindowRight(0);
        int v3 = e0.roundToPx-0680j_4(m.getY-D9Ej5fM(v));
        this.i = J.INSTANCE.topToAnchorBottom(v3);
        this.j = J.INSTANCE.bottomToAnchorTop(v3);
        this.k = J.INSTANCE.centerToAnchorTop(v3);
        this.l = J.INSTANCE.topToWindowTop(v1);
        this.m = J.INSTANCE.bottomToWindowBottom(v1);
    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        int v5;
        int v2 = 0;
        H h0 = u.getX-impl(x0.getCenter-nOcc-ac()) >= A.getWidth-impl(v) / 2 ? this.h : this.g;
        List list0 = h0.listOf(new H[]{this.e, this.f, h0});
        int v3 = list0.size();
        for(int v4 = 0; true; ++v4) {
            v5 = 0;
            if(v4 >= v3) {
                break;
            }
            int v6 = ((H)list0.get(v4)).position-95KtPRI(x0, v, A.getWidth-impl(v1), layoutDirection0);
            if(v4 == h0.getLastIndex(list0) || v6 >= 0 && A.getWidth-impl(v1) + v6 <= A.getWidth-impl(v)) {
                v5 = v6;
                break;
            }
        }
        I i0 = u.getY-impl(x0.getCenter-nOcc-ac()) >= A.getHeight-impl(v) / 2 ? this.m : this.l;
        List list1 = h0.listOf(new I[]{this.i, this.j, this.k, i0});
        int v7 = list1.size();
        int v8 = 0;
        while(v8 < v7) {
            int v9 = ((I)list1.get(v8)).position-JVtK1S4(x0, v, A.getHeight-impl(v1));
            if(v8 != h0.getLastIndex(list1) && (v9 < this.c || A.getHeight-impl(v1) + v9 > A.getHeight-impl(v) - this.c)) {
                ++v8;
            }
            else {
                v2 = v9;
                if(true) {
                    break;
                }
            }
        }
        long v10 = v.IntOffset(v5, v2);
        x x1 = y.IntRect-VbeCjmY(v10, v1);
        this.d.invoke(x0, x1);
        return v10;
    }

    public final long component1-RKDOV3M() {
        return this.a;
    }

    public final e component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final p component4() {
        return this.d;
    }

    public final DropdownMenuPositionProvider copy-uVxBXkw(long v, e e0, int v1, p p0) {
        return new DropdownMenuPositionProvider(v, e0, v1, p0, null);
    }

    public static DropdownMenuPositionProvider copy-uVxBXkw$default(DropdownMenuPositionProvider dropdownMenuPositionProvider0, long v, e e0, int v1, p p0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = dropdownMenuPositionProvider0.a;
        }
        if((v2 & 2) != 0) {
            e0 = dropdownMenuPositionProvider0.b;
        }
        if((v2 & 4) != 0) {
            v1 = dropdownMenuPositionProvider0.c;
        }
        if((v2 & 8) != 0) {
            p0 = dropdownMenuPositionProvider0.d;
        }
        return dropdownMenuPositionProvider0.copy-uVxBXkw(v, e0, v1, p0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        if(!m.equals-impl0(this.a, ((DropdownMenuPositionProvider)object0).a)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.b, ((DropdownMenuPositionProvider)object0).b)) {
            return false;
        }
        return this.c == ((DropdownMenuPositionProvider)object0).c ? kotlin.jvm.internal.A.areEqual(this.d, ((DropdownMenuPositionProvider)object0).d) : false;
    }

    public final long getContentOffset-RKDOV3M() {
        return this.a;
    }

    public final e getDensity() {
        return this.b;
    }

    public final p getOnPositionCalculated() {
        return this.d;
    }

    public final int getVerticalMargin() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + j0.c(this.c, (this.b.hashCode() + m.hashCode-impl(this.a) * 0x1F) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + m.toString-impl(this.a) + ", density=" + this.b + ", verticalMargin=" + this.c + ", onPositionCalculated=" + this.d + ')';
    }
}

