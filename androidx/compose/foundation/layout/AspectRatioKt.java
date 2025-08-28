package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class AspectRatioKt {
    // 去混淆评级： 低(20)
    public static final w aspectRatio(w w0, float f, boolean z) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new AspectRatioElement(f, z, new l(f, z) {
            final boolean $matchHeightConstraintsFirst$inlined;
            final float $ratio$inlined;

            {
                this.$ratio$inlined = f;
                this.$matchHeightConstraintsFirst$inlined = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("aspectRatio");
                n00.getProperties().set("ratio", this.$ratio$inlined);
                n00.getProperties().set("matchHeightConstraintsFirst", Boolean.valueOf(this.$matchHeightConstraintsFirst$inlined));
            }
        })) : w0.then(new AspectRatioElement(f, z, InspectableValueKt.getNoInspectorInfo()));
    }

    public static w aspectRatio$default(w w0, float f, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return AspectRatioKt.aspectRatio(w0, f, z);
    }
}

