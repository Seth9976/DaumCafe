package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import Tc.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.k;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;

public final class j implements q {
    public final OcafeSideMenuSection b;
    public final boolean c;
    public final boolean d;
    public final l e;
    public final List f;
    public final boolean g;

    public j(OcafeSideMenuSection ocafeSideMenuSection0, boolean z, boolean z1, l l0, List list0, boolean z2) {
        super();
        this.b = ocafeSideMenuSection0;
        this.c = z;
        this.d = z1;
        this.e = l0;
        this.f = list0;
        this.g = z2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v1;
        A.checkNotNullParameter(((b)object0), "$this$item");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = k.animateContentSize$default(w.Companion, null, null, 3, null);
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object1), 0);
        int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
        androidx.compose.runtime.F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)(((o)object1))), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)(((o)object1))).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)(((o)object1))).startReusableNode();
        if(((s)(((o)object1))).getInserting()) {
            ((s)(((o)object1))).createNode(a0);
        }
        else {
            ((s)(((o)object1))).useNode();
        }
        o o0 = Updater.constructor-impl(((s)(((o)object1))));
        p p0 = z.e(f1, o0, n00, o0, f0);
        if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
            z.w(v, ((s)o0), v, p0);
        }
        Updater.set-impl(((s)o0), w1, f1.getSetModifier());
        H h0 = H.INSTANCE;
        OcafeSideMenuSection ocafeSideMenuSection0 = this.b;
        switch(m.$EnumSwitchMapping$0[ocafeSideMenuSection0.ordinal()]) {
            case 1: {
                v1 = Z0.recently_visited;
                break;
            }
            case 2: {
                v1 = Z0.favorite;
                break;
            }
            case 3: {
                v1 = Z0.created_tables;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String s = Z.k.stringResource(v1, ((s)(((o)object1))), 0);
        l l0 = this.e;
        boolean z = ((s)(((o)object1))).changed(l0);
        boolean z1 = ((s)(((o)object1))).changed(ocafeSideMenuSection0.ordinal());
        boolean z2 = this.c;
        boolean z3 = ((s)(((o)object1))).changed(z2);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z3) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new e(l0, ocafeSideMenuSection0, z2, 2);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        net.daum.android.cafe.v5.presentation.screen.drawer.composable.p.SideMenuSectionItem(null, s, z2, this.d, false, ((a)object3), ((s)(((o)object1))), 0, 17);
        AnimatedVisibilityKt.AnimatedVisibility(h0, !z2, null, EnterExitTransitionKt.fadeIn$default(new E0(200, 100, null, 4, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(new E0(100, 0, null, 6, null), 0.0f, 2, null), null, androidx.compose.runtime.internal.b.rememberComposableLambda(531754040, true, new Ca.f(this.f, this.g, l0, z2), ((s)(((o)object1))), 54), ((s)(((o)object1))), 1600518, 18);
        ((s)(((o)object1))).endNode();
        return L.INSTANCE;
    }
}

