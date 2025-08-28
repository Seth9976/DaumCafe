package net.daum.android.cafe.v5.presentation.screen.otable.details.composable;

import B.j;
import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.lazy.b;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.domain.model.SuspendProfileModel;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import ud.c;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.3 extends Lambda implements r {
    final List $items;
    final l $onClickProfileItem$inlined;
    final l $onClickUnsuspend$inlined;

    public OtableSuspendProfileListScreenKt.useSuspendProfileListItems..inlined.itemsIndexed.default.3(List list0, l l0, l l1) {
        this.$items = list0;
        this.$onClickProfileItem$inlined = l0;
        this.$onClickUnsuspend$inlined = l1;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(b b0, int v, o o0, int v1) {
        int v2 = (v1 & 6) == 0 ? v1 | (((s)o0).changed(b0) ? 4 : 2) : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o0).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        SuspendProfileModel suspendProfileModel0 = (SuspendProfileModel)this.$items.get(v);
        s s0 = (s)o0;
        s0.startReplaceGroup(0xD9B85AD3);
        t t0 = w.Companion;
        boolean z = s0.changed(this.$onClickProfileItem$inlined);
        boolean z1 = s0.changed(suspendProfileModel0);
        Object object0 = s0.rememberedValue();
        if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(this.$onClickProfileItem$inlined, suspendProfileModel0);
            s0.updateRememberedValue(object0);
        }
        w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(I.buttonClickable-Vn3bF5k$default(t0, null, null, ((U7.a)object0), 3, null), 54.0f), 0.0f, 1, null), 18.0f, 0.0f, 2, null);
        n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(16.0f), g.Companion.getCenterVertically(), s0, 54);
        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        U7.a a0 = f1.getConstructor();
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
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        TextKt.Text--4IGK_g(suspendProfileModel0.getNickname(), X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null), c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c.INSTANCE.getTypography(s0, 6).getBody1(), s0, 0, 0, 0xFFF8);
        w w2 = SizeKt.height-3ABfNKs(t0, 32.0f);
        String s1 = Z.k.stringResource(Z0.OcafeProfileInfoFragment_blocked_unblock, s0, 0);
        long v4 = c.INSTANCE.getColors(s0, 6).getTransparent(s0, 0);
        long v5 = c.INSTANCE.getColors(s0, 6).getType1(s0, 0);
        k0 k00 = c.INSTANCE.getTypography(s0, 6).getBody5();
        androidx.compose.foundation.r r0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, c.INSTANCE.getColors(s0, 6).getBtnLineGrey(s0, 0));
        j j0 = B.k.RoundedCornerShape(50);
        boolean z2 = s0.changed(this.$onClickUnsuspend$inlined);
        boolean z3 = s0.changed(suspendProfileModel0);
        Object object1 = s0.rememberedValue();
        if((z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.composable.b(this.$onClickUnsuspend$inlined, suspendProfileModel0);
            s0.updateRememberedValue(object1);
        }
        D.CafeTextButton-QPuc2h0(w2, s1, null, false, j0, r0, v4, v5, null, k00, ((U7.a)object1), s0, 6, 0, 0x10C);
        s0.endNode();
        s0.endReplaceGroup();
    }
}

