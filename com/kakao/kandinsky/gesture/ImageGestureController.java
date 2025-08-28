package com.kakao.kandinsky.gesture;

import O.i;
import O.j;
import O.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0016\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u001F\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ(\u0010\u0015\u001A\u00020\u00072\u0006\u0010\u0010\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u0004ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0011\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00042\u0006\u0010\u0018\u001A\u00020\r¢\u0006\u0004\b\u0019\u0010\u001AJ8\u0010\u001F\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u001B\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u00042\u0006\u0010\u001C\u001A\u00020\rø\u0001\u0001¢\u0006\u0004\b\u001D\u0010\u001E\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006!"}, d2 = {"Lcom/kakao/kandinsky/gesture/ImageGestureController;", "", "<init>", "()V", "LO/l;", "from", "to", "LO/i;", "calculatorTranslationDiff-dBAh8RU", "(LO/l;LO/l;)J", "calculatorTranslationDiff", "original", "target", "", "getScaleRectToRect", "(LO/l;LO/l;)F", "moveOffset", "cropRect", "imageRect", "getMovableOffset-qto3Fdw", "(JLO/l;LO/l;)J", "getMovableOffset", "Landroid/graphics/Matrix;", "matrix", "manualScale", "fitMatrixIntoImage", "(Landroid/graphics/Matrix;LO/l;LO/l;F)Landroid/graphics/Matrix;", "pivot", "minScale", "adjustScaleIntoImage-YqVAtuI", "(Landroid/graphics/Matrix;JLO/l;LO/l;F)Landroid/graphics/Matrix;", "adjustScaleIntoImage", "Companion", "gesture_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class ImageGestureController {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/gesture/ImageGestureController$Companion;", "", "()V", "MOVE_RUBBER_BAND_RATIO", "", "gesture_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final float MOVE_RUBBER_BAND_RATIO = 0.166667f;

    static {
        ImageGestureController.Companion = new Companion(null);
    }

    public ImageGestureController() {
        super();
    }

    public final Matrix adjustScaleIntoImage-YqVAtuI(Matrix matrix0, long v, l l0, l l1, float f) {
        A.checkNotNullParameter(matrix0, "matrix");
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        return MatrixExtensionKt.buildMatrix(matrix0, new U7.l(v, f) {
            final float $minScale;
            final long $pivot;
            final float $scaleDelta;

            {
                this.$scaleDelta = f;
                this.$pivot = v;
                this.$minScale = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postScale(this.$scaleDelta, this.$scaleDelta, i.getX-impl(this.$pivot), i.getY-impl(this.$pivot));
                float f = Math.abs(MatrixTransformKt.getTransform(matrix0).getScaleX());
                float f1 = this.$minScale;
                if(f1 > f) {
                    matrix0.postScale(f1 / f, f1 / f, i.getX-impl(this.$pivot), i.getY-impl(this.$pivot));
                }
            }
        });
    }

    private final long calculatorTranslationDiff-dBAh8RU(l l0, l l1) {
        Pair pair0 = t.to(0.0f, 0.0f);
        Pair pair1 = t.to(0.0f, 0.0f);
        return j.Offset(Math.max(((Number)pair0.component1()).floatValue(), l0.getRight() - l1.getRight()) + Math.min(((Number)pair0.component2()).floatValue(), l0.getLeft() - l1.getLeft()), Math.max(((Number)pair1.component1()).floatValue(), l0.getBottom() - l1.getBottom()) + Math.min(((Number)pair1.component2()).floatValue(), l0.getTop() - l1.getTop()));
    }

    public final Matrix fitMatrixIntoImage(Matrix matrix0, l l0, l l1, float f) {
        A.checkNotNullParameter(matrix0, "matrix");
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        l l2 = RectExtensionKt.mapRect(MatrixExtensionKt.invert(matrix0), l0);
        l l3 = l2.translate-k-4lQ0M(i.minus-MK-Hz9U(l1.getCenter-F1C5BW0(), l2.getCenter-F1C5BW0()));
        Matrix matrix1 = this.adjustScaleIntoImage-YqVAtuI(matrix0, l3.getCenter-F1C5BW0(), l3, l1, f);
        long v = OffsetExtensionKt.mapVector-Uv8p0NA(matrix1, this.calculatorTranslationDiff-dBAh8RU(RectExtensionKt.mapRect(MatrixExtensionKt.invert(matrix1), l0), l1));
        matrix1.postTranslate(i.getX-impl(v) - l0.getLeft(), i.getY-impl(v) - l0.getTop());
        return matrix1;
    }

    public final long getMovableOffset-qto3Fdw(long v, l l0, l l1) {
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        long v1 = r.times-7Ah8Wj8(O.s.Size(l0.getWidth(), l0.getHeight()), 0.166667f);
        long v2 = this.calculatorTranslationDiff-dBAh8RU(l0, l1);
        long v3 = this.calculatorTranslationDiff-dBAh8RU(l0.translate-k-4lQ0M(i.unaryMinus-F1C5BW0(v)), l1);
        if(!i.equals-impl0(v3, i.Companion.getZero-F1C5BW0())) {
            RubberBand rubberBand0 = RubberBand.INSTANCE;
            long v4 = rubberBand0.calculateBandOffset-ywzJ3js(v2, v1);
            Float float0 = i.getX-impl(v3);
            Float float1 = null;
            if(Float.compare(float0.floatValue(), 0.0f) == 0) {
                float0 = null;
            }
            float f = float0 == null ? -i.getX-impl(v) : ((float)float0);
            Float float2 = i.getY-impl(v3);
            if(float2.floatValue() != 0.0f) {
                float1 = float2;
            }
            long v5 = rubberBand0.calculateBandOffset-ywzJ3js(j.Offset(f, (float1 == null ? -i.getY-impl(v) : ((float)float1))), v1);
            float f1 = i.getX-impl(v5) < 0.0f ? Math.max(i.getX-impl(v5), -r.getWidth-impl(v1)) : Math.min(i.getX-impl(v5), r.getWidth-impl(v1));
            float f2 = i.getY-impl(v5);
            float f3 = r.getHeight-impl(v1);
            return Float.compare(i.getY-impl(v5), 0.0f) >= 0 ? i.minus-MK-Hz9U(v4, j.Offset(f1, Math.min(f2, f3))) : i.minus-MK-Hz9U(v4, j.Offset(f1, Math.max(f2, -f3)));
        }
        return v;
    }

    private final float getScaleRectToRect(l l0, l l1) {
        float f = Math.max(Math.max(l1.getWidth() / (l1.getWidth() - (l0.getLeft() - l1.getLeft()) * 2.0f), l1.getWidth() / (l1.getWidth() - (l1.getRight() - l0.getRight()) * 2.0f)), Math.max(l1.getHeight() / (l1.getHeight() - (l0.getTop() - l1.getTop()) * 2.0f), l1.getHeight() / (l1.getHeight() - 2.0f * (l1.getBottom() - l0.getBottom()))));
        return f < 0.0f ? 1.0f : f;
    }
}

