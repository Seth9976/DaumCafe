package com.kakao.kandinsky.utils;

import U7.l;
import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u0011\u0010\u0001\u001A\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001A\u0011\u0010\u0003\u001A\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001A-\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00002\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/graphics/Matrix;", "copy", "(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;", "invert", "matrix", "Lkotlin/Function1;", "Lkotlin/L;", "builder", "buildMatrix", "(Landroid/graphics/Matrix;LU7/l;)Landroid/graphics/Matrix;", "utils_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MatrixExtensionKt {
    public static final Matrix buildMatrix(Matrix matrix0, l l0) {
        Matrix matrix1;
        A.checkNotNullParameter(l0, "builder");
        if(matrix0 == null) {
            matrix1 = new Matrix();
        }
        else {
            matrix1 = MatrixExtensionKt.copy(matrix0);
            if(matrix1 == null) {
                matrix1 = new Matrix();
            }
        }
        l0.invoke(matrix1);
        return matrix1;
    }

    public static Matrix buildMatrix$default(Matrix matrix0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            matrix0 = null;
        }
        return MatrixExtensionKt.buildMatrix(matrix0, l0);
    }

    public static final Matrix copy(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<this>");
        return new Matrix(matrix0);
    }

    public static final Matrix invert(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<this>");
        Matrix matrix1 = new Matrix();
        matrix0.invert(matrix1);
        return matrix1;
    }
}

