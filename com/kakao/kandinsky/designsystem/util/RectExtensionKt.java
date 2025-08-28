package com.kakao.kandinsky.designsystem.util;

import O.l;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.compose.ui.graphics.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0019\u0010\u0003\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001A)\u0010\n\u001A\u00020\t*\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u00012\u0006\u0010\u0006\u001A\u00020\u00012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u000B\u001A9\u0010\u0011\u001A\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\f2\b\b\u0002\u0010\u000F\u001A\u00020\f2\b\b\u0002\u0010\u0010\u001A\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012\u001A%\u0010\u0015\u001A\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0013\u001A\u00020\f2\b\b\u0002\u0010\u0014\u001A\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016\u001A\u0011\u0010\u0018\u001A\u00020\u0001*\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001A"}, d2 = {"Landroid/graphics/Matrix;", "LO/l;", "rect", "mapRect", "(Landroid/graphics/Matrix;LO/l;)LO/l;", "src", "dst", "Landroid/graphics/Matrix$ScaleToFit;", "stf", "", "setRectToRect", "(Landroid/graphics/Matrix;LO/l;LO/l;Landroid/graphics/Matrix$ScaleToFit;)Z", "", "left", "top", "right", "bottom", "add", "(LO/l;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)LO/l;", "horizontal", "vertical", "inflate", "(LO/l;Ljava/lang/Number;Ljava/lang/Number;)LO/l;", "Landroid/graphics/RectF;", "toComposeRect", "(Landroid/graphics/RectF;)LO/l;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class RectExtensionKt {
    public static final l add(l l0, Number number0, Number number1, Number number2, Number number3) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(number0, "left");
        A.checkNotNullParameter(number1, "top");
        A.checkNotNullParameter(number2, "right");
        A.checkNotNullParameter(number3, "bottom");
        return new l(number0.floatValue() + l0.getLeft(), number1.floatValue() + l0.getTop(), number2.floatValue() + l0.getRight(), number3.floatValue() + l0.getBottom());
    }

    public static l add$default(l l0, Number number0, Number number1, Number number2, Number number3, int v, Object object0) {
        if((v & 1) != 0) {
            number0 = 0;
        }
        if((v & 2) != 0) {
            number1 = 0;
        }
        if((v & 4) != 0) {
            number2 = 0;
        }
        if((v & 8) != 0) {
            number3 = 0;
        }
        return RectExtensionKt.add(l0, number0, number1, number2, number3);
    }

    public static final l inflate(l l0, Number number0, Number number1) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(number0, "horizontal");
        A.checkNotNullParameter(number1, "vertical");
        return new l(l0.getLeft() - number0.floatValue(), l0.getTop() - number1.floatValue(), number0.floatValue() + l0.getRight(), number1.floatValue() + l0.getBottom());
    }

    public static l inflate$default(l l0, Number number0, Number number1, int v, Object object0) {
        if((v & 1) != 0) {
            number0 = 0;
        }
        if((v & 2) != 0) {
            number1 = 0;
        }
        return RectExtensionKt.inflate(l0, number0, number1);
    }

    public static final l mapRect(Matrix matrix0, l l0) {
        A.checkNotNullParameter(matrix0, "<this>");
        A.checkNotNullParameter(l0, "rect");
        RectF rectF0 = k1.toAndroidRectF(l0);
        matrix0.mapRect(rectF0);
        return RectExtensionKt.toComposeRect(rectF0);
    }

    public static final boolean setRectToRect(Matrix matrix0, l l0, l l1, Matrix.ScaleToFit matrix$ScaleToFit0) {
        A.checkNotNullParameter(matrix0, "<this>");
        A.checkNotNullParameter(l0, "src");
        A.checkNotNullParameter(l1, "dst");
        A.checkNotNullParameter(matrix$ScaleToFit0, "stf");
        return matrix0.setRectToRect(k1.toAndroidRectF(l0), k1.toAndroidRectF(l1), matrix$ScaleToFit0);
    }

    public static final l toComposeRect(RectF rectF0) {
        A.checkNotNullParameter(rectF0, "<this>");
        return new l(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
    }
}

