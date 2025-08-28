package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class l {
    public static final S a;

    static {
        l.a = new S("KotlinTypeRefiner");
    }

    public static final S getREFINER_CAPABILITY() {
        return l.a;
    }

    public static final List refineTypes(k k0, Iterable iterable0) {
        A.checkNotNullParameter(k0, "<this>");
        A.checkNotNullParameter(iterable0, "types");
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(k0.refineType(((L)object0)));
        }
        return list0;
    }
}

