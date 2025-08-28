package androidx.compose.foundation;

import U7.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BorderKt.drawRectBorder.1 extends Lambda implements l {
    final P $brush;
    final long $rectTopLeft;
    final long $size;
    final j $style;

    public BorderKt.drawRectBorder.1(P p0, long v, long v1, j j0) {
        this.$brush = p0;
        this.$rectTopLeft = v;
        this.$size = v1;
        this.$style = j0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((f)object0));
        return L.INSTANCE;
    }

    public final void invoke(f f0) {
        ((Y)f0).drawContent();
        DrawScope.drawRect-AsUm42w$default(((Y)f0), this.$brush, this.$rectTopLeft, this.$size, 0.0f, this.$style, null, 0, 104, null);
    }
}

