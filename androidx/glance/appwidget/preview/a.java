package androidx.glance.appwidget.preview;

import Z7.B;
import Z7.q;
import androidx.compose.runtime.o;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.A0;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static Method a(Class class0, String s, Object[] arr_object) {
        Method method1;
        int v;
        Method method0 = null;
        try {
            v = 0;
            int v1 = arr_object.length == 0 ? 1 : ((int)Math.ceil(((double)arr_object.length) / 10.0));
            K k0 = new K(3);
            ArrayList arrayList0 = new ArrayList();
            for(int v2 = 0; v2 < arr_object.length; ++v2) {
                Object object0 = arr_object[v2];
                Class class1 = object0 == null ? null : object0.getClass();
                if(class1 != null) {
                    arrayList0.add(class1);
                }
            }
            k0.addSpread(arrayList0.toArray(new Class[0]));
            k0.add(o.class);
            Class class2 = Integer.TYPE;
            q q0 = B.until(0, v1);
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(q0, 10));
            Iterator iterator0 = q0.iterator();
            while(iterator0.hasNext()) {
                ((A0)iterator0).nextInt();
                arrayList1.add(class2);
            }
            k0.addSpread(arrayList1.toArray(new Class[0]));
            method1 = a.b(class0, s, ((Class[])k0.toArray(new Class[k0.size()])));
        }
        catch(ReflectiveOperationException unused_ex) {
            try {
                Method[] arr_method = class0.getDeclaredMethods();
                A.checkNotNullExpressionValue(arr_method, "declaredMethods");
                while(v < arr_method.length) {
                    Method method2 = arr_method[v];
                    if(A.areEqual(method2.getName(), s)) {
                        method0 = method2;
                        if(true) {
                            break;
                        }
                    }
                    else {
                        ++v;
                    }
                }
            }
            catch(ReflectiveOperationException unused_ex) {
            }
            method1 = method0;
        }
        if(method1 == null) {
            throw new NoSuchMethodException(class0.getName() + '.' + s);
        }
        return method1;
    }

    public static Method b(Class class0, String s, Class[] arr_class) {
        Method method0;
        Class[] arr_class1 = (Class[])Arrays.copyOf(arr_class, arr_class.length);
        Method[] arr_method = class0.getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "declaredMethods");
        int v = 0;
    alab1:
        while(true) {
            method0 = null;
            if(v >= arr_method.length) {
                break alab1;
            }
            method0 = arr_method[v];
            if(!A.areEqual(s, method0.getName())) {
                ++v;
                continue alab1;
            }
            Class[] arr_class2 = method0.getParameterTypes();
            A.checkNotNullExpressionValue(arr_class2, "it.parameterTypes");
            a.INSTANCE.getClass();
            if(arr_class2.length != arr_class1.length) {
                ++v;
                continue alab1;
            }
            ArrayList arrayList0 = new ArrayList(arr_class2.length);
            int v1 = arr_class2.length;
            int v2 = 0;
            for(int v3 = 0; v2 < v1; ++v3) {
                arrayList0.add(Boolean.valueOf(arr_class2[v2].isAssignableFrom(arr_class1[v3])));
                ++v2;
            }
            if(arrayList0.isEmpty()) {
                break;
            }
            else {
                Iterator iterator0 = arrayList0.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        break alab1;
                    }
                    Object object0 = iterator0.next();
                    if(((Boolean)object0).booleanValue()) {
                        continue;
                    }
                    ++v;
                    continue alab1;
                }
            }
            throw new NoSuchMethodException(s + " not found");
        }
        if(method0 == null) {
            throw new NoSuchMethodException(s + " not found");
        }
        return method0;
    }

    public static void c(Method method0, Object object0, o o0, Object[] arr_object) {
        Object object1;
        Class[] arr_class = method0.getParameterTypes();
        A.checkNotNullExpressionValue(arr_class, "parameterTypes");
        int v = -1;
        int v1 = arr_class.length - 1;
        if(v1 >= 0) {
            while(true) {
                if(A.areEqual(arr_class[v1], o.class)) {
                    v = v1;
                    break;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                --v1;
            }
        }
        int v2 = (v == 0 ? 1 : ((int)Math.ceil(((double)((object0 == null ? 0 : 1) + v)) / 10.0))) + (v + 1);
        Class[] arr_class1 = method0.getParameterTypes();
        if((arr_class1.length == v2 ? 0 : ((int)Math.ceil(((double)v) / 31.0))) + v2 != arr_class1.length) {
            throw new IllegalStateException("invalid param count");
        }
        Object[] arr_object1 = new Object[arr_class1.length];
        for(int v3 = 0; v3 < arr_class1.length; ++v3) {
            if(v3 < 0 || v3 >= v) {
                if(v3 == v) {
                    object1 = o0;
                }
                else if(v + 1 > v3 || v3 >= v2) {
                    if(v2 > v3 || v3 >= arr_class1.length) {
                        throw new IllegalStateException("Unexpected index");
                    }
                    object1 = 0x1FFFFF;
                }
                else {
                    object1 = 0;
                }
            }
            else if(v3 < 0 || v3 > b0.getLastIndex(arr_object)) {
                Class class0 = method0.getParameterTypes()[v3];
                A.checkNotNullExpressionValue(class0, "parameterTypes[idx]");
                a.INSTANCE.getClass();
                switch(class0.getName()) {
                    case "boolean": {
                        object1 = Boolean.FALSE;
                        break;
                    }
                    case "byte": {
                        object1 = (byte)0;
                        break;
                    }
                    case "char": {
                        object1 = Character.valueOf('\u0000');
                        break;
                    }
                    case "double": {
                        object1 = 0.0;
                        break;
                    }
                    case "float": {
                        object1 = 0.0f;
                        break;
                    }
                    case "int": {
                        object1 = 0;
                        break;
                    }
                    case "long": {
                        object1 = 0L;
                        break;
                    }
                    case "short": {
                        object1 = (short)0;
                        break;
                    }
                    default: {
                        object1 = null;
                    }
                }
            }
            else {
                object1 = arr_object[v3];
            }
            arr_object1[v3] = object1;
        }
        method0.invoke(object0, Arrays.copyOf(arr_object1, arr_class1.length));
    }

    public final void invokeComposable(String s, String s1, o o0, Object[] arr_object) {
        A.checkNotNullParameter(s, "className");
        A.checkNotNullParameter(s1, "methodName");
        A.checkNotNullParameter(o0, "composer");
        A.checkNotNullParameter(arr_object, "args");
        try {
            Class class0 = Class.forName(s);
            A.checkNotNullExpressionValue(class0, "composableClass");
            Method method0 = a.a(class0, s1, Arrays.copyOf(arr_object, arr_object.length));
            method0.setAccessible(true);
            if(Modifier.isStatic(method0.getModifiers())) {
                a.c(method0, null, o0, Arrays.copyOf(arr_object, arr_object.length));
                return;
            }
            a.c(method0, class0.getConstructor(null).newInstance(null), o0, Arrays.copyOf(arr_object, arr_object.length));
            return;
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
        }
        throw new ClassNotFoundException("Composable Method \'" + s + '.' + s1 + "\' not found", reflectiveOperationException0);
    }
}

