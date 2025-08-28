package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.colorspace.i;
import androidx.compose.ui.graphics.colorspace.k;
import androidx.compose.ui.graphics.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/i;", "colorSpace", "Landroidx/compose/animation/core/F0;", "Landroidx/compose/ui/graphics/b0;", "Landroidx/compose/animation/core/l;", "invoke", "(Landroidx/compose/ui/graphics/colorspace/i;)Landroidx/compose/animation/core/F0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ColorVectorConverterKt.ColorToVector.1 extends Lambda implements l {
    public static final ColorVectorConverterKt.ColorToVector.1 INSTANCE;

    static {
        ColorVectorConverterKt.ColorToVector.1.INSTANCE = new ColorVectorConverterKt.ColorToVector.1();
    }

    public ColorVectorConverterKt.ColorToVector.1() {
        super(1);
    }

    public final F0 invoke(i i0) {
        androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.2 colorVectorConverterKt$ColorToVector$1$20 = new l() {
            final i $colorSpace;

            {
                this.$colorSpace = i0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return b0.box-impl(this.invoke-vNxB06k(((androidx.compose.animation.core.l)object0)));
            }

            public final long invoke-vNxB06k(androidx.compose.animation.core.l l0) {
                float f = l0.getV2();
                float f1 = 0.0f;
                if(f < 0.0f) {
                    f = 0.0f;
                }
                float f2 = 1.0f;
                if(f > 1.0f) {
                    f = 1.0f;
                }
                float f3 = l0.getV3();
                float f4 = -0.5f;
                if(f3 < -0.5f) {
                    f3 = -0.5f;
                }
                float f5 = 0.5f;
                if(f3 > 0.5f) {
                    f3 = 0.5f;
                }
                float f6 = l0.getV4();
                if(f6 >= -0.5f) {
                    f4 = f6;
                }
                if(f4 <= 0.5f) {
                    f5 = f4;
                }
                float f7 = l0.getV1();
                if(f7 >= 0.0f) {
                    f1 = f7;
                }
                if(f1 <= 1.0f) {
                    f2 = f1;
                }
                return b0.convert-vNxB06k(e0.Color(f, f3, f5, f2, k.INSTANCE.getOklab()), this.$colorSpace);
            }
        };
        return H0.TwoWayConverter(androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1.INSTANCE, colorVectorConverterKt$ColorToVector$1$20);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/b0;", "color", "Landroidx/compose/animation/core/l;", "invoke-8_81llA", "(J)Landroidx/compose/animation/core/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1 extends Lambda implements l {
            public static final androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1 INSTANCE;

            static {
                androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1.INSTANCE = new androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1();
            }

            public androidx.compose.animation.ColorVectorConverterKt.ColorToVector.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-8_81llA(((b0)object0).unbox-impl());
            }

            public final androidx.compose.animation.core.l invoke-8_81llA(long v) {
                long v1 = b0.convert-vNxB06k(v, k.INSTANCE.getOklab());
                return new androidx.compose.animation.core.l(b0.getAlpha-impl(v1), b0.getRed-impl(v1), b0.getGreen-impl(v1), b0.getBlue-impl(v1));
            }
        }

    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }
}

