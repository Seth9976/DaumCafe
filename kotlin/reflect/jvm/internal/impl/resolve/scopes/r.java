package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import g8.b;
import java.util.Collection;
import kotlin.jvm.internal.A;

public abstract class r {
    public static Collection getContributedDescriptors$default(s s0, i i0, l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
        }
        if((v & 1) != 0) {
            i0 = i.ALL;
        }
        if((v & 2) != 0) {
            l0 = o.Companion.getALL_NAME_FILTER();
        }
        return s0.getContributedDescriptors(i0, l0);
    }

    public static void recordLookup(s s0, kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        s0.getContributedFunctions(i0, b0);
    }
}

