package androidx.compose.material3;

import U7.l;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Tooltip_androidKt.drawCaretWithPath.4 extends Lambda implements l {
    final N $anchorLayoutCoordinates;
    final long $containerColor;
    final U0 $path;

    public Tooltip_androidKt.drawCaretWithPath.4(N n0, U0 u00, long v) {
        this.$anchorLayoutCoordinates = n0;
        this.$path = u00;
        this.$containerColor = v;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((f)object0));
        return L.INSTANCE;
    }

    public final void invoke(f f0) {
        if(this.$anchorLayoutCoordinates != null) {
            ((Y)f0).drawContent();
            DrawScope.drawPath-LG529CI$default(((Y)f0), this.$path, this.$containerColor, 0.0f, null, null, 0, 60, null);
        }
    }
}

