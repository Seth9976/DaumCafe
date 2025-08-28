package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.i;
import kotlin.reflect.j;
import kotlin.reflect.k;
import kotlin.reflect.s;
import kotlin.reflect.t;

public abstract class MutablePropertyReference0 extends MutablePropertyReference implements k {
    public MutablePropertyReference0() {
        super();
    }

    public MutablePropertyReference0(Object object0) {
        super(object0);
    }

    public MutablePropertyReference0(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.mutableProperty0(this);
    }

    @Override  // kotlin.reflect.k
    public abstract Object get();

    @Override  // kotlin.reflect.k
    public Object getDelegate() {
        return ((k)this.getReflected()).getDelegate();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.k
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.k
    public t getGetter() {
        return ((k)this.getReflected()).getGetter();
    }

    @Override  // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.k
    public i getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.k
    public j getSetter() {
        return ((k)this.getReflected()).getSetter();
    }

    @Override  // kotlin.reflect.k
    public Object invoke() {
        return this.get();
    }

    @Override  // kotlin.reflect.k
    public abstract void set(Object arg1);
}

