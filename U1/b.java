package u1;

import kotlin.jvm.internal.A;

public final class b {
    public final String a;

    public b(String s) {
        A.checkNotNullParameter(s, "signals");
        super();
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? A.areEqual(this.a, ((b)object0).a) : false;
    }

    public final String getSignals() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "AdSelectionSignals: " + this.a;
    }
}

