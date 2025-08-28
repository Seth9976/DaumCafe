package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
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
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.TwoRowsTopAppBar.6 extends Lambda implements p {
    final p $actionsRow;
    final float $bottomTitleAlpha;
    final float $collapsedHeight;
    final T2 $colors;
    final float $expandedHeight;
    final boolean $hideBottomRowSemantics;
    final boolean $hideTopRowSemantics;
    final p $navigationIcon;
    final U2 $scrollBehavior;
    final p $smallTitle;
    final k0 $smallTitleTextStyle;
    final p $title;
    final Ref.IntRef $titleBottomPaddingPx;
    final k0 $titleTextStyle;
    final float $topTitleAlpha;
    final p1 $windowInsets;

    public AppBarKt.TwoRowsTopAppBar.6(p1 p10, float f, T2 t20, p p0, k0 k00, float f1, boolean z, p p1, p p2, float f2, U2 u20, p p3, k0 k01, float f3, Ref.IntRef ref$IntRef0, boolean z1) {
        this.$windowInsets = p10;
        this.$collapsedHeight = f;
        this.$colors = t20;
        this.$smallTitle = p0;
        this.$smallTitleTextStyle = k00;
        this.$topTitleAlpha = f1;
        this.$hideTopRowSemantics = z;
        this.$navigationIcon = p1;
        this.$actionsRow = p2;
        this.$expandedHeight = f2;
        this.$scrollBehavior = u20;
        this.$title = p3;
        this.$titleTextStyle = k01;
        this.$bottomTitleAlpha = f3;
        this.$titleBottomPaddingPx = ref$IntRef0;
        this.$hideBottomRowSemantics = z1;
        super(2);
    }

    public static float b() {
        return 0.0f;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        p p5;
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        p1 p10 = this.$windowInsets;
        float f = this.$collapsedHeight;
        T2 t20 = this.$colors;
        p p0 = this.$smallTitle;
        k0 k00 = this.$smallTitleTextStyle;
        p p1 = this.$actionsRow;
        float f1 = this.$expandedHeight;
        float f2 = this.$topTitleAlpha;
        Ref.IntRef ref$IntRef0 = this.$titleBottomPaddingPx;
        boolean z = this.$hideBottomRowSemantics;
        t t0 = w.Companion;
        Arrangement arrangement0 = Arrangement.INSTANCE;
        p p2 = this.$navigationIcon;
        boolean z1 = this.$hideTopRowSemantics;
        k0 k01 = this.$titleTextStyle;
        n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), g.Companion.getStart(), o0, 0);
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        androidx.compose.runtime.F f3 = ((s)o0).getCurrentCompositionLocalMap();
        float f4 = this.$bottomTitleAlpha;
        w w0 = n.materializeModifier(((s)o0), t0);
        U2 u20 = this.$scrollBehavior;
        f f5 = androidx.compose.ui.node.g.Companion;
        p p3 = this.$title;
        a a0 = f5.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p4 = z.e(f5, o1, n00, o1, f3);
        if(((s)o1).getInserting()) {
            p5 = p1;
            z.w(v1, ((s)o1), v1, p4);
        }
        else {
            p5 = p1;
            if(!A.areEqual(((s)o1).rememberedValue(), v1)) {
                z.w(v1, ((s)o1), v1, p4);
            }
        }
        Updater.set-impl(((s)o1), w0, f5.getSetModifier());
        AppBarKt.access$TopAppBarLayout-kXwM9vE(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.draw.f.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(t0, p10)), 0.0f, f, 1, null), new c(), t20.getNavigationIconContentColor-0d7_KjU(), t20.getTitleContentColor-0d7_KjU(), t20.getActionIconContentColor-0d7_KjU(), p0, k00, f2, arrangement0.getCenter(), arrangement0.getStart(), 0, z1, p2, p5, ((s)o0), 0x36000030, 0xC06);  // 初始化器: Ljava/lang/Object;-><init>()V
        w w1 = SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.draw.f.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(t0, t1.only-bOOhFvg(p10, v1.Companion.getHorizontal-JoeWqyM()))), 0.0f, f1 - f, 1, null);
        boolean z2 = ((s)o0).changed(u20);
        Object object0 = ((s)o0).rememberedValue();
        if(z2 || object0 == o.Companion.getEmpty()) {
            object0 = new b(u20, 1);
            ((s)o0).updateRememberedValue(object0);
        }
        AppBarKt.access$TopAppBarLayout-kXwM9vE(w1, ((R1)object0), t20.getNavigationIconContentColor-0d7_KjU(), t20.getTitleContentColor-0d7_KjU(), t20.getActionIconContentColor-0d7_KjU(), p3, k01, f4, arrangement0.getBottom(), arrangement0.getStart(), ref$IntRef0.element, z, K.INSTANCE.getLambda-17$material3_release(), K.INSTANCE.getLambda-18$material3_release(), ((s)o0), 0x36000000, 0xD80);
        ((s)o0).endNode();
    }

    private static final float invoke$lambda$3$lambda$0() [...] // Inlined contents

    private static final float invoke$lambda$3$lambda$2$lambda$1(U2 u20) {
        if(u20 != null) {
            W2 w20 = u20.getState();
            return w20 == null ? 0.0f : w20.getHeightOffset();
        }
        return 0.0f;
    }
}

