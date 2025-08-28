package kotlinx.serialization.modules;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import kotlinx.serialization.a;
import kotlinx.serialization.b;

public abstract class f {
    public f(s s0) {
        super();
    }

    public abstract void dumpTo(h arg1);

    @kotlin.f
    public final b getContextual(d d0) {
        A.checkNotNullParameter(d0, "kclass");
        return this.getContextual(d0, h0.emptyList());
    }

    public abstract b getContextual(d arg1, List arg2);

    public static b getContextual$default(f f0, d d0, List list0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        return f0.getContextual(d0, list0);
    }

    public abstract a getPolymorphic(d arg1, String arg2);

    public abstract kotlinx.serialization.h getPolymorphic(d arg1, Object arg2);
}

