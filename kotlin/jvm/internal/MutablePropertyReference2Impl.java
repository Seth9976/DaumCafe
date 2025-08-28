package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.KCallableImpl;

public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    public MutablePropertyReference2Impl(Class class0, String s, String s1, int v) {
        super(class0, s, s1, v);
    }

    public MutablePropertyReference2Impl(g g0, String s, String s1) {
        super(((o)g0).getJClass(), s, s1, !(g0 instanceof d));
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference2
    public Object get(Object object0, Object object1) {
        return ((KCallableImpl)this.getGetter()).call(new Object[]{object0, object1});
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference2
    public void set(Object object0, Object object1, Object object2) {
        ((KCallableImpl)this.getSetter()).call(new Object[]{object0, object1, object2});
    }
}

