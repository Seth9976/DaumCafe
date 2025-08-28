package androidx.compose.foundation;

import B.e;
import O.r;
import U7.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.drawscope.o;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BorderModifierNode.drawRoundRectBorder.1 extends Lambda implements l {
    final long $borderSize;
    final o $borderStroke;
    final P $brush;
    final long $cornerRadius;
    final boolean $fillArea;
    final float $halfStroke;
    final float $strokeWidth;
    final long $topLeft;

    public BorderModifierNode.drawRoundRectBorder.1(boolean z, P p0, long v, float f, float f1, long v1, long v2, o o0) {
        this.$fillArea = z;
        this.$brush = p0;
        this.$cornerRadius = v;
        this.$halfStroke = f;
        this.$strokeWidth = f1;
        this.$topLeft = v1;
        this.$borderSize = v2;
        this.$borderStroke = o0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((f)object0));
        return L.INSTANCE;
    }

    public final void invoke(f f0) {
        long v3;
        b b1;
        Y y0 = (Y)f0;
        y0.drawContent();
        if(this.$fillArea) {
            DrawScope.drawRoundRect-ZuiqVtQ$default(y0, this.$brush, 0L, 0L, this.$cornerRadius, 0.0f, null, null, 0, 0xF6, null);
            return;
        }
        float f1 = this.$halfStroke;
        if(O.b.getX-impl(this.$cornerRadius) < f1) {
            float f2 = r.getWidth-impl(y0.getSize-NH-jbRc());
            float f3 = r.getHeight-impl(y0.getSize-NH-jbRc());
            int v = Z.Companion.getDifference-rtfAjoo();
            P p0 = this.$brush;
            long v1 = this.$cornerRadius;
            b b0 = (b)y0.getDrawContext();
            long v2 = b0.getSize-NH-jbRc();
            b0.getCanvas().save();
            try {
                ((d)b0.getTransform()).clipRect-N_I0leg(this.$strokeWidth, this.$strokeWidth, f2 - this.$strokeWidth, f3 - this.$strokeWidth, v);
                b1 = b0;
            }
            catch(Throwable throwable0) {
                v3 = v2;
                b1 = b0;
                e.A(b1, v3);
                throw throwable0;
            }
            try {
                DrawScope.drawRoundRect-ZuiqVtQ$default(y0, p0, 0L, 0L, v1, 0.0f, null, null, 0, 0xF6, null);
            }
            catch(Throwable throwable0) {
                v3 = v2;
                e.A(b1, v3);
                throw throwable0;
            }
            e.A(b1, v2);
            return;
        }
        DrawScope.drawRoundRect-ZuiqVtQ$default(y0, this.$brush, this.$topLeft, this.$borderSize, p.access$shrink-Kibmq7A(this.$cornerRadius, f1), 0.0f, this.$borderStroke, null, 0, 0xD0, null);
    }
}

