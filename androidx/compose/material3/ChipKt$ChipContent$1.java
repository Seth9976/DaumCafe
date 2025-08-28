package androidx.compose.material3;

import B.e;
import U7.a;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ChipKt.ChipContent.1 extends Lambda implements p {
    final p $avatar;
    final p $label;
    final p $leadingIcon;
    final long $leadingIconColor;
    final float $minHeight;
    final O0 $paddingValues;
    final p $trailingIcon;
    final long $trailingIconColor;

    public ChipKt.ChipContent.1(float f, O0 o00, p p0, p p1, p p2, long v, p p3, long v1) {
        this.$minHeight = f;
        this.$paddingValues = o00;
        this.$avatar = p0;
        this.$leadingIcon = p1;
        this.$trailingIcon = p2;
        this.$leadingIconColor = v;
        this.$label = p3;
        this.$trailingIconColor = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        t t0 = w.Companion;
        w w0 = PaddingKt.padding(SizeKt.defaultMinSize-VpY3zN4$default(t0, 0.0f, this.$minHeight, 1, null), this.$paddingValues);
        ChipKt.ChipContent.1.1 chipKt$ChipContent$1$10 = ChipKt.ChipContent.1.1.INSTANCE;
        p p0 = this.$avatar;
        p p1 = this.$leadingIcon;
        p p2 = this.$trailingIcon;
        long v1 = this.$leadingIconColor;
        p p3 = this.$label;
        long v2 = this.$trailingIconColor;
        int v3 = k.getCurrentCompositeKeyHash(o0, 0);
        s s0 = (s)o0;
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = g.Companion;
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
        Updater.set-impl(s0, chipKt$ChipContent$1$10, f1.getSetMeasurePolicy());
        Updater.set-impl(s0, f0, f1.getSetResolvedCompositionLocals());
        p p4 = f1.getSetCompositeKeyHash();
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p4);
        }
        e.B(f1, s0, w1, s0, 0xB2EBCBF9);
        if(p0 != null || p1 != null) {
            w w2 = P.layoutId(t0, "leadingIcon");
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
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
            p p5 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p5);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            if(p0 != null) {
                s0.startReplaceGroup(832680499);
                p0.invoke(s0, 0);
            }
            else if(p1 == null) {
                s0.startReplaceGroup(833040347);
            }
            else {
                s0.startReplaceGroup(0x31A35855);
                CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v1)), p1, s0, a1.$stable);
            }
            s0.endReplaceGroup();
            s0.endNode();
        }
        s0.endReplaceGroup();
        w w4 = PaddingKt.padding-VpY3zN4(P.layoutId(t0, "label"), ChipKt.access$getHorizontalElementsPadding$p(), 0.0f);
        d d0 = androidx.compose.ui.g.Companion;
        n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), s0, 54);
        int v5 = k.getCurrentCompositeKeyHash(s0, 0);
        F f3 = s0.getCurrentCompositionLocalMap();
        w w5 = n.materializeModifier(s0, w4);
        a a2 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a2);
        }
        else {
            s0.useNode();
        }
        p p6 = z.e(f1, s0, n01, s0, f3);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
            z.w(v5, s0, v5, p6);
        }
        p3.invoke(s0, e.g(f1, s0, w5, 0));
        s0.endNode();
        s0.startReplaceGroup(0xB2EC5224);
        if(p2 != null) {
            w w6 = P.layoutId(t0, "trailingIcon");
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p7 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p7);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v2)), p2, s0, a1.$stable);
            s0.endNode();
        }
        boolean z = !z.B(s0);
    }
}

