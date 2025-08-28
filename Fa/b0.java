package Fa;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.adapter.vh.PopularListIcon;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.popular.PopularContent;

public final class b0 implements q {
    public final O0 b;
    public final PopularContent c;
    public final PopularListIcon d;
    public final l e;
    public final int f;
    public final List g;
    public final l h;
    public final p i;
    public final n j;

    public b0(O0 o00, PopularContent popularContent0, PopularListIcon popularListIcon0, l l0, int v, List list0, l l1, p p0, n n0) {
        super();
        this.b = o00;
        this.c = popularContent0;
        this.d = popularListIcon0;
        this.e = l0;
        this.f = v;
        this.g = list0;
        this.h = l1;
        this.i = p0;
        this.j = n0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((G)object0), "$this$PopularCard");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object1), 0);
        int v = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w0 = androidx.compose.ui.n.materializeModifier(s0, w.Companion);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w0, f1.getSetModifier());
        String s1 = this.c.title;
        l l0 = this.e;
        boolean z = s0.changed(l0);
        int v1 = this.f;
        boolean z1 = s0.changed(v1);
        Object object3 = s0.rememberedValue();
        if((z | z1) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new K(v1, 3, l0);
            s0.updateRememberedValue(object3);
        }
        O0 o00 = this.b;
        PopularListIcon popularListIcon0 = this.d;
        c0.PopularViewTitleItem(o00, s1, popularListIcon0, ((a)object3), s0, 0);
        c0.a(o00, s0, 0);
        c0.b(s0, 0);
        s0.startReplaceGroup(-1900122944);
        List list0 = this.g;
        int v2 = 0;
        for(Object object4: list0) {
            if(v2 < 0) {
                h0.throwIndexOverflow();
            }
            String s2 = String.valueOf(v2 + 1);
            String s3 = ((PopularContent)object4).title;
            p p1 = this.i;
            boolean z2 = s0.changed(p1);
            boolean z3 = s0.changed(v1);
            boolean z4 = s0.changed(v2);
            n n0 = this.j;
            boolean z5 = s0.changed(n0);
            boolean z6 = s0.changed(popularListIcon0.ordinal());
            boolean z7 = s0.changedInstance(((PopularContent)object4));
            Object object5 = s0.rememberedValue();
            if((z2 | z3 | z4 | z5 | z6 | z7) != 0 || object5 == o.Companion.getEmpty()) {
                V v3 = new V(p1, v1, v2, n0, popularListIcon0, ((PopularContent)object4));
                s0.updateRememberedValue(v3);
                object5 = v3;
            }
            c0.PopularViewItem(o00, s2, popularListIcon0, s3, ((a)object5), s0, 0);
            if(v2 == list0.size() - 1) {
                s0.startReplaceGroup(0x9ED05B88);
                c0.b(s0, 0);
                c0.a(o00, s0, 0);
            }
            else {
                s0.startReplaceGroup(0x9E99D10F);
            }
            s0.endReplaceGroup();
            ++v2;
        }
        s0.endReplaceGroup();
        l l1 = this.h;
        boolean z8 = s0.changed(l1);
        boolean z9 = s0.changed(v1);
        Object object6 = s0.rememberedValue();
        if((z8 | z9) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new K(v1, 4, l1);
            s0.updateRememberedValue(object6);
        }
        c0.PopularListFooter(popularListIcon0, ((a)object6), s0, 0);
        s0.endNode();
        return L.INSTANCE;
    }
}

