package t6;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class c extends a {
    public final Method a;
    public final Method b;
    public final Method c;
    public final Method d;

    public c() {
        super();
        this.a = Class.class.getMethod("isRecord", null);
        Method method0 = Class.class.getMethod("getRecordComponents", null);
        this.b = method0;
        Class class0 = method0.getReturnType().getComponentType();
        this.c = class0.getMethod("getName", null);
        this.d = class0.getMethod("getType", null);
    }

    @Override  // t6.a
    public final String[] a(Class class0) {
        try {
            Object[] arr_object = (Object[])this.b.invoke(class0, null);
            String[] arr_s = new String[arr_object.length];
            for(int v = 0; v < arr_object.length; ++v) {
                arr_s[v] = (String)this.c.invoke(arr_object[v], null);
            }
            return arr_s;
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException0);
        }
    }

    @Override  // t6.a
    public final boolean b(Class class0) {
        try {
            return ((Boolean)this.a.invoke(class0, null)).booleanValue();
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException0);
        }
    }

    @Override  // t6.a
    public Method getAccessor(Class class0, Field field0) {
        try {
            return class0.getMethod(field0.getName(), null);
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException0);
        }
    }

    @Override  // t6.a
    public Constructor getCanonicalRecordConstructor(Class class0) {
        try {
            Object[] arr_object = (Object[])this.b.invoke(class0, null);
            Class[] arr_class = new Class[arr_object.length];
            for(int v = 0; v < arr_object.length; ++v) {
                arr_class[v] = (Class)this.d.invoke(arr_object[v], null);
            }
            return class0.getDeclaredConstructor(arr_class);
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
        }
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException0);
    }
}

