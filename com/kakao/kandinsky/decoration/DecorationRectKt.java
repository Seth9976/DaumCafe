package com.kakao.kandinsky.decoration;

import O.i;
import O.j;
import O.r;
import O.s;
import android.graphics.Matrix;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.utils.NumberExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001A0\u0010\n\u001A\u00020\u00072\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u0013\u0010\u000B\u001A\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u000B\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\r"}, d2 = {"LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "LO/i;", "transitionOffset", "scaleAndRotateOffset", "Lcom/kakao/kandinsky/decoration/DecorationRect;", "calculateDecorationRect-XBZSM3c", "(JLandroid/graphics/Matrix;JJ)Lcom/kakao/kandinsky/decoration/DecorationRect;", "calculateDecorationRect", "getFlipMatrix", "(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;", "decoration_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DecorationRectKt {
    public static final DecorationRect calculateDecorationRect-XBZSM3c(long v, Matrix matrix0, long v1, long v2) {
        A.checkNotNullParameter(matrix0, "matrix");
        float f = 1.0f;
        if(r.isEmpty-impl(v)) {
            return new DecorationRect(v1, 1.0f, 0.0f, j.Offset(1.0f, 1.0f), i.Companion.getZero-F1C5BW0(), null);
        }
        long v3 = r.div-7Ah8Wj8(v, 2.0f);
        long v4 = j.Offset(r.getWidth-impl(v3), r.getHeight-impl(v3));
        long v5 = i.plus-MK-Hz9U(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, v4), v2);
        float f1 = i.getDistance-impl(v5);
        double f2 = (double)OffsetExtensionKt.atan2-k-4lQ0M(v4);
        long v6 = s.Size(Math.abs(((float)Math.cos(f2)) * (f1 * 2.0f)), Math.abs(f1 * 2.0f * ((float)Math.sin(f2))));
        float f3 = NumberExtensionKt.toDegrees(OffsetExtensionKt.atan2-k-4lQ0M(v5) - OffsetExtensionKt.atan2-k-4lQ0M(OffsetExtensionKt.mapVector-Uv8p0NA(DecorationRectKt.getFlipMatrix(matrix0), v4)));
        Transform transform0 = MatrixTransformKt.getTransform(matrix0);
        float f4 = Float.compare(transform0.getScaleX(), 0.0f) >= 0 ? 1.0f : -1.0f;
        if(transform0.getScaleY() < 0.0f) {
            f = -1.0f;
        }
        return new DecorationRect(i.plus-MK-Hz9U(OffsetExtensionKt.getTransition(matrix0), v1), r.getWidth-impl(v6) / r.getWidth-impl(v), f3, j.Offset(f4, f), v5, null);
    }

    private static final Matrix getFlipMatrix(Matrix matrix0) {
        Matrix matrix1 = new Matrix();
        Transform transform0 = MatrixTransformKt.getTransform(matrix0);
        float f = 1.0f;
        float f1 = Float.compare(transform0.getScaleX(), 0.0f) >= 0 ? 1.0f : -1.0f;
        if(transform0.getScaleY() < 0.0f) {
            f = -1.0f;
        }
        matrix1.postScale(f1, f);
        return matrix1;
    }
}

