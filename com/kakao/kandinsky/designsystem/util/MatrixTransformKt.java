package com.kakao.kandinsky.designsystem.util;

import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getTransform", "Lcom/kakao/kandinsky/designsystem/util/Transform;", "Landroid/graphics/Matrix;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MatrixTransformKt {
    public static final Transform getTransform(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<this>");
        float[] arr_f = new float[9];
        matrix0.getValues(arr_f);
        Pair pair0 = t.to(((float)arr_f[2]), ((float)arr_f[5]));
        float f = ((Number)pair0.component1()).floatValue();
        float f1 = ((Number)pair0.component2()).floatValue();
        boolean z = false;
        float f2 = arr_f[0];
        int v = 1;
        float f3 = arr_f[1];
        float f4 = arr_f[4];
        float f5 = arr_f[3];
        if(f2 * f4 - f3 * f5 < 0.0f) {
            z = true;
        }
        float f6 = ((float)Math.sqrt(((float)Math.pow(f2, 2.0)) + ((float)Math.pow(f5, 2.0)))) * ((float)(!z || f2 >= f4 ? 1 : -1));
        float f7 = (float)Math.sqrt(((float)Math.pow(f4, 2.0)) + ((float)Math.pow(f3, 2.0)));
        if(z && f2 >= f4) {
            v = -1;
        }
        return new Transform(f, f1, ((float)Math.toDegrees(((float)Math.atan2(f5 / f6, f2 / f6)))), f6, f7 * ((float)v));
    }
}

