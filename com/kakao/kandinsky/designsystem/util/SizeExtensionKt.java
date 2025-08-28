package com.kakao.kandinsky.designsystem.util;

import O.r;
import O.s;
import W7.d;
import android.util.Size;
import g0.A;
import g0.B;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0006\u001A\u0014\u0010\u0003\u001A\u00020\u0000*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001A\u0014\u0010\u0006\u001A\u00020\u0004*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001A\u0014\u0010\n\u001A\u00020\u0007*\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u0011\u0010\u000B\u001A\u00020\u0004*\u00020\u0007¢\u0006\u0004\b\u000B\u0010\f\u001A\u0011\u0010\r\u001A\u00020\u0000*\u00020\u0007¢\u0006\u0004\b\r\u0010\f\u001A\u001C\u0010\u0012\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u000F\u001A\u00020\u000Eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001A\u001C\u0010\u0012\u001A\u00020\u0004*\u00020\u00042\u0006\u0010\u000F\u001A\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001A\u00020\u000E*\u00020\u00008F¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001C\u001A\u00020\u0019*\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u001B\"\u0015\u0010\u001E\u001A\u00020\u0019*\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\u001D\u0010\u001B\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"LO/r;", "reverse-uvyYCjk", "(J)J", "reverse", "Lg0/A;", "roundToIntSize-uvyYCjk", "roundToIntSize", "Landroid/util/Size;", "toAndroidSize-ozmzZPI", "(J)Landroid/util/Size;", "toAndroidSize", "toComposeIntSize", "(Landroid/util/Size;)J", "toComposeSize", "", "max", "correctionMax-TmRCtEA", "(JF)J", "correctionMax", "", "correctionMax-viCIZxY", "(JI)J", "getAspectRatio-uvyYCjk", "(J)F", "aspectRatio", "", "isEmpty-ozmzZPI", "(J)Z", "isEmpty", "isNotEmpty-ozmzZPI", "isNotEmpty", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SizeExtensionKt {
    public static final long correctionMax-TmRCtEA(long v, float f) {
        if(f <= r.getWidth-impl(v) || f <= r.getHeight-impl(v)) {
            return r.getWidth-impl(v) > r.getHeight-impl(v) ? s.Size(f, r.getHeight-impl(v) * f / r.getWidth-impl(v)) : s.Size(r.getWidth-impl(v) * f / r.getHeight-impl(v), f);
        }
        return v;
    }

    public static final long correctionMax-viCIZxY(long v, int v1) {
        return SizeExtensionKt.roundToIntSize-uvyYCjk(SizeExtensionKt.correctionMax-TmRCtEA(B.toSize-ozmzZPI(v), ((float)v1)));
    }

    public static final float getAspectRatio-uvyYCjk(long v) {
        return r.getWidth-impl(v) / r.getHeight-impl(v);
    }

    public static final boolean isEmpty-ozmzZPI(long v) {
        return A.getWidth-impl(v) <= 0 || A.getHeight-impl(v) <= 0;
    }

    public static final boolean isNotEmpty-ozmzZPI(long v) {
        return A.getWidth-impl(v) > 0 || A.getHeight-impl(v) > 0;
    }

    public static final long reverse-uvyYCjk(long v) {
        return s.Size(r.getHeight-impl(v), r.getWidth-impl(v));
    }

    public static final long roundToIntSize-uvyYCjk(long v) {
        return B.IntSize(d.roundToInt(r.getWidth-impl(v)), d.roundToInt(r.getHeight-impl(v)));
    }

    public static final Size toAndroidSize-ozmzZPI(long v) {
        return new Size(A.getWidth-impl(v), A.getHeight-impl(v));
    }

    public static final long toComposeIntSize(Size size0) {
        kotlin.jvm.internal.A.checkNotNullParameter(size0, "<this>");
        return B.IntSize(size0.getWidth(), size0.getHeight());
    }

    public static final long toComposeSize(Size size0) {
        kotlin.jvm.internal.A.checkNotNullParameter(size0, "<this>");
        return s.Size(size0.getWidth(), size0.getHeight());
    }
}

