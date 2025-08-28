package com.kakao.kandinsky.decoration;

import O.i;
import O.l;
import O.s;
import android.graphics.Matrix;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001A\u00020\u00042\b\u0010\u0003\u001A\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\"\u0010\f\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00028\u00002\u0006\u0010\t\u001A\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000BJ*\u0010\u0013\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00028\u00002\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000FH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u001A\u0010\u0017\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J4\u0010 \u001A\u00020\u001D2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u000F2\b\b\u0002\u0010\u001C\u001A\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001E\u0010\u001F\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006!"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "T", "", "decoration", "Lkotlin/L;", "onTap", "(Ljava/lang/Object;)V", "onPress", "LO/i;", "offset", "onDrag-Uv8p0NA", "(Ljava/lang/Object;J)V", "onDrag", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "onScaleAndRotate-12SF9DM", "(Ljava/lang/Object;JLandroid/graphics/Matrix;)V", "onScaleAndRotate", "onDelete", "onClickEmptyArea-k-4lQ0M", "(J)V", "onClickEmptyArea", "onOutOfImage", "LO/l;", "cropRect", "decorationMatrix", "draggingOffset", "", "isInDisplayRect-v05aCt0", "(JLO/l;Landroid/graphics/Matrix;J)Z", "isInDisplayRect", "decoration_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface DecorationControllerInterface {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static boolean isInDisplayRect-v05aCt0(DecorationControllerInterface decorationControllerInterface0, long v, l l0, Matrix matrix0, long v1) {
            A.checkNotNullParameter(l0, "cropRect");
            A.checkNotNullParameter(matrix0, "decorationMatrix");
            return RectExtensionKt.mapRect(MatrixExtensionKt.buildMatrix(matrix0, new DecorationControllerInterface.isInDisplayRect.matrix.1(v1)), s.toRect-uvyYCjk(v).translate-k-4lQ0M(i.unaryMinus-F1C5BW0(s.getCenter-uvyYCjk(v)))).overlaps(l0);
        }

        public static boolean isInDisplayRect-v05aCt0$default(DecorationControllerInterface decorationControllerInterface0, long v, l l0, Matrix matrix0, long v1, int v2, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isInDisplayRect-v05aCt0");
            }
            if((v2 & 8) != 0) {
                v1 = i.Companion.getZero-F1C5BW0();
            }
            return decorationControllerInterface0.isInDisplayRect-v05aCt0(v, l0, matrix0, v1);
        }

        public static void onClickEmptyArea-k-4lQ0M(DecorationControllerInterface decorationControllerInterface0, long v) {
        }

        public static void onDelete(DecorationControllerInterface decorationControllerInterface0, Object object0) {
        }

        public static void onDrag-Uv8p0NA(DecorationControllerInterface decorationControllerInterface0, Object object0, long v) {
        }

        public static void onOutOfImage(DecorationControllerInterface decorationControllerInterface0, Object object0) {
        }

        public static void onPress(DecorationControllerInterface decorationControllerInterface0, Object object0) {
        }

        public static void onScaleAndRotate-12SF9DM(DecorationControllerInterface decorationControllerInterface0, Object object0, long v, Matrix matrix0) {
            A.checkNotNullParameter(matrix0, "matrix");
        }

        public static void onTap(DecorationControllerInterface decorationControllerInterface0, Object object0) {
        }
    }

    boolean isInDisplayRect-v05aCt0(long arg1, l arg2, Matrix arg3, long arg4);

    void onClickEmptyArea-k-4lQ0M(long arg1);

    void onDelete(Object arg1);

    void onDrag-Uv8p0NA(Object arg1, long arg2);

    void onOutOfImage(Object arg1);

    void onPress(Object arg1);

    void onScaleAndRotate-12SF9DM(Object arg1, long arg2, Matrix arg3);

    void onTap(Object arg1);
}

