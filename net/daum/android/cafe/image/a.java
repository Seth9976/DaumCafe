package net.daum.android.cafe.image;

import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public final String a;

    public a(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    public final Zb.a create() {
        return ImageType.Companion.getType(this.a).create(this.a);
    }
}

