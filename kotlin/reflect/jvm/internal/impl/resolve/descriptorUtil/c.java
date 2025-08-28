package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class c extends kotlin.reflect.jvm.internal.impl.utils.c {
    public final Ref.ObjectRef a;
    public final l b;

    public c(l l0, Ref.ObjectRef ref$ObjectRef0) {
        this.a = ref$ObjectRef0;
        this.b = l0;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public void afterChildren(Object object0) {
        this.afterChildren(((kotlin.reflect.jvm.internal.impl.descriptors.c)object0));
    }

    public void afterChildren(kotlin.reflect.jvm.internal.impl.descriptors.c c0) {
        A.checkNotNullParameter(c0, "current");
        Ref.ObjectRef ref$ObjectRef0 = this.a;
        if(ref$ObjectRef0.element == null && ((Boolean)this.b.invoke(c0)).booleanValue()) {
            ref$ObjectRef0.element = c0;
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public boolean beforeChildren(Object object0) {
        return this.beforeChildren(((kotlin.reflect.jvm.internal.impl.descriptors.c)object0));
    }

    public boolean beforeChildren(kotlin.reflect.jvm.internal.impl.descriptors.c c0) {
        A.checkNotNullParameter(c0, "current");
        return this.a.element == null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public Object result() {
        return this.result();
    }

    public kotlin.reflect.jvm.internal.impl.descriptors.c result() {
        return (kotlin.reflect.jvm.internal.impl.descriptors.c)this.a.element;
    }
}

