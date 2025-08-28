package androidx.compose.material3;

import U7.l;
import Z7.B;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ModalBottomSheetKt.Scrim.1.1 extends Lambda implements l {
    final a2 $alpha$delegate;
    final long $color;

    public ModalBottomSheetKt.Scrim.1.1(long v, a2 a20) {
        this.$color = v;
        this.$alpha$delegate = a20;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((DrawScope)object0));
        return L.INSTANCE;
    }

    public final void invoke(DrawScope drawScope0) {
        float f = B.coerceIn(ModalBottomSheetKt.access$Scrim_3J_VO9M$lambda$10(this.$alpha$delegate), 0.0f, 1.0f);
        DrawScope.drawRect-n-J9OG0$default(drawScope0, this.$color, 0L, 0L, f, null, null, 0, 0x76, null);
    }
}

