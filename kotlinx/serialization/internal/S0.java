package kotlinx.serialization.internal;

import U7.l;
import com.google.common.base.z;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.B;
import kotlin.reflect.E;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.h;

public abstract class s0 {
    public static final r[] a;

    static {
        s0.a = new r[0];
    }

    public static final Set cachedSerialNames(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        if(r0 instanceof n) {
            return ((n)r0).getSerialNames();
        }
        Set set0 = new HashSet(r0.getElementsCount());
        int v = r0.getElementsCount();
        for(int v1 = 0; v1 < v; ++v1) {
            set0.add(r0.getElementName(v1));
        }
        return set0;
    }

    public static final a cast(a a0) {
        A.checkNotNullParameter(a0, "<this>");
        return a0;
    }

    public static final b cast(b b0) {
        A.checkNotNullParameter(b0, "<this>");
        return b0;
    }

    public static final h cast(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return h0;
    }

    public static final r[] compactArray(List list0) {
        if(list0 == null || list0.isEmpty()) {
            list0 = null;
        }
        if(list0 != null) {
            r[] arr_r = (r[])list0.toArray(new r[0]);
            return arr_r == null ? s0.a : arr_r;
        }
        return s0.a;
    }

    public static final int elementsHashCodeBy(Iterable iterable0, l l0) {
        int v = 1;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = l0.invoke(object0);
            v = v * 0x1F + (object1 == null ? 0 : object1.hashCode());
        }
        return v;
    }

    public static final d kclass(kotlin.reflect.A a0) {
        A.checkNotNullParameter(a0, "<this>");
        f f0 = a0.getClassifier();
        if(!(f0 instanceof d)) {
            throw f0 instanceof B ? new IllegalArgumentException("Captured type parameter " + f0 + " from generic non-reified function. Such functionality cannot be supported because " + f0 + " is erased, either specify serializer explicitly or make calling function inline with reified " + f0 + '.') : new IllegalArgumentException("Only KClass supported as classifier, got " + f0);
        }
        return (d)f0;
    }

    public static final String notRegisteredMessage(String s) {
        A.checkNotNullParameter(s, "className");
        return "Serializer for class \'" + s + "\' is not found.\nPlease ensure that class is marked as \'@Serializable\' and that the serialization compiler plugin is applied.\n";
    }

    public static final String notRegisteredMessage(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        String s = d0.getSimpleName();
        if(s == null) {
            s = "<local class name not available>";
        }
        return s0.notRegisteredMessage(s);
    }

    public static final Void serializerNotRegistered(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        throw new SerializationException(s0.notRegisteredMessage(d0));
    }

    public static final kotlin.reflect.A typeOrThrow(E e0) {
        A.checkNotNullParameter(e0, "<this>");
        kotlin.reflect.A a0 = e0.getType();
        if(a0 == null) {
            throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + e0.getType()).toString());
        }
        return a0;
    }
}

