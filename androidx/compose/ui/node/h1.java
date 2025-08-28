package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class h1 {
    public final int[] a;

    public h1(int[] arr_v) {
        super();
        this.a = arr_v;
    }

    public static final void addDiagonalToStack-impl(int[] arr_v, B b0) {
        if(h1.getEndY-impl(arr_v) - h1.getStartY-impl(arr_v) != h1.getEndX-impl(arr_v) - h1.getStartX-impl(arr_v)) {
            if(h1.getReverse-impl(arr_v)) {
                b0.pushDiagonal(h1.getStartX-impl(arr_v), h1.getStartY-impl(arr_v), h1.getDiagonalSize-impl(arr_v));
                return;
            }
            if(h1.getEndY-impl(arr_v) - h1.getStartY-impl(arr_v) > h1.getEndX-impl(arr_v) - h1.getStartX-impl(arr_v)) {
                b0.pushDiagonal(h1.getStartX-impl(arr_v), h1.getStartY-impl(arr_v) + 1, h1.getDiagonalSize-impl(arr_v));
                return;
            }
            b0.pushDiagonal(h1.getStartX-impl(arr_v) + 1, h1.getStartY-impl(arr_v), h1.getDiagonalSize-impl(arr_v));
            return;
        }
        b0.pushDiagonal(h1.getStartX-impl(arr_v), h1.getStartY-impl(arr_v), h1.getEndX-impl(arr_v) - h1.getStartX-impl(arr_v));
    }

    public static final h1 box-impl(int[] arr_v) {
        return new h1(arr_v);
    }

    public static int[] constructor-impl(int[] arr_v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return h1.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(int[] arr_v, Object object0) {
        return object0 instanceof h1 ? A.areEqual(arr_v, ((h1)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(int[] arr_v, int[] arr_v1) {
        return A.areEqual(arr_v, arr_v1);
    }

    public final int[] getData() {
        return this.a;
    }

    public static final int getDiagonalSize-impl(int[] arr_v) {
        return Math.min(h1.getEndX-impl(arr_v) - h1.getStartX-impl(arr_v), h1.getEndY-impl(arr_v) - h1.getStartY-impl(arr_v));
    }

    public static final int getEndX-impl(int[] arr_v) {
        return arr_v[2];
    }

    public static final int getEndY-impl(int[] arr_v) {
        return arr_v[3];
    }

    public static final boolean getReverse-impl(int[] arr_v) {
        return arr_v[4] != 0;
    }

    public static final int getStartX-impl(int[] arr_v) {
        return arr_v[0];
    }

    public static final int getStartY-impl(int[] arr_v) {
        return arr_v[1];
    }

    @Override
    public int hashCode() {
        return h1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int[] arr_v) {
        return Arrays.hashCode(arr_v);
    }

    @Override
    public String toString() {
        return h1.toString-impl(this.a);
    }

    public static String toString-impl(int[] arr_v) {
        return "Snake(" + h1.getStartX-impl(arr_v) + ',' + h1.getStartY-impl(arr_v) + ',' + h1.getEndX-impl(arr_v) + ',' + h1.getEndY-impl(arr_v) + ',' + h1.getReverse-impl(arr_v) + ')';
    }

    public final int[] unbox-impl() {
        return this.a;
    }
}

