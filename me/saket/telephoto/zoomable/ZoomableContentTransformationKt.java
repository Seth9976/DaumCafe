package me.saket.telephoto.zoomable;

import O.i;
import U7.l;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class ZoomableContentTransformationKt {
    public static final w applyTransformation(w w0, o o0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(o0, "transformation");
        return w0.graphicsLayer(w0, new l(o0) {
            final o $transformation;

            {
                this.$transformation = o0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                A.checkNotNullParameter(x00, "$this$graphicsLayer");
                ((q1)x00).setScaleX(U0.getScaleX-impl(this.$transformation.getScale-_hLwfpc()));
                ((q1)x00).setScaleY(U0.getScaleY-impl(this.$transformation.getScale-_hLwfpc()));
                ((q1)x00).setRotationZ(this.$transformation.getRotationZ());
                ((q1)x00).setTranslationX(i.getX-impl(this.$transformation.getOffset-F1C5BW0()));
                ((q1)x00).setTranslationY(i.getY-impl(this.$transformation.getOffset-F1C5BW0()));
                ((q1)x00).setTransformOrigin-__ExYCQ(this.$transformation.getTransformOrigin-SzJe1aQ());
            }
        });
    }
}

