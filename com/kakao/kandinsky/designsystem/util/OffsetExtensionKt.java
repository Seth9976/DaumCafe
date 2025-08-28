package com.kakao.kandinsky.designsystem.util;

import O.i;
import O.j;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001A\u001C\u0010\u0005\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001A\u001C\u0010\u0007\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001A%\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00010\b*\u00020\u00002\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\t\u0010\n\u001A\u0011\u0010\u000B\u001A\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000B\u0010\f\u001A\u0014\u0010\u0010\u001A\u00020\r*\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u000E\u0010\u000F\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0011"}, d2 = {"Landroid/graphics/Matrix;", "LO/i;", "offset", "mapVector-Uv8p0NA", "(Landroid/graphics/Matrix;J)J", "mapVector", "mapOffset-Uv8p0NA", "mapOffset", "", "mapOffsets", "(Landroid/graphics/Matrix;Ljava/util/List;)Ljava/util/List;", "getTransition", "(Landroid/graphics/Matrix;)J", "", "atan2-k-4lQ0M", "(J)F", "atan2", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class OffsetExtensionKt {
    public static final float atan2-k-4lQ0M(long v) {
        return (float)Math.atan2(i.getY-impl(v), i.getX-impl(v));
    }

    public static final long getTransition(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<this>");
        float[] arr_f = new float[9];
        matrix0.getValues(arr_f);
        return j.Offset(arr_f[2], arr_f[5]);
    }

    public static final long mapOffset-Uv8p0NA(Matrix matrix0, long v) {
        A.checkNotNullParameter(matrix0, "$this$mapOffset");
        float[] arr_f = {i.getX-impl(v), i.getY-impl(v)};
        matrix0.mapPoints(arr_f);
        return j.Offset(arr_f[0], arr_f[1]);
    }

    public static final List mapOffsets(Matrix matrix0, List list0) {
        A.checkNotNullParameter(matrix0, "<this>");
        A.checkNotNullParameter(list0, "offset");
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            long v = ((i)object0).unbox-impl();
            float[] arr_f = {i.getX-impl(v), i.getY-impl(v)};
            matrix0.mapPoints(arr_f);
            list1.add(i.box-impl(j.Offset(arr_f[0], arr_f[1])));
        }
        return list1;
    }

    public static final long mapVector-Uv8p0NA(Matrix matrix0, long v) {
        A.checkNotNullParameter(matrix0, "$this$mapVector");
        float[] arr_f = {i.getX-impl(v), i.getY-impl(v)};
        matrix0.mapVectors(arr_f);
        return j.Offset(arr_f[0], arr_f[1]);
    }
}

