package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.KCallableImpl;

public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Class class0, String s, String s1, int v) {
        super(CallableReference.NO_RECEIVER, class0, s, s1, v);
    }

    public PropertyReference0Impl(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    public PropertyReference0Impl(g g0, String s, String s1) {
        Class class0 = ((o)g0).getJClass();
        super(CallableReference.NO_RECEIVER, class0, s, s1, !(g0 instanceof d));
    }

    @Override  // kotlin.jvm.internal.PropertyReference0
    public Object get() {
        return ((KCallableImpl)this.getGetter()).call(new Object[0]);
    }
}

