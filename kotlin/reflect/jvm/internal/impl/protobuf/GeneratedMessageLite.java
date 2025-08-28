package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.common.base.z;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class GeneratedMessageLite extends c implements Serializable {
    public static abstract class ExtendableMessage extends GeneratedMessageLite implements s {
        private final n extensions;

        public ExtendableMessage() {
            super();
            this.extensions = n.newFieldSet();
        }

        public ExtendableMessage(q q0) {
            super();
            q0.c.makeImmutable();
            q0.d = false;
            this.extensions = q0.c;
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        public int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.s
        public abstract E getDefaultInstanceForType();

        public final Object getExtension(u u0) {
            this.verifyExtensionContainingType(u0);
            Object object0 = this.extensions.getField(u0.d);
            if(object0 == null) {
                return u0.b;
            }
            t t0 = u0.d;
            if(t0.isRepeated()) {
                if(t0.getLiteJavaType() == WireFormat.JavaType.ENUM) {
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object1: ((List)object0)) {
                        arrayList0.add(u0.a(object1));
                    }
                    return arrayList0;
                }
                return object0;
            }
            return u0.a(object0);
        }

        public final Object getExtension(u u0, int v) {
            this.verifyExtensionContainingType(u0);
            return u0.a(this.extensions.getRepeatedField(u0.d, v));
        }

        public final int getExtensionCount(u u0) {
            this.verifyExtensionContainingType(u0);
            return this.extensions.getRepeatedFieldCount(u0.d);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract int getSerializedSize();

        public final boolean hasExtension(u u0) {
            this.verifyExtensionContainingType(u0);
            return this.extensions.hasField(u0.d);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.s
        public abstract boolean isInitialized();

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract D newBuilderForType();

        public r newExtensionWriter() {
            return new r(this);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public boolean parseUnknownField(h h0, i i0, k k0, int v) {
            E e0 = this.getDefaultInstanceForType();
            return GeneratedMessageLite.parseUnknownField(this.extensions, e0, h0, i0, k0, v);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract D toBuilder();

        private void verifyExtensionContainingType(u u0) {
            if(u0.getContainingTypeDefaultInstance() != this.getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract void writeTo(i arg1);
    }

    public GeneratedMessageLite() {
        super();
    }

    public GeneratedMessageLite(p p0) {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract E getDefaultInstanceForType();

    public static Method getMethodOrDie(Class class0, String s, Class[] arr_class) {
        try {
            return class0.getMethod(s, arr_class);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            String s1 = class0.getName();
            String s2 = String.valueOf(s);
            StringBuilder stringBuilder0 = new StringBuilder(s2.length() + (s1.length() + 45));
            z.z(stringBuilder0, "Generated message class \"", s1, "\" missing method \"", s2);
            stringBuilder0.append("\".");
            throw new RuntimeException(stringBuilder0.toString(), noSuchMethodException0);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public G getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract int getSerializedSize();

    public static Object invokeOrDie(Method method0, Object object0, Object[] arr_object) {
        try {
            return method0.invoke(object0, arr_object);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Couldn\'t use Java reflection to implement protocol message reflection.", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(throwable0 instanceof RuntimeException) {
                throw (RuntimeException)throwable0;
            }
            if(throwable0 instanceof Error) {
                throw (Error)throwable0;
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", throwable0);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract boolean isInitialized();

    public void makeExtensionsImmutable() {
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract D newBuilderForType();

    public static u newRepeatedGeneratedExtension(E e0, E e1, w w0, int v, WireFormat.FieldType wireFormat$FieldType0, boolean z, Class class0) {
        return new u(e0, Collections.emptyList(), e1, new t(w0, v, wireFormat$FieldType0, true, z), class0);
    }

    public static u newSingularGeneratedExtension(E e0, Object object0, E e1, w w0, int v, WireFormat.FieldType wireFormat$FieldType0, Class class0) {
        return new u(e0, object0, e1, new t(w0, v, wireFormat$FieldType0, false, false), class0);
    }

    private static boolean parseUnknownField(n n0, E e0, h h0, i i0, k k0, int v) {
        Object object0;
        D d0;
        boolean z1;
        boolean z;
        u u0 = k0.findLiteExtensionByNumber(e0, v >>> 3);
        if(u0 == null) {
            z1 = false;
            z = true;
        }
        else {
            t t0 = u0.d;
            if((v & 7) == t0.getLiteType().getWireType()) {
                z = false;
                z1 = false;
            }
            else if(!t0.e || !t0.d.isPackable() || (v & 7) != 2) {
                z1 = false;
                z = true;
            }
            else {
                z1 = true;
                z = false;
            }
        }
        if(z) {
            return h0.skipField(v, i0);
        }
        if(z1) {
            int v1 = h0.pushLimit(h0.readRawVarint32());
            t t1 = u0.d;
            if(u0.d.getLiteType() == WireFormat.FieldType.ENUM) {
                while(h0.getBytesUntilLimit() > 0) {
                    v v2 = t1.getEnumType().findValueByNumber(h0.readEnum());
                    if(v2 == null) {
                        return true;
                    }
                    n0.addRepeatedField(t1, u0.b(v2));
                }
            }
            else {
                while(h0.getBytesUntilLimit() > 0) {
                    n0.addRepeatedField(t1, n.readPrimitiveField(h0, t1.getLiteType(), false));
                }
            }
            h0.popLimit(v1);
            return true;
        }
        t t2 = u0.d;
        switch(o.a[u0.d.getLiteJavaType().ordinal()]) {
            case 1: {
                if(t2.isRepeated()) {
                    d0 = null;
                }
                else {
                    E e1 = (E)n0.getField(t2);
                    d0 = e1 == null ? null : e1.toBuilder();
                }
                if(d0 == null) {
                    d0 = u0.getMessageDefaultInstance().newBuilderForType();
                }
                if(t2.getLiteType() == WireFormat.FieldType.GROUP) {
                    h0.readGroup(u0.getNumber(), d0, k0);
                }
                else {
                    h0.readMessage(d0, k0);
                }
                object0 = d0.build();
                break;
            }
            case 2: {
                int v3 = h0.readEnum();
                v v4 = t2.getEnumType().findValueByNumber(v3);
                if(v4 == null) {
                    i0.writeRawVarint32(v);
                    i0.writeUInt32NoTag(v3);
                    return true;
                }
                object0 = v4;
                break;
            }
            default: {
                object0 = n.readPrimitiveField(h0, t2.getLiteType(), false);
            }
        }
        if(t2.isRepeated()) {
            n0.addRepeatedField(t2, u0.b(object0));
            return true;
        }
        n0.setField(t2, u0.b(object0));
        return true;
    }

    public boolean parseUnknownField(h h0, i i0, k k0, int v) {
        return h0.skipField(v, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract D toBuilder();

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.c
    public abstract void writeTo(i arg1);
}

