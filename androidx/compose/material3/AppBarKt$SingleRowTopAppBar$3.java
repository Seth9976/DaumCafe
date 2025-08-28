package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.SingleRowTopAppBar.3 extends Lambda implements p {
    final p $actionsRow;
    final boolean $centeredTitle;
    final T2 $colors;
    final float $expandedHeight;
    final p $navigationIcon;
    final U2 $scrollBehavior;
    final p $title;
    final k0 $titleTextStyle;
    final p1 $windowInsets;

    public AppBarKt.SingleRowTopAppBar.3(p1 p10, float f, U2 u20, T2 t20, p p0, k0 k00, boolean z, p p1, p p2) {
        this.$windowInsets = p10;
        this.$expandedHeight = f;
        this.$scrollBehavior = u20;
        this.$colors = t20;
        this.$title = p0;
        this.$titleTextStyle = k00;
        this.$centeredTitle = z;
        this.$navigationIcon = p1;
        this.$actionsRow = p2;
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
        w w0 = SizeKt.heightIn-VpY3zN4$default(f.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(w.Companion, this.$windowInsets)), 0.0f, this.$expandedHeight, 1, null);
        boolean z = ((s)o0).changed(this.$scrollBehavior);
        U2 u20 = this.$scrollBehavior;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new b(u20, 0);
            ((s)o0).updateRememberedValue(object0);
        }
        long v1 = this.$colors.getNavigationIconContentColor-0d7_KjU();
        long v2 = this.$colors.getTitleContentColor-0d7_KjU();
        long v3 = this.$colors.getActionIconContentColor-0d7_KjU();
        p p0 = this.$title;
        k0 k00 = this.$titleTextStyle;
        Arrangement arrangement0 = Arrangement.INSTANCE;
        t t0 = arrangement0.getCenter();
        androidx.compose.foundation.layout.s s0 = this.$centeredTitle ? arrangement0.getCenter() : arrangement0.getStart();
        AppBarKt.access$TopAppBarLayout-kXwM9vE(w0, ((R1)object0), v1, v2, v3, p0, k00, 1.0f, t0, s0, 0, false, this.$navigationIcon, this.$actionsRow, ((s)o0), 0x6C00000, 0xC36);
    }

    private static final float invoke$lambda$1$lambda$0(U2 u20) {
        if(u20 != null) {
            W2 w20 = u20.getState();
            return w20 == null ? 0.0f : w20.getHeightOffset();
        }
        return 0.0f;
    }
}

