package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import hd.i;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryScreenKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;

public final class l implements q {
    public final i b;
    public final OcafeSearchShotFragment c;
    public final a2 d;

    public l(i i0, OcafeSearchShotFragment ocafeSearchShotFragment0, a2 a20) {
        super();
        this.b = i0;
        this.c = ocafeSearchShotFragment0;
        this.d = a20;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((O0)object0), "paddingValues");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((O0)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = PaddingKt.padding(w.Companion, ((O0)object0));
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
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
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        i i0 = this.b;
        boolean z = i0.getHasFocus();
        OcafeSearchShotFragment ocafeSearchShotFragment0 = this.c;
        if(z) {
            s0.startReplaceGroup(0x2195E01);
            String s1 = i0.getQuery().getText();
            boolean z1 = s0.changedInstance(ocafeSearchShotFragment0);
            boolean z2 = s0.changed(i0);
            Object object3 = s0.rememberedValue();
            if((z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.g(ocafeSearchShotFragment0, i0, 0);
                s0.updateRememberedValue(object3);
            }
            OcafeSearchShotQueryScreenKt.OcafeSearchShotQueryRoute(null, s1, ((U7.l)object3), s0, 0, 1);
        }
        else {
            s0.startReplaceGroup(0x21ED57C);
            Object object4 = this.d.getValue();
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel0 = ocafeSearchShotFragment0.p();
            boolean z3 = s0.changedInstance(ocafeSearchShotResultViewModel0);
            Object object5 = s0.rememberedValue();
            if(z3 || object5 == o.Companion.getEmpty()) {
                object5 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.2.1(ocafeSearchShotResultViewModel0);
                s0.updateRememberedValue(object5);
            }
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel1 = ocafeSearchShotFragment0.p();
            boolean z4 = s0.changedInstance(ocafeSearchShotResultViewModel1);
            Object object6 = s0.rememberedValue();
            if(z4 || object6 == o.Companion.getEmpty()) {
                object6 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.3.1(ocafeSearchShotResultViewModel1);
                s0.updateRememberedValue(object6);
            }
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel2 = ocafeSearchShotFragment0.p();
            boolean z5 = s0.changedInstance(ocafeSearchShotResultViewModel2);
            Object object7 = s0.rememberedValue();
            if(z5 || object7 == o.Companion.getEmpty()) {
                object7 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.4.1(ocafeSearchShotResultViewModel2);
                s0.updateRememberedValue(object7);
            }
            boolean z6 = s0.changedInstance(ocafeSearchShotFragment0);
            Object object8 = s0.rememberedValue();
            if(z6 || object8 == o.Companion.getEmpty()) {
                object8 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.5.1(ocafeSearchShotFragment0);
                s0.updateRememberedValue(object8);
            }
            boolean z7 = s0.changed(i0);
            boolean z8 = s0.changedInstance(ocafeSearchShotFragment0);
            Object object9 = s0.rememberedValue();
            if((z7 | z8) != 0 || object9 == o.Companion.getEmpty()) {
                object9 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.g(i0, ocafeSearchShotFragment0);
                s0.updateRememberedValue(object9);
            }
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel3 = ocafeSearchShotFragment0.p();
            boolean z9 = s0.changedInstance(ocafeSearchShotResultViewModel3);
            Object object10 = s0.rememberedValue();
            if(z9 || object10 == o.Companion.getEmpty()) {
                object10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.7.1(ocafeSearchShotResultViewModel3);
                s0.updateRememberedValue(object10);
            }
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel4 = ocafeSearchShotFragment0.p();
            boolean z10 = s0.changedInstance(ocafeSearchShotResultViewModel4);
            Object object11 = s0.rememberedValue();
            if(z10 || object11 == o.Companion.getEmpty()) {
                object11 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.8.1(ocafeSearchShotResultViewModel4);
                s0.updateRememberedValue(object11);
            }
            OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel5 = ocafeSearchShotFragment0.p();
            boolean z11 = s0.changedInstance(ocafeSearchShotResultViewModel5);
            Object object12 = s0.rememberedValue();
            if(z11 || object12 == o.Companion.getEmpty()) {
                object12 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.9.1(ocafeSearchShotResultViewModel5);
                s0.updateRememberedValue(object12);
            }
            net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.OcafeSearchShotResultScreen(((v)object4), ((a)object5), ((a)object6), ((a)object7), ((U7.l)object8), ((U7.l)object9), ((U7.l)object10), ((a)object11), ((a)object12), s0, 0);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

