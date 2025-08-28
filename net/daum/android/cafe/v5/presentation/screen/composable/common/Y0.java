package net.daum.android.cafe.v5.presentation.screen.composable.common;

import O.j;
import U7.l;
import U7.q;
import Vc.m0;
import Z.k;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.text.w;
import g0.e;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class y0 implements q {
    public final k0 b;
    public final long c;
    public final long d;
    public final T e;
    public final long f;
    public final t g;
    public final z h;
    public final H i;
    public final long j;
    public final i k;
    public final int l;
    public final boolean m;
    public final l n;
    public final boolean o;

    public y0(k0 k00, long v, long v1, T t0, long v2, t t1, z z0, H h0, long v3, i i0, int v4, boolean z1, l l0, boolean z2) {
        super();
        this.b = k00;
        this.c = v;
        this.d = v1;
        this.e = t0;
        this.f = v2;
        this.g = t1;
        this.h = z0;
        this.i = h0;
        this.j = v3;
        this.k = i0;
        this.l = v4;
        this.m = z1;
        this.n = l0;
        this.o = z2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        Object object5;
        Object object4;
        O.l l0;
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((D)object0), "$this$BoxWithConstraints");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((D)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        String s = k.stringResource(Z0.read_more, ((o)object1), 0);
        float f = ((e)((s)(((o)object1))).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(((E)(((D)object0))).getMaxWidth-D9Ej5fM());
        k0 k00 = A0.b(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ((s)(((o)object1))), 0);
        i i0 = this.k;
        int v1 = this.l;
        Pair pair0 = kotlin.t.to(A0.a(i0, v1, k00, f, true, ((s)(((o)object1))), 0x6000), A0.a(new i(s, null, null, 6, null), 1, k00, f, false, ((s)(((o)object1))), 0x6030));
        w w0 = (w)pair0.component1();
        w w1 = (w)pair0.component2();
        boolean z = ((s)(((o)object1))).changed(i0);
        boolean z1 = ((s)(((o)object1))).changed(f);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z1 | z) != 0 || object3 == o.Companion.getEmpty()) {
            if(((AndroidParagraph)w0).getDidExceedMaxLines() || this.o) {
                float f1 = ((AndroidParagraph)w1).getLineWidth(0);
                float f2 = ((AndroidParagraph)w1).getHeight();
                int v2 = ((AndroidParagraph)w0).getLineEnd(((AndroidParagraph)w0).getLineCount() - 1, true) + 1;
                do {
                    --v2;
                    l0 = ((AndroidParagraph)w0).getCursorRect(v2);
                }
                while(l0.getLeft() > ((AndroidParagraph)w0).getWidth() - f1);
                object4 = O.i.box-impl(j.Offset(l0.getLeft(), l0.getBottom() - f2));
                String s1 = i0.subSequence(0, v2).toString();
                List list0 = i0.getSpanStyles();
                if(!list0.isEmpty()) {
                    int v3 = 0;
                    Iterator iterator0 = list0.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            v3 = -1;
                            break;
                        }
                        Object object6 = iterator0.next();
                        if(v2 < ((g)object6).getStart()) {
                            break;
                        }
                        ++v3;
                    }
                    if(v3 != -1) {
                        list0 = list0.subList(0, v3);
                    }
                    int v4 = 0;
                    Iterator iterator1 = list0.iterator();
                    while(true) {
                        if(!iterator1.hasNext()) {
                            v4 = -1;
                            break;
                        }
                        Object object7 = iterator1.next();
                        if(v2 < ((g)object7).getEnd() && ((g)object7).getStart() <= v2) {
                            break;
                        }
                        ++v4;
                    }
                    if(v4 != -1) {
                        g g0 = (g)list0.get(v4);
                        list0 = s0.toMutableList(list0);
                        list0.set(v4, new g(g0.getItem(), g0.getStart(), v2));
                    }
                }
                object5 = new i(s1, list0, null, 4, null);
            }
            else {
                object4 = null;
                object5 = null;
            }
            object3 = kotlin.t.to(object5, object4);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        i i1 = (i)((Pair)object3).component1();
        O.i i2 = (O.i)((Pair)object3).component2();
        int v5 = Q.Companion.getEllipsis-gIe3tQ8();
        l l1 = this.n;
        boolean z2 = ((s)(((o)object1))).changed(l1);
        Object object8 = ((s)(((o)object1))).rememberedValue();
        if(z2 || object8 == o.Companion.getEmpty()) {
            object8 = new m0(l1, 9);
            ((s)(((o)object1))).updateRememberedValue(object8);
        }
        boolean z3 = this.m;
        TextKt.Text-IbK3jfQ((i1 == null ? i0 : i1), null, 0L, 0L, null, null, null, 0L, null, null, 0L, v5, z3, v1, 0, null, ((l)object8), k00, ((s)(((o)object1))), 0, 0x30, 0xC7FE);
        if(i2 == null) {
            ((s)(((o)object1))).startReplaceGroup(1024955804);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(0xE934E042);
            TextKt.Text--4IGK_g(s, OffsetKt.offset-VpY3zN4(SizeKt.wrapContentSize$default(androidx.compose.ui.w.Companion, androidx.compose.ui.g.Companion.getTopStart(), false, 2, null), ((e)((s)(((o)object1))).consume(CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(O.i.getX-impl(i2.unbox-impl())), ((e)((s)(((o)object1))).consume(CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(O.i.getY-impl(i2.unbox-impl()))), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, z3, 1, 0, null, k00, ((s)(((o)object1))), 0, 0xC00, 0xCFFC);
        }
        ((s)(((o)object1))).endReplaceGroup();
        return L.INSTANCE;
    }
}

