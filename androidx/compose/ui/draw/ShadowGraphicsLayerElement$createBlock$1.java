package androidx.compose.ui.draw;

import U7.l;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/x0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ShadowGraphicsLayerElement.createBlock.1 extends Lambda implements l {
    public ShadowGraphicsLayerElement.createBlock.1(ShadowGraphicsLayerElement shadowGraphicsLayerElement0) {
        ShadowGraphicsLayerElement.this = shadowGraphicsLayerElement0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((x0)object0));
        return L.INSTANCE;
    }

    public final void invoke(x0 x00) {
        ((q1)x00).setShadowElevation(((q1)x00).toPx-0680j_4(ShadowGraphicsLayerElement.this.getElevation-D9Ej5fM()));
        ((q1)x00).setShape(ShadowGraphicsLayerElement.this.getShape());
        ((q1)x00).setClip(ShadowGraphicsLayerElement.this.getClip());
        ((q1)x00).setAmbientShadowColor-8_81llA(ShadowGraphicsLayerElement.this.getAmbientColor-0d7_KjU());
        ((q1)x00).setSpotShadowColor-8_81llA(ShadowGraphicsLayerElement.this.getSpotColor-0d7_KjU());
    }
}

