package kotlin.jvm.internal;

import kotlin.reflect.i;
import kotlin.reflect.p;
import kotlin.reflect.s;

public abstract class MutablePropertyReference extends PropertyReference implements p {
    public MutablePropertyReference() {
        super();
    }

    public MutablePropertyReference(Object object0) {
        super(object0);
    }

    public MutablePropertyReference(Object object0, Class class0, String s, String s1, int v) {
        super(object0, class0, s, s1, v);
    }

    @Override  // kotlin.jvm.internal.PropertyReference, kotlin.reflect.p
    public abstract s getGetter();

    @Override  // kotlin.reflect.p
    public abstract i getSetter();
}

