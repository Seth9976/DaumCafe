package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.reflect.Method;

public final class u {
    public final E a;
    public final Object b;
    public final E c;
    public final t d;
    public final Method e;

    public u(E e0, Object object0, E e1, t t0, Class class0) {
        super();
        if(e0 == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if(t0.getLiteType() == WireFormat.FieldType.MESSAGE && e1 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.a = e0;
        this.b = object0;
        this.c = e1;
        this.d = t0;
        if(v.class.isAssignableFrom(class0)) {
            this.e = GeneratedMessageLite.getMethodOrDie(class0, "valueOf", new Class[]{Integer.TYPE});
            return;
        }
        this.e = null;
    }

    public final Object a(Object object0) {
        return this.d.getLiteJavaType() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.invokeOrDie(this.e, null, new Object[]{((Integer)object0)}) : object0;
    }

    public final Object b(Object object0) {
        return this.d.getLiteJavaType() == WireFormat.JavaType.ENUM ? ((v)object0).getNumber() : object0;
    }

    public E getContainingTypeDefaultInstance() {
        return this.a;
    }

    public E getMessageDefaultInstance() {
        return this.c;
    }

    public int getNumber() {
        return this.d.getNumber();
    }
}

