package kotlinx.serialization.descriptors;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;

public abstract class z {
    public z(s s0) {
        super();
    }

    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }

    @Override
    public String toString() {
        String s = G.getOrCreateKotlinClass(this.getClass()).getSimpleName();
        A.checkNotNull(s);
        return s;
    }
}

