package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class IntrinsicKt {
    // 去混淆评级： 低(20)
    public static final w height(w w0, IntrinsicSize intrinsicSize0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new IntrinsicHeightElement(intrinsicSize0, true, new l(intrinsicSize0) {
            final IntrinsicSize $intrinsicSize$inlined;

            {
                this.$intrinsicSize$inlined = intrinsicSize0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("height");
                n00.getProperties().set("intrinsicSize", this.$intrinsicSize$inlined);
            }
        })) : w0.then(new IntrinsicHeightElement(intrinsicSize0, true, InspectableValueKt.getNoInspectorInfo()));
    }

    // 去混淆评级： 低(20)
    public static final w requiredHeight(w w0, IntrinsicSize intrinsicSize0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new IntrinsicHeightElement(intrinsicSize0, false, new l(intrinsicSize0) {
            final IntrinsicSize $intrinsicSize$inlined;

            {
                this.$intrinsicSize$inlined = intrinsicSize0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredHeight");
                n00.getProperties().set("intrinsicSize", this.$intrinsicSize$inlined);
            }
        })) : w0.then(new IntrinsicHeightElement(intrinsicSize0, false, InspectableValueKt.getNoInspectorInfo()));
    }

    // 去混淆评级： 低(20)
    public static final w requiredWidth(w w0, IntrinsicSize intrinsicSize0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new IntrinsicWidthElement(intrinsicSize0, false, new l(intrinsicSize0) {
            final IntrinsicSize $intrinsicSize$inlined;

            {
                this.$intrinsicSize$inlined = intrinsicSize0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("requiredWidth");
                n00.getProperties().set("intrinsicSize", this.$intrinsicSize$inlined);
            }
        })) : w0.then(new IntrinsicWidthElement(intrinsicSize0, false, InspectableValueKt.getNoInspectorInfo()));
    }

    // 去混淆评级： 低(20)
    public static final w width(w w0, IntrinsicSize intrinsicSize0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new IntrinsicWidthElement(intrinsicSize0, true, new l(intrinsicSize0) {
            final IntrinsicSize $intrinsicSize$inlined;

            {
                this.$intrinsicSize$inlined = intrinsicSize0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("width");
                n00.getProperties().set("intrinsicSize", this.$intrinsicSize$inlined);
            }
        })) : w0.then(new IntrinsicWidthElement(intrinsicSize0, true, InspectableValueKt.getNoInspectorInfo()));
    }
}

