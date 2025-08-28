package qd;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class c {
    public static final int $stable;
    public final String a;

    public c(String s) {
        A.checkNotNullParameter(s, "postId");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final c copy(String s) {
        A.checkNotNullParameter(s, "postId");
        return new c(s);
    }

    public static c copy$default(c c0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = c0.a;
        }
        return c0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    public final String getPostId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("OtablePostDeletedEvent(postId="), this.a, ")");
    }
}

