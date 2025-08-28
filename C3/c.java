package c3;

import androidx.compose.animation.j0;

public final class c {
    public final String a;

    public c(String s) {
        super();
        if(s == null) {
            throw new NullPointerException("name is null");
        }
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? this.a.equals(((c)object0).a) : false;
    }

    public String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public static c of(String s) {
        return new c(s);
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

