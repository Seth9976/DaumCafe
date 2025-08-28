package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.i;
import kotlin.reflect.l;
import kotlin.reflect.m;
import kotlin.reflect.s;
import kotlin.reflect.v;

public abstract class MutablePropertyReference1 extends MutablePropertyReference implements m {
    public MutablePropertyReference1() {
        super();
    }

    public MutablePropertyReference1(Object object0) {
        super(object0);
    }

    public MutablePropertyReference1(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.mutableProperty1(this);
    }

    @Override  // kotlin.reflect.m
    public abstract Object get(Object arg1);

    @Override  // kotlin.reflect.m
    public Object getDelegate(Object object0) {
        return ((m)this.getReflected()).getDelegate(object0);
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.m
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.m
    public v getGetter() {
        return ((m)this.getReflected()).getGetter();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.m
    public i getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.m
    public l getSetter() {
        return ((m)this.getReflected()).getSetter();
    }

    @Override  // kotlin.reflect.m
    public Object invoke(Object object0) {
        return this.get(object0);
    }

    @Override  // kotlin.reflect.m
    public abstract void set(Object arg1, Object arg2);
}

