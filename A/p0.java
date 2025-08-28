package a;

import U7.a;
import U7.l;
import U7.p;
import a2.b;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import com.kakao.kandinsky.preview.PreviewAnimator;
import com.kakao.kandinsky.preview.PreviewGestureController;
import com.kakao.kandinsky.selector.SelectorEvent;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class p0 extends Lambda implements p {
    public final KandinskyActivity a;

    public p0(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        s s0 = (s)(((o)object0));
        s0.startReplaceGroup(0x5521E8D6);
        Object object2 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(null, null, 2, null);
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceGroup();
        SelectorEvent selectorEvent0 = (SelectorEvent)((D0)object2).component1();
        l l0 = ((D0)object2).component2();
        s0.startReplaceGroup(0x5521E92A);
        Object object3 = s0.rememberedValue();
        if(object3 == n0.getEmpty()) {
            object3 = new PreviewAnimator();
            s0.updateRememberedValue(object3);
        }
        s0.endReplaceGroup();
        t t0 = w.Companion;
        w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
        KandinskyActivity kandinskyActivity0 = this.a;
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v = k.getCurrentCompositeKeyHash(s0, 0);
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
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
        Updater.set-impl(s0, w1, f1.getSetModifier());
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        a2 a20 = N1.collectAsState(kandinskyActivity0.a().getUiState(), null, s0, 8, 1);
        b.s s1 = ((b)a20.getValue()).a;
        s0.startReplaceGroup(0xD6CF0D13);
        boolean z = s0.changed(s1);
        Object object4 = s0.rememberedValue();
        if(z || object4 == n0.getEmpty()) {
            object4 = new PreviewGestureController();
            s0.updateRememberedValue(object4);
        }
        s0.endReplaceGroup();
        KandinskyActivity.a(kandinskyActivity0, ((PreviewAnimator)object3), ((PreviewGestureController)object4), ((b)a20.getValue()).a, s0, 0x1006);
        KandinskyActivity.a(kandinskyActivity0, boxScopeInstance0, ((b)a20.getValue()), l0, ((PreviewAnimator)object3), s0, 35910);
        s0.startMovableGroup(0xD6CF0EF4, ((b)a20.getValue()).a);
        boolean z1 = ((PreviewGestureController)object4).isChanged();
        s0.startReplaceGroup(0xD6CF0F47);
        boolean z2 = s0.changed(((PreviewGestureController)object4));
        Object object5 = s0.rememberedValue();
        if(z2 || object5 == n0.getEmpty()) {
            object5 = new m0(((PreviewGestureController)object4), ((PreviewAnimator)object3));
            s0.updateRememberedValue(object5);
        }
        s0.endReplaceGroup();
        BackHandlerKt.BackHandler(z1, ((a)object5), s0, 0, 0);
        s0.endMovableGroup();
        String s2 = ((b)a20.getValue()).o.getOriginalUri();
        s0.startReplaceGroup(0xD6CF105F);
        boolean z3 = s0.changed(((PreviewGestureController)object4));
        Object object6 = s0.rememberedValue();
        if(z3 || object6 == n0.getEmpty()) {
            object6 = new a.n0(((PreviewGestureController)object4), ((PreviewAnimator)object3), null);
            s0.updateRememberedValue(object6);
        }
        s0.endReplaceGroup();
        EffectsKt.LaunchedEffect(s2, ((p)object6), s0, 0x40);
        s0.startReplaceGroup(0xD6CF1153);
        boolean z4 = s0.changed(l0);
        Object object7 = s0.rememberedValue();
        if(z4 || object7 == n0.getEmpty()) {
            object7 = new o0(l0);
            s0.updateRememberedValue(object7);
        }
        s0.endReplaceGroup();
        KandinskyActivity.a(kandinskyActivity0, selectorEvent0, ((a)object7), s0, SelectorEvent.$stable | 0x200);
        s0.startReplaceGroup(0x5521EE87);
        if(((b)a20.getValue()).e) {
            w w2 = SizeKt.size-VpY3zN4(OffsetKt.offset-VpY3zN4(t0, DpExtensionKt.toDp(((b)a20.getValue()).c.getLeft(), s0, 0), DpExtensionKt.toDp(((b)a20.getValue()).c.getTop(), s0, 0)), DpExtensionKt.toDp(((b)a20.getValue()).c.getWidth(), s0, 0), DpExtensionKt.toDp(((b)a20.getValue()).c.getHeight(), s0, 0));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v1 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                z.w(v1, s0, v1, p1);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            KandinskyActivity.c(kandinskyActivity0, s0, 8);
            s0.endNode();
        }
        boolean z5 = !z.B(s0);
        return L.INSTANCE;
    }
}

