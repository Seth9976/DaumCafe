package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.s;
import kotlin.reflect.x;
import kotlin.reflect.y;

public abstract class PropertyReference2 extends PropertyReference implements y {
    public PropertyReference2() {
        super();
    }

    public PropertyReference2(Class class0, String s, String s1, int v) {
        super(CallableReference.NO_RECEIVER, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.property2(this);
    }

    @Override  // kotlin.reflect.y
    public abstract Object get(Object arg1, Object arg2);

    @Override  // kotlin.reflect.y
    public Object getDelegate(Object object0, Object object1) {
        return ((y)this.getReflected()).getDelegate(object0, object1);
    }

    @Override  // kotlin.jvm.internal.PropertyReference, kotlin.reflect.y
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.y
    public x getGetter() {
        return ((y)this.getReflected()).getGetter();
    }

    @Override  // kotlin.reflect.y
    public Object invoke(Object object0, Object object1) {
        return this.get(object0, object1);
    }
}

