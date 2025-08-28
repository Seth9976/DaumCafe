package Vc;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.n;

public final class h0 implements q {
    public final boolean b;
    public final l c;
    public final n d;
    public final boolean e;
    public final boolean f;

    public h0(boolean z, l l0, n n0, boolean z1, boolean z2) {
        super();
        this.b = z;
        this.c = l0;
        this.d = n0;
        this.e = z1;
        this.f = z2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        s s0;
        A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        l l0 = this.c;
        if(this.b) {
            s0 = (s)(((o)object1));
            s0.startReplaceGroup(2092204046);
            o0.HomeDebugMenu(l0, s0, 0);
        }
        else {
            s0 = (s)(((o)object1));
            s0.startReplaceGroup(0x7C903504);
        }
        s0.endReplaceGroup();
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s1 = (s)(((o)object1));
        F f0 = s1.getCurrentCompositionLocalMap();
        w w0 = androidx.compose.ui.n.materializeModifier(s1, w.Companion);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a0);
        }
        else {
            s1.useNode();
        }
        p p0 = z.e(f1, s1, n00, s1, f0);
        if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v)) {
            z.w(v, s1, v, p0);
        }
        Updater.set-impl(s1, w0, f1.getSetModifier());
        Painter painter0 = Z.g.painterResource(S0.ic_nav_44_search, s1, 0);
        String s2 = Z.k.stringResource(Z0.search, s1, 0);
        boolean z = s1.changed(l0);
        n n0 = this.d;
        boolean z1 = s1.changed(n0);
        Object object3 = s1.rememberedValue();
        if((z | z1) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new T(l0, n0, 3);
            s1.updateRememberedValue(object3);
        }
        net.daum.android.cafe.v5.presentation.screen.composable.common.o0.CafeNavigationIconButton-sTxsimY(null, painter0, s2, false, 0L, 0L, 0L, false, ((a)object3), s1, 0, 0xF9);
        o0.HomeTrendTooltipPopup(this.f, s1, 0);
        s1.endNode();
        Painter painter1 = Z.g.painterResource(S0.ic_nav_44_create, s1, 0);
        boolean z2 = s1.changed(l0);
        boolean z3 = s1.changed(n0);
        Object object4 = s1.rememberedValue();
        if((z2 | z3) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new T(l0, n0, 4);
            s1.updateRememberedValue(object4);
        }
        net.daum.android.cafe.v5.presentation.screen.composable.common.o0.CafeNavigationIconButton-sTxsimY(null, painter1, "create", false, 0L, 0L, 0L, false, ((a)object4), s1, 0x180, 0xF9);
        Painter painter2 = Z.g.painterResource(S0.ic_nav_44_setting, s1, 0);
        String s3 = Z.k.stringResource(Z0.setting, s1, 0);
        boolean z4 = s1.changed(l0);
        boolean z5 = s1.changed(n0);
        Object object5 = s1.rememberedValue();
        if((z4 | z5) != 0 || object5 == o.Companion.getEmpty()) {
            object5 = new T(l0, n0, 5);
            s1.updateRememberedValue(object5);
        }
        net.daum.android.cafe.v5.presentation.screen.composable.common.o0.CafeNavigationIconButton-sTxsimY(null, painter2, s3, false, 0L, 0L, 0L, this.e, ((a)object5), s1, 0, 0x79);
        return L.INSTANCE;
    }
}

