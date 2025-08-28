package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.s;
import kotlin.reflect.v;
import kotlin.reflect.w;

public abstract class PropertyReference1 extends PropertyReference implements w {
    public PropertyReference1() {
        super();
    }

    public PropertyReference1(Object object0) {
        super(object0);
    }

    public PropertyReference1(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.property1(this);
    }

    @Override  // kotlin.reflect.w
    public abstract Object get(Object arg1);

    @Override  // kotlin.reflect.w
    public Object getDelegate(Object object0) {
        return ((w)this.getReflected()).getDelegate(object0);
    }

    @Override  // kotlin.jvm.internal.PropertyReference, kotlin.reflect.w
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.w
    public v getGetter() {
        return ((w)this.getReflected()).getGetter();
    }

    @Override  // kotlin.reflect.w
    public Object invoke(Object object0) {
        return this.get(object0);
    }
}

