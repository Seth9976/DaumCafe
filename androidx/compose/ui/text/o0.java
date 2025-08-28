package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class o0 {
    public static final int $stable;
    public final String a;

    public o0(String s) {
        super();
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o0 ? A.areEqual(this.a, ((o0)object0).a) : false;
    }

    public final String getUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("UrlAnnotation(url="), this.a, ')');
    }
}

