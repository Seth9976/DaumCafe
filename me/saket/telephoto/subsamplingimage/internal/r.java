package me.saket.telephoto.subsamplingimage.internal;

import android.content.Context;
import kotlin.jvm.internal.A;
import me.saket.telephoto.subsamplingimage.e;
import me.saket.telephoto.subsamplingimage.m;

public final class r {
    public static final int $stable = 8;
    public final Context a;
    public final m b;
    public final e c;
    public final p d;

    public r(Context context0, m m0, e e0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(m0, "imageSource");
        A.checkNotNullParameter(e0, "imageOptions");
        A.checkNotNullParameter(p0, "exif");
        super();
        this.a = context0;
        this.b = m0;
        this.c = e0;
        this.d = p0;
    }

    public final Context getContext() {
        return this.a;
    }

    public final p getExif() {
        return this.d;
    }

    public final e getImageOptions() {
        return this.c;
    }

    public final m getImageSource() {
        return this.b;
    }
}

