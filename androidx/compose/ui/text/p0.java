package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class p0 extends n0 {
    public static final int $stable;
    public final String a;

    public p0(String s) {
        super(null);
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p0 ? A.areEqual(this.a, ((p0)object0).a) : false;
    }

    public final String getVerbatim() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.a, ')');
    }
}

