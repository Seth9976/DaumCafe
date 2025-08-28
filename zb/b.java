package Zb;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.image.l;

public final class b implements a {
    public static final int $stable;
    public final String a;

    public b(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        return this.a;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        return A.areEqual(this.a, s);
    }

    @Override  // Zb.a
    public boolean isDaumImagePattern() {
        return false;
    }

    @Override  // Zb.a
    public boolean isOriginalImage() {
        return false;
    }
}

