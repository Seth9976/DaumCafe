package f7;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.p;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.KParameterImpl;
import kotlin.reflect.q;

public final class b extends p {
    public final List b;
    public final Object[] c;

    public b(List list0, Object[] arr_object) {
        A.checkNotNullParameter(list0, "parameterKeys");
        A.checkNotNullParameter(arr_object, "parameterValues");
        super();
        this.b = list0;
        this.c = arr_object;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean containsKey(Object object0) {
        return object0 instanceof q ? this.containsKey(((q)object0)) : false;
    }

    public boolean containsKey(q q0) {
        A.checkNotNullParameter(q0, "key");
        return this.c[((KParameterImpl)q0).getIndex()] != e.access$getABSENT_VALUE$p();
    }

    // 去混淆评级： 低(20)
    @Override
    public final Object get(Object object0) {
        return object0 instanceof q ? this.get(((q)object0)) : null;
    }

    public Object get(q q0) {
        A.checkNotNullParameter(q0, "key");
        Object object0 = this.c[((KParameterImpl)q0).getIndex()];
        return object0 == e.access$getABSENT_VALUE$p() ? null : object0;
    }

    @Override  // kotlin.collections.p
    public Set getEntries() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.b, 10));
        int v = 0;
        for(Object object0: this.b) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(new AbstractMap.SimpleEntry(((q)object0), this.c[v]));
            ++v;
        }
        Set set0 = new LinkedHashSet();
        for(Object object1: arrayList0) {
            if(((AbstractMap.SimpleEntry)object1).getValue() != e.access$getABSENT_VALUE$p()) {
                set0.add(object1);
            }
        }
        return set0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final Object getOrDefault(Object object0, Object object1) {
        return object0 instanceof q ? this.getOrDefault(((q)object0), object1) : object1;
    }

    public Object getOrDefault(q q0, Object object0) {
        return super.getOrDefault(q0, object0);
    }

    @Override  // kotlin.collections.p
    public Object put(Object object0, Object object1) {
        return this.put(((q)object0), object1);
    }

    public Object put(q q0, Object object0) {
        A.checkNotNullParameter(q0, "key");
        return null;
    }

    // 去混淆评级： 低(20)
    @Override
    public final Object remove(Object object0) {
        return object0 instanceof q ? this.remove(((q)object0)) : null;
    }

    public Object remove(q q0) {
        return super.remove(q0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean remove(Object object0, Object object1) {
        return object0 instanceof q ? this.remove(((q)object0), object1) : false;
    }

    public boolean remove(q q0, Object object0) {
        return super.remove(q0, object0);
    }
}

