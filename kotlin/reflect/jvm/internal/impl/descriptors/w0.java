package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import x8.i;

public abstract class w0 {
    public w0(s s0) {
        super();
    }

    public abstract List getUnderlyingPropertyNamesToTypes();

    public final w0 mapUnderlyingType(l l0) {
        A.checkNotNullParameter(l0, "transform");
        if(this instanceof M) {
            return new M(((M)this).getUnderlyingPropertyName(), ((i)l0.invoke(((M)this).getUnderlyingType())));
        }
        if(!(this instanceof V)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable iterable0 = this.getUnderlyingPropertyNamesToTypes();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(t.to(((kotlin.reflect.jvm.internal.impl.name.i)((Pair)object0).component1()), l0.invoke(((i)((Pair)object0).component2()))));
        }
        return new V(arrayList0);
    }
}

