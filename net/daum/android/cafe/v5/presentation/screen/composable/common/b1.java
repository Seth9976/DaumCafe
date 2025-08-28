package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.t;
import g0.e;
import g0.m;
import g0.v;
import g0.x;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.SequencesKt__SequencesKt;
import net.daum.android.cafe.appwidget.popular.a;

public final class b1 implements t {
    public final long a;
    public final e b;
    public final p c;

    public b1(long v, e e0, p p0, int v1, s s0) {
        if((v1 & 4) != 0) {
            p0 = new a(17);
        }
        this(v, e0, p0, null);
    }

    public b1(long v, e e0, p p0, s s0) {
        A.checkNotNullParameter(e0, "density");
        A.checkNotNullParameter(p0, "onPositionCalculated");
        super();
        this.a = v;
        this.b = e0;
        this.c = p0;
    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        Object object1;
        Object object0;
        kotlin.sequences.t t0;
        A.checkNotNullParameter(x0, "anchorBounds");
        A.checkNotNullParameter(layoutDirection0, "layoutDirection");
        int v2 = this.b.roundToPx-0680j_4(O.a);
        int v3 = this.b.roundToPx-0680j_4(m.getX-D9Ej5fM(this.a));
        int v4 = this.b.roundToPx-0680j_4(m.getY-D9Ej5fM(this.a));
        int v5 = x0.getLeft() + v3;
        int v6 = x0.getRight() - v3 - g0.A.getWidth-impl(v1);
        int v7 = g0.A.getWidth-impl(v) - g0.A.getWidth-impl(v1);
        if(layoutDirection0 == LayoutDirection.Ltr) {
            Integer integer0 = v5;
            Integer integer1 = v6;
            if(x0.getLeft() < 0) {
                v7 = 0;
            }
            t0 = SequencesKt__SequencesKt.sequenceOf(new Integer[]{integer0, integer1, v7});
        }
        else {
            Integer integer2 = v6;
            Integer integer3 = v5;
            if(x0.getRight() <= g0.A.getWidth-impl(v)) {
                v7 = 0;
            }
            t0 = SequencesKt__SequencesKt.sequenceOf(new Integer[]{integer2, integer3, v7});
        }
        Iterator iterator0 = t0.iterator();
        do {
            object0 = null;
            if(!iterator0.hasNext()) {
                goto label_27;
            }
            object1 = iterator0.next();
            int v8 = ((Number)object1).intValue();
        }
        while(v8 < 0 || g0.A.getWidth-impl(v1) + v8 > g0.A.getWidth-impl(v));
        goto label_28;
    label_27:
        object1 = null;
    label_28:
        if(((Integer)object1) != null) {
            v6 = (int)(((Integer)object1));
        }
        int v9 = x0.getTop() - v4 - g0.A.getHeight-impl(v1);
        for(Object object2: SequencesKt__SequencesKt.sequenceOf(new Integer[]{Math.max(x0.getBottom() + v4, v2), v9, ((int)(x0.getTop() - g0.A.getHeight-impl(v1) / 2)), ((int)(g0.A.getHeight-impl(v) - g0.A.getHeight-impl(v1) - v2))})) {
            int v10 = ((Number)object2).intValue();
            if(v10 >= v2 && g0.A.getHeight-impl(v1) + v10 <= g0.A.getHeight-impl(v) - v2) {
                object0 = object2;
                break;
            }
            if(false) {
                break;
            }
        }
        if(((Integer)object0) != null) {
            v9 = (int)(((Integer)object0));
        }
        x x1 = new x(v6, v9, g0.A.getWidth-impl(v1) + v6, g0.A.getHeight-impl(v1) + v9);
        this.c.invoke(x0, x1);
        return v.IntOffset(v6, v9);
    }

    public final long component1-RKDOV3M() {
        return this.a;
    }

    public final e component2() {
        return this.b;
    }

    public final p component3() {
        return this.c;
    }

    public final b1 copy-rOJDEFc(long v, e e0, p p0) {
        A.checkNotNullParameter(e0, "density");
        A.checkNotNullParameter(p0, "onPositionCalculated");
        return new b1(v, e0, p0, null);
    }

    public static b1 copy-rOJDEFc$default(b1 b10, long v, e e0, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = b10.a;
        }
        if((v1 & 2) != 0) {
            e0 = b10.b;
        }
        if((v1 & 4) != 0) {
            p0 = b10.c;
        }
        return b10.copy-rOJDEFc(v, e0, p0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b1)) {
            return false;
        }
        if(!m.equals-impl0(this.a, ((b1)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((b1)object0).b) ? A.areEqual(this.c, ((b1)object0).c) : false;
    }

    public final long getContentOffset-RKDOV3M() {
        return this.a;
    }

    public final e getDensity() {
        return this.b;
    }

    public final p getOnPositionCalculated() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + m.hashCode-impl(this.a) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + m.toString-impl(this.a) + ", density=" + this.b + ", onPositionCalculated=" + this.c + ")";
    }
}

