package u1;

import kotlin.jvm.internal.A;

public final class c {
    public final String a;

    public c(String s) {
        A.checkNotNullParameter(s, "identifier");
        super();
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    public final String getIdentifier() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return String.valueOf(this.a);
    }
}

