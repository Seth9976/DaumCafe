package kotlin.reflect.jvm;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.A;
import kotlin.reflect.c;
import kotlin.reflect.h;
import kotlin.reflect.i;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.Z;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.p;
import kotlin.reflect.s;
import kotlin.reflect.z;

public abstract class a {
    public static final boolean isAccessible(c c0) {
        Member member0;
        A.checkNotNullParameter(c0, "<this>");
        if(c0 instanceof p) {
            Field field0 = d.getJavaField(((z)c0));
            if(!(field0 == null ? true : field0.isAccessible())) {
                return false;
            }
            Method method0 = d.getJavaGetter(((z)c0));
            if(!(method0 == null ? true : method0.isAccessible())) {
                return false;
            }
            Method method1 = d.getJavaSetter(((p)c0));
            return method1 == null ? true : method1.isAccessible();
        }
        if(c0 instanceof z) {
            Field field1 = d.getJavaField(((z)c0));
            if(!(field1 == null ? true : field1.isAccessible())) {
                return false;
            }
            Method method2 = d.getJavaGetter(((z)c0));
            return method2 == null ? true : method2.isAccessible();
        }
        if(c0 instanceof s) {
            Field field2 = d.getJavaField(((s)c0).getProperty());
            if(!(field2 == null ? true : field2.isAccessible())) {
                return false;
            }
            Method method3 = d.getJavaMethod(((h)c0));
            return method3 == null ? true : method3.isAccessible();
        }
        if(c0 instanceof i) {
            Field field3 = d.getJavaField(((i)c0).getProperty());
            if(!(field3 == null ? true : field3.isAccessible())) {
                return false;
            }
            Method method4 = d.getJavaMethod(((h)c0));
            return method4 == null ? true : method4.isAccessible();
        }
        if(!(c0 instanceof h)) {
            throw new UnsupportedOperationException("Unknown callable: " + c0 + " (" + c0.getClass() + ')');
        }
        Method method5 = d.getJavaMethod(((h)c0));
        if((method5 == null ? true : method5.isAccessible())) {
            KCallableImpl kCallableImpl0 = Z.asKCallableImpl(c0);
            AccessibleObject accessibleObject0 = null;
            if(kCallableImpl0 == null) {
                member0 = null;
            }
            else {
                e e0 = kCallableImpl0.getDefaultCaller();
                member0 = e0 == null ? null : e0.getMember();
            }
            if(member0 instanceof AccessibleObject) {
                accessibleObject0 = (AccessibleObject)member0;
            }
            if((accessibleObject0 == null ? true : accessibleObject0.isAccessible())) {
                Constructor constructor0 = d.getJavaConstructor(((h)c0));
                return constructor0 == null ? true : constructor0.isAccessible();
            }
        }
        return false;
    }

    public static final void setAccessible(c c0, boolean z) {
        Member member0;
        A.checkNotNullParameter(c0, "<this>");
        if(c0 instanceof p) {
            Field field0 = d.getJavaField(((z)c0));
            if(field0 != null) {
                field0.setAccessible(z);
            }
            Method method0 = d.getJavaGetter(((z)c0));
            if(method0 != null) {
                method0.setAccessible(z);
            }
            Method method1 = d.getJavaSetter(((p)c0));
            if(method1 == null) {
                return;
            }
            method1.setAccessible(z);
            return;
        }
        if(c0 instanceof z) {
            Field field1 = d.getJavaField(((z)c0));
            if(field1 != null) {
                field1.setAccessible(z);
            }
            Method method2 = d.getJavaGetter(((z)c0));
            if(method2 == null) {
                return;
            }
            method2.setAccessible(z);
            return;
        }
        if(c0 instanceof s) {
            Field field2 = d.getJavaField(((s)c0).getProperty());
            if(field2 != null) {
                field2.setAccessible(z);
            }
            Method method3 = d.getJavaMethod(((h)c0));
            if(method3 == null) {
                return;
            }
            method3.setAccessible(z);
            return;
        }
        if(c0 instanceof i) {
            Field field3 = d.getJavaField(((i)c0).getProperty());
            if(field3 != null) {
                field3.setAccessible(z);
            }
            Method method4 = d.getJavaMethod(((h)c0));
            if(method4 == null) {
                return;
            }
            method4.setAccessible(z);
            return;
        }
        if(!(c0 instanceof h)) {
            throw new UnsupportedOperationException("Unknown callable: " + c0 + " (" + c0.getClass() + ')');
        }
        Method method5 = d.getJavaMethod(((h)c0));
        if(method5 != null) {
            method5.setAccessible(z);
        }
        KCallableImpl kCallableImpl0 = Z.asKCallableImpl(c0);
        AccessibleObject accessibleObject0 = null;
        if(kCallableImpl0 == null) {
            member0 = null;
        }
        else {
            e e0 = kCallableImpl0.getDefaultCaller();
            member0 = e0 == null ? null : e0.getMember();
        }
        if(member0 instanceof AccessibleObject) {
            accessibleObject0 = (AccessibleObject)member0;
        }
        if(accessibleObject0 != null) {
            accessibleObject0.setAccessible(true);
        }
        Constructor constructor0 = d.getJavaConstructor(((h)c0));
        if(constructor0 != null) {
            constructor0.setAccessible(z);
        }
    }
}

