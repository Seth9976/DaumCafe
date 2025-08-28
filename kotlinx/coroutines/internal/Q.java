package kotlinx.coroutines.internal;

import U7.l;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q {
    public final Object a;

    public q(Object object0) {
        super();
        this.a = object0;
    }

    public static final q box-impl(Object object0) {
        return new q(object0);
    }

    public static Object constructor-impl(Object object0) [...] // Inlined contents

    public static Object constructor-impl$default(Object object0, int v, s s0) {
        return (v & 1) == 0 ? object0 : null;
    }

    @Override
    public boolean equals(Object object0) {
        return q.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Object object0, Object object1) {
        return object1 instanceof q ? A.areEqual(object0, ((q)object1).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    public static final void forEachReversed-impl(Object object0, l l0) {
        if(object0 == null) {
            return;
        }
        if(!(object0 instanceof ArrayList)) {
            l0.invoke(object0);
            return;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        for(int v = ((ArrayList)object0).size() - 1; -1 < v; --v) {
            l0.invoke(((ArrayList)object0).get(v));
        }
    }

    @Override
    public int hashCode() {
        return q.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    public static final Object plus-FjFbRPM(Object object0, Object object1) {
        if(object0 == null) {
            return object1;
        }
        if(object0 instanceof ArrayList) {
            A.checkNotNull(object0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ((ArrayList)object0).add(object1);
            return object0;
        }
        ArrayList arrayList0 = new ArrayList(4);
        arrayList0.add(object0);
        arrayList0.add(object1);
        return arrayList0;
    }

    @Override
    public String toString() {
        return "InlineList(holder=" + this.a + ')';
    }

    public static String toString-impl(Object object0) [...] // Inlined contents

    public final Object unbox-impl() {
        return this.a;
    }
}

