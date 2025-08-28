package androidx.compose.foundation.draganddrop;

import O.r;
import U7.l;
import android.graphics.Picture;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;

public final class CacheDrawScopeDragShadowCallback {
    public Picture a;

    public CacheDrawScopeDragShadowCallback() {
        super();
    }

    public final j cachePicture(CacheDrawScope cacheDrawScope0) {
        Picture picture0 = new Picture();
        this.a = picture0;
        return cacheDrawScope0.onDrawWithContent(new l(((int)r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc())), ((int)r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc()))) {
            final int $height;
            final Picture $picture;
            final int $width;

            {
                this.$picture = picture0;
                this.$width = v;
                this.$height = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((f)object0));
                return L.INSTANCE;
            }

            public final void invoke(f f0) {
                T t0 = e.Canvas(this.$picture.beginRecording(this.$width, this.$height));
                Y y0 = (Y)f0;
                LayoutDirection layoutDirection0 = y0.getLayoutDirection();
                long v = y0.getSize-NH-jbRc();
                g0.e e0 = ((b)f0.getDrawContext()).getDensity();
                LayoutDirection layoutDirection1 = ((b)f0.getDrawContext()).getLayoutDirection();
                T t1 = ((b)f0.getDrawContext()).getCanvas();
                long v1 = ((b)f0.getDrawContext()).getSize-NH-jbRc();
                GraphicsLayer graphicsLayer0 = ((b)f0.getDrawContext()).getGraphicsLayer();
                b b0 = (b)f0.getDrawContext();
                b0.setDensity(y0);
                b0.setLayoutDirection(layoutDirection0);
                b0.setCanvas(t0);
                b0.setSize-uvyYCjk(v);
                b0.setGraphicsLayer(null);
                t0.save();
                try {
                    y0.drawContent();
                }
                catch(Throwable throwable0) {
                    t0.restore();
                    b b1 = (b)f0.getDrawContext();
                    b1.setDensity(e0);
                    b1.setLayoutDirection(layoutDirection1);
                    b1.setCanvas(t1);
                    b1.setSize-uvyYCjk(v1);
                    b1.setGraphicsLayer(graphicsLayer0);
                    throw throwable0;
                }
                t0.restore();
                b b2 = (b)f0.getDrawContext();
                b2.setDensity(e0);
                b2.setLayoutDirection(layoutDirection1);
                b2.setCanvas(t1);
                b2.setSize-uvyYCjk(v1);
                b2.setGraphicsLayer(graphicsLayer0);
                this.$picture.endRecording();
                e.getNativeCanvas(((b)y0.getDrawContext()).getCanvas()).drawPicture(this.$picture);
            }
        });
    }

    public final void drawDragShadow(DrawScope drawScope0) {
        Picture picture0 = this.a;
        if(picture0 == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called.");
        }
        e.getNativeCanvas(((b)drawScope0.getDrawContext()).getCanvas()).drawPicture(picture0);
    }
}

