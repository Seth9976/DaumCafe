package q8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;

public abstract class a implements Comparable {
    public a() {
        super();
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((a)object0));
    }

    public int compareTo(a a0) {
        A.checkNotNullParameter(a0, "other");
        int v = this.getDeprecationLevel().compareTo(a0.getDeprecationLevel());
        return v != 0 || this.getPropagatesToOverrides() || !a0.getPropagatesToOverrides() ? v : 1;
    }

    public abstract DeprecationLevelValue getDeprecationLevel();

    public abstract boolean getPropagatesToOverrides();
}

