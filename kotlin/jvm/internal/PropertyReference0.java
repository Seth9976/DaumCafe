package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.s;
import kotlin.reflect.t;
import kotlin.reflect.u;

public abstract class PropertyReference0 extends PropertyReference implements u {
    public PropertyReference0() {
        super();
    }

    public PropertyReference0(Object object0) {
        super(object0);
    }

    public PropertyReference0(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.property0(this);
    }

    @Override  // kotlin.reflect.u
    public abstract Object get();

    @Override  // kotlin.reflect.u
    public Object getDelegate() {
        return ((u)this.getReflected()).getDelegate();
    }

    @Override  // kotlin.jvm.internal.PropertyReference, kotlin.reflect.u
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.u
    public t getGetter() {
        return ((u)this.getReflected()).getGetter();
    }

    @Override  // kotlin.reflect.u
    public Object invoke() {
        return this.get();
    }
}

