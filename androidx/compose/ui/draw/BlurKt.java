package androidx.compose.ui.draw;

import U7.l;
import androidx.compose.ui.graphics.G1;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.o1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;

public abstract class BlurKt {
    public static final w blur-1fqS-gw(w w0, float f, float f1, w1 w10) {
        if(w10 != null) {
            return w0.graphicsLayer(w0, new l(f, f1, G1.Companion.getClamp-3opZhB0(), w10, true) {
                final boolean $clip;
                final w1 $edgeTreatment;
                final float $radiusX;
                final float $radiusY;
                final int $tileMode;

                {
                    this.$radiusX = f;
                    this.$radiusY = f1;
                    this.$tileMode = v;
                    this.$edgeTreatment = w10;
                    this.$clip = z;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((x0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(x0 x00) {
                    float f = ((q1)x00).toPx-0680j_4(this.$radiusX);
                    float f1 = ((q1)x00).toPx-0680j_4(this.$radiusY);
                    ((q1)x00).setRenderEffect((f <= 0.0f || f1 <= 0.0f ? null : o1.BlurEffect-3YTHUZs(f, f1, this.$tileMode)));
                    ((q1)x00).setShape((this.$edgeTreatment == null ? m1.getRectangleShape() : this.$edgeTreatment));
                    ((q1)x00).setClip(this.$clip);
                }
            });
        }
        return j.compareTo-0680j_4(f, 0.0f) <= 0 || j.compareTo-0680j_4(f1, 0.0f) <= 0 ? w0 : w0.graphicsLayer(w0, new l(f, f1, G1.Companion.getDecal-3opZhB0(), null, false) {
            final boolean $clip;
            final w1 $edgeTreatment;
            final float $radiusX;
            final float $radiusY;
            final int $tileMode;

            {
                this.$radiusX = f;
                this.$radiusY = f1;
                this.$tileMode = v;
                this.$edgeTreatment = w10;
                this.$clip = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                float f = ((q1)x00).toPx-0680j_4(this.$radiusX);
                float f1 = ((q1)x00).toPx-0680j_4(this.$radiusY);
                ((q1)x00).setRenderEffect((f <= 0.0f || f1 <= 0.0f ? null : o1.BlurEffect-3YTHUZs(f, f1, this.$tileMode)));
                ((q1)x00).setShape((this.$edgeTreatment == null ? m1.getRectangleShape() : this.$edgeTreatment));
                ((q1)x00).setClip(this.$clip);
            }
        });
    }

    public static w blur-1fqS-gw$default(w w0, float f, float f1, c c0, int v, Object object0) {
        if((v & 4) != 0) {
            c0 = c.box-impl(c.Companion.getRectangle---Goahg());
        }
        return BlurKt.blur-1fqS-gw(w0, f, f1, c0.unbox-impl());
    }

    public static final w blur-F8QBwvs(w w0, float f, w1 w10) {
        return BlurKt.blur-1fqS-gw(w0, f, f, w10);
    }

    public static w blur-F8QBwvs$default(w w0, float f, c c0, int v, Object object0) {
        if((v & 2) != 0) {
            c0 = c.box-impl(c.Companion.getRectangle---Goahg());
        }
        return BlurKt.blur-F8QBwvs(w0, f, c0.unbox-impl());
    }
}

