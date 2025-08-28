package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.i;
import kotlin.reflect.n;
import kotlin.reflect.o;
import kotlin.reflect.s;
import kotlin.reflect.x;

public abstract class MutablePropertyReference2 extends MutablePropertyReference implements o {
    public MutablePropertyReference2() {
        super();
    }

    public MutablePropertyReference2(Class class0, String s, String s1, int v) {
        super(CallableReference.NO_RECEIVER, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.mutableProperty2(this);
    }

    @Override  // kotlin.reflect.o
    public abstract Object get(Object arg1, Object arg2);

    @Override  // kotlin.reflect.o
    public Object getDelegate(Object object0, Object object1) {
        return ((o)this.getReflected()).getDelegate(object0, object1);
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.o
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.o
    public x getGetter() {
        return ((o)this.getReflected()).getGetter();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.o
    public i getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.o
    public n getSetter() {
        return ((o)this.getReflected()).getSetter();
    }

    @Override  // kotlin.reflect.o
    public Object invoke(Object object0, Object object1) {
        return this.get(object0, object1);
    }

    @Override  // kotlin.reflect.o
    public abstract void set(Object arg1, Object arg2, Object arg3);
}

