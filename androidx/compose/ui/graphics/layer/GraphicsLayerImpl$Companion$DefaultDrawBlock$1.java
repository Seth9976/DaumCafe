package androidx.compose.ui.graphics.layer;

import U7.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class GraphicsLayerImpl.Companion.DefaultDrawBlock.1 extends Lambda implements l {
    public static final GraphicsLayerImpl.Companion.DefaultDrawBlock.1 INSTANCE;

    static {
        GraphicsLayerImpl.Companion.DefaultDrawBlock.1.INSTANCE = new GraphicsLayerImpl.Companion.DefaultDrawBlock.1();
    }

    public GraphicsLayerImpl.Companion.DefaultDrawBlock.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((DrawScope)object0));
        return L.INSTANCE;
    }

    public final void invoke(DrawScope drawScope0) {
        DrawScope.drawRect-n-J9OG0$default(drawScope0, b0.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 0x7E, null);
    }
}

