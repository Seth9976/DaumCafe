package androidx.lifecycle;

import androidx.compose.animation.j0;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class M {
    public static final M INSTANCE;
    public static final HashMap a;
    public static final HashMap b;

    static {
        M.INSTANCE = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
        M.a = new HashMap();
        M.b = new HashMap();
    }

    public static void a(Constructor constructor0, Object object0) {
        try {
            Object object1 = constructor0.newInstance(object0);
            A.checkNotNullExpressionValue(object1, "{\n            constructo…tance(`object`)\n        }");
            if(object1 != null) {
                throw new ClassCastException();
            }
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException(instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException(invocationTargetException0);
        }
    }

    public static int b(Class class0) {
        boolean z;
        Object object0;
        ArrayList arrayList0;
        int v = 1;
        HashMap hashMap0 = M.a;
        Integer integer0 = (Integer)hashMap0.get(class0);
        if(integer0 != null) {
            return (int)integer0;
        }
        if(class0.getCanonicalName() != null) {
            try {
                arrayList0 = null;
                Package package0 = class0.getPackage();
                String s = class0.getCanonicalName();
                String s1 = package0 == null ? "" : package0.getName();
                A.checkNotNullExpressionValue(s1, "fullPackage");
                if(s1.length() != 0) {
                    A.checkNotNullExpressionValue(s, "name");
                    s = s.substring(s1.length() + 1);
                    A.checkNotNullExpressionValue(s, "this as java.lang.String).substring(startIndex)");
                }
                A.checkNotNullExpressionValue(s, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String s2 = M.getAdapterName(s);
                if(s1.length() != 0) {
                    s2 = s1 + '.' + s2;
                }
                Class class1 = Class.forName(s2);
                A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
                object0 = class1.getDeclaredConstructor(class0);
                if(!((AccessibleObject)object0).isAccessible()) {
                    ((AccessibleObject)object0).setAccessible(true);
                }
                goto label_30;
            }
            catch(ClassNotFoundException unused_ex) {
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                throw new RuntimeException(noSuchMethodException0);
            }
            object0 = null;
        label_30:
            HashMap hashMap1 = M.b;
            if(object0 == null) {
                f f0 = f.c;
                HashMap hashMap2 = f0.b;
                Boolean boolean0 = (Boolean)hashMap2.get(class0);
                if(boolean0 == null) {
                    Method[] arr_method = class0.getDeclaredMethods();
                    for(int v1 = 0; true; ++v1) {
                        if(v1 >= arr_method.length) {
                            hashMap2.put(class0, Boolean.FALSE);
                            z = false;
                            break;
                        }
                        if(((Z)arr_method[v1].getAnnotation(Z.class)) != null) {
                            f0.a(class0, arr_method);
                            z = true;
                            break;
                        }
                    }
                }
                else {
                    z = boolean0.booleanValue();
                }
                if(!z) {
                    Class class2 = class0.getSuperclass();
                    Class class3 = E.class;
                    if(class2 == null || !class3.isAssignableFrom(class2)) {
                    label_62:
                        Class[] arr_class = class0.getInterfaces();
                        A.checkNotNullExpressionValue(arr_class, "klass.interfaces");
                        for(int v2 = 0; v2 < arr_class.length; ++v2) {
                            Class class4 = arr_class[v2];
                            if(class4 != null && class3.isAssignableFrom(class4)) {
                                A.checkNotNullExpressionValue(class4, "intrface");
                                if(M.b(class4) == 1) {
                                    hashMap0.put(class0, v);
                                    return v;
                                }
                                if(arrayList0 == null) {
                                    arrayList0 = new ArrayList();
                                }
                                Object object2 = hashMap1.get(class4);
                                A.checkNotNull(object2);
                                arrayList0.addAll(((Collection)object2));
                            }
                        }
                        if(arrayList0 != null) {
                            hashMap1.put(class0, arrayList0);
                            v = 2;
                        }
                    }
                    else {
                        A.checkNotNullExpressionValue(class2, "superclass");
                        if(M.b(class2) != 1) {
                            Object object1 = hashMap1.get(class2);
                            A.checkNotNull(object1);
                            arrayList0 = new ArrayList(((Collection)object1));
                            goto label_62;
                        }
                    }
                }
            }
            else {
                hashMap1.put(class0, f0.listOf(object0));
                v = 2;
            }
        }
        hashMap0.put(class0, v);
        return v;
    }

    public static final String getAdapterName(String s) {
        A.checkNotNullParameter(s, "className");
        return j0.r(new StringBuilder(), N.replace$default(s, ".", "_", false, 4, null), "_LifecycleAdapter");
    }

    public static final C lifecycleEventObserver(Object object0) {
        A.checkNotNullParameter(object0, "object");
        if(object0 instanceof C && object0 instanceof i) {
            return new k(((i)object0), ((C)object0));
        }
        if(object0 instanceof i) {
            return new k(((i)object0), null);
        }
        if(object0 instanceof C) {
            return (C)object0;
        }
        Class class0 = object0.getClass();
        M.INSTANCE.getClass();
        if(M.b(class0) == 2) {
            Object object1 = M.b.get(class0);
            A.checkNotNull(object1);
            if(((List)object1).size() == 1) {
                M.a(((Constructor)((List)object1).get(0)), object0);
                return new B0(null);
            }
            int v1 = ((List)object1).size();
            q[] arr_q = new q[v1];
            for(int v = 0; v < v1; ++v) {
                Constructor constructor0 = (Constructor)((List)object1).get(v);
                M.INSTANCE.getClass();
                M.a(constructor0, object0);
                arr_q[v] = null;
            }
            return new g(arr_q);
        }
        return new i0(object0);
    }
}

