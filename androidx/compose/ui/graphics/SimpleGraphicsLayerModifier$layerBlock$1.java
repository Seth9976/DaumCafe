package androidx.compose.ui.graphics;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/x0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SimpleGraphicsLayerModifier.layerBlock.1 extends Lambda implements l {
    public SimpleGraphicsLayerModifier.layerBlock.1(SimpleGraphicsLayerModifier simpleGraphicsLayerModifier0) {
        SimpleGraphicsLayerModifier.this = simpleGraphicsLayerModifier0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((x0)object0));
        return L.INSTANCE;
    }

    public final void invoke(x0 x00) {
        ((q1)x00).setScaleX(SimpleGraphicsLayerModifier.this.getScaleX());
        ((q1)x00).setScaleY(SimpleGraphicsLayerModifier.this.getScaleY());
        ((q1)x00).setAlpha(SimpleGraphicsLayerModifier.this.getAlpha());
        ((q1)x00).setTranslationX(SimpleGraphicsLayerModifier.this.getTranslationX());
        ((q1)x00).setTranslationY(SimpleGraphicsLayerModifier.this.getTranslationY());
        ((q1)x00).setShadowElevation(SimpleGraphicsLayerModifier.this.getShadowElevation());
        ((q1)x00).setRotationX(SimpleGraphicsLayerModifier.this.getRotationX());
        ((q1)x00).setRotationY(SimpleGraphicsLayerModifier.this.getRotationY());
        ((q1)x00).setRotationZ(SimpleGraphicsLayerModifier.this.getRotationZ());
        ((q1)x00).setCameraDistance(SimpleGraphicsLayerModifier.this.getCameraDistance());
        ((q1)x00).setTransformOrigin-__ExYCQ(SimpleGraphicsLayerModifier.this.getTransformOrigin-SzJe1aQ());
        ((q1)x00).setShape(SimpleGraphicsLayerModifier.this.getShape());
        ((q1)x00).setClip(SimpleGraphicsLayerModifier.this.getClip());
        ((q1)x00).setRenderEffect(SimpleGraphicsLayerModifier.this.getRenderEffect());
        ((q1)x00).setAmbientShadowColor-8_81llA(SimpleGraphicsLayerModifier.this.getAmbientShadowColor-0d7_KjU());
        ((q1)x00).setSpotShadowColor-8_81llA(SimpleGraphicsLayerModifier.this.getSpotShadowColor-0d7_KjU());
        ((q1)x00).setCompositingStrategy-aDBOjCE(SimpleGraphicsLayerModifier.this.getCompositingStrategy--NrFUSI());
    }
}

