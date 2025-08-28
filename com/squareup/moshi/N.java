package com.squareup.moshi;

import e7.f;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class n {
    public static n get(Class class0) {
        Class class2;
        Class class1;
        try {
            class1 = ObjectStreamClass.class;
            class2 = Class.class;
            Constructor constructor0 = class0.getDeclaredConstructor(null);
            constructor0.setAccessible(true);
            return new j(constructor0, class0);
        }
        catch(NoSuchMethodException unused_ex) {
            try {
                Class class3 = Class.forName("sun.misc.Unsafe");
                Field field0 = class3.getDeclaredField("theUnsafe");
                field0.setAccessible(true);
                Object object0 = field0.get(null);
                return new k(class3.getMethod("allocateInstance", class2), object0, class0);
            }
            catch(IllegalAccessException unused_ex) {
                throw new AssertionError();
            }
            catch(ClassNotFoundException | NoSuchMethodException | NoSuchFieldException unused_ex) {
                try {
                    Method method0 = class1.getDeclaredMethod("getConstructorId", class2);
                    method0.setAccessible(true);
                    int v = (int)(((Integer)method0.invoke(null, Object.class)));
                    Method method1 = class1.getDeclaredMethod("newInstance", class2, Integer.TYPE);
                    method1.setAccessible(true);
                    return new l(method1, class0, v);
                }
                catch(IllegalAccessException unused_ex) {
                    throw new AssertionError();
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw f.rethrowCause(invocationTargetException0);
                }
                catch(NoSuchMethodException unused_ex) {
                    try {
                        Method method2 = ObjectInputStream.class.getDeclaredMethod("newInstance", class2, class2);
                        method2.setAccessible(true);
                        return new m(method2, class0);
                    }
                    catch(Exception unused_ex) {
                        throw new IllegalArgumentException("cannot construct instances of " + class0.getName());
                    }
                }
            }
        }
    }

    public abstract Object newInstance();
}

