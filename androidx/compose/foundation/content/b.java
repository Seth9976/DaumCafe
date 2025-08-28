package androidx.compose.foundation.content;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b {
    public static final int $stable;
    public static final a Companion;
    public final String a;
    public static final b b;
    public static final b c;
    public static final b d;
    public static final b e;
    public static final b f;

    static {
        b.Companion = new a(null);
        b.b = new b("text/*");
        b.c = new b("text/plain");
        b.d = new b("text/html");
        b.e = new b("image/*");
        b.f = new b("*/*");
    }

    public b(String s) {
        super();
        this.a = s;
    }

    public static final b access$getAll$cp() {
        return b.f;
    }

    public static final b access$getHtmlText$cp() {
        return b.d;
    }

    public static final b access$getImage$cp() {
        return b.e;
    }

    public static final b access$getPlainText$cp() {
        return b.c;
    }

    public static final b access$getText$cp() {
        return b.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? A.areEqual(this.a, ((b)object0).a) : false;
    }

    public final String getRepresentation() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("MediaType(representation=\'"), this.a, "\')");
    }
}

