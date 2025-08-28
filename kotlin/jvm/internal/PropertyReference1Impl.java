package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.KCallableImpl;

public class PropertyReference1Impl extends PropertyReference1 {
    public PropertyReference1Impl(Class class0, String s, String s1, int v) {
        super(CallableReference.NO_RECEIVER, class0, s, s1, v);
    }

    public PropertyReference1Impl(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    public PropertyReference1Impl(g g0, String s, String s1) {
        Class class0 = ((o)g0).getJClass();
        super(CallableReference.NO_RECEIVER, class0, s, s1, !(g0 instanceof d));
    }

    @Override  // kotlin.jvm.internal.PropertyReference1
    public Object get(Object object0) {
        return ((KCallableImpl)this.getGetter()).call(new Object[]{object0});
    }
}

