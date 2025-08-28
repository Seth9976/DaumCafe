package androidx.compose.foundation;

import U7.l;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BorderModifierNode.drawGenericBorder.3 extends Lambda implements l {
    final Ref.ObjectRef $cacheImageBitmap;
    final d0 $colorFilter;
    final O.l $pathBounds;
    final long $pathBoundsSize;

    public BorderModifierNode.drawGenericBorder.3(O.l l0, Ref.ObjectRef ref$ObjectRef0, long v, d0 d00) {
        this.$pathBounds = l0;
        this.$cacheImageBitmap = ref$ObjectRef0;
        this.$pathBoundsSize = v;
        this.$colorFilter = d00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((f)object0));
        return L.INSTANCE;
    }

    public final void invoke(f f0) {
        A0 a00;
        ((Y)f0).drawContent();
        float f1 = this.$pathBounds.getLeft();
        float f2 = this.$pathBounds.getTop();
        long v = this.$pathBoundsSize;
        d0 d00 = this.$colorFilter;
        ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(f1, f2);
        try {
            a00 = (A0)this.$cacheImageBitmap.element;
        }
        catch(Throwable throwable0) {
            ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(-f1, -f2);
            throw throwable0;
        }
        Y y0 = (Y)f0;
        try {
            DrawScope.drawImage-AZ2fEMs$default(y0, a00, 0L, v, 0L, 0L, 0.0f, null, d00, 0, 0, 890, null);
        }
        catch(Throwable throwable0) {
            ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(-f1, -f2);
            throw throwable0;
        }
        ((d)((b)((Y)f0).getDrawContext()).getTransform()).translate(-f1, -f2);
    }
}

