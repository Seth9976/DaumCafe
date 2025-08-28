package androidx.compose.foundation;

import U7.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class BackgroundKt {
    // 去混淆评级： 低(20)
    public static final w background(w w0, P p0, w1 w10, float f) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new BackgroundElement(0L, p0, f, w10, new l(f, p0, w10) {
            final float $alpha$inlined;
            final P $brush$inlined;
            final w1 $shape$inlined;

            {
                this.$alpha$inlined = f;
                this.$brush$inlined = p0;
                this.$shape$inlined = w10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("background");
                n00.getProperties().set("alpha", this.$alpha$inlined);
                n00.getProperties().set("brush", this.$brush$inlined);
                n00.getProperties().set("shape", this.$shape$inlined);
            }
        }, 1, null)) : w0.then(new BackgroundElement(0L, p0, f, w10, InspectableValueKt.getNoInspectorInfo(), 1, null));
    }

    public static w background$default(w w0, P p0, w1 w10, float f, int v, Object object0) {
        if((v & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        if((v & 4) != 0) {
            f = 1.0f;
        }
        return BackgroundKt.background(w0, p0, w10, f);
    }

    // 去混淆评级： 低(20)
    public static final w background-bw27NRU(w w0, long v, w1 w10) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new BackgroundElement(v, null, 1.0f, w10, new l(v, w10) {
            final long $color$inlined;
            final w1 $shape$inlined;

            {
                this.$color$inlined = v;
                this.$shape$inlined = w10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("background");
                n00.setValue(b0.box-impl(this.$color$inlined));
                n00.getProperties().set("color", b0.box-impl(this.$color$inlined));
                n00.getProperties().set("shape", this.$shape$inlined);
            }
        }, 2, null)) : w0.then(new BackgroundElement(v, null, 1.0f, w10, InspectableValueKt.getNoInspectorInfo(), 2, null));
    }

    public static w background-bw27NRU$default(w w0, long v, w1 w10, int v1, Object object0) {
        if((v1 & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        return BackgroundKt.background-bw27NRU(w0, v, w10);
    }
}

