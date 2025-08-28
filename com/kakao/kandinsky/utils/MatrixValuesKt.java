package com.kakao.kandinsky.utils;

import D8.a;
import D8.e;
import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0011\u0010\u0002\u001A\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/graphics/Matrix;", "Lcom/kakao/kandinsky/utils/MatrixValues;", "getMatrixValues", "(Landroid/graphics/Matrix;)LD8/e;", "utils_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MatrixValuesKt {
    public static final e getMatrixValues(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<this>");
        float[] arr_f = new float[9];
        matrix0.getValues(arr_f);
        return MatrixValues.constructor-impl(a.toPersistentList(b0.toList(arr_f)));
    }
}

