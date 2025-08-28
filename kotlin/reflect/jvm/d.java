package kotlin.reflect.jvm;

import T7.a;
import e8.g;
import j8.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.reflect.I;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.H;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.Z;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.p;
import kotlin.reflect.w;
import kotlin.reflect.z;

public abstract class d {
    public static final KPackageImpl a(Member member0) {
        KotlinClassHeader.Kind kotlinClassHeader$Kind0;
        Class class0 = member0.getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "declaringClass");
        g g0 = g.Factory.create(class0);
        if(g0 == null) {
            kotlinClassHeader$Kind0 = null;
        }
        else {
            b b0 = g0.getClassHeader();
            kotlinClassHeader$Kind0 = b0 == null ? null : b0.getKind();
        }
        int v = kotlinClassHeader$Kind0 == null ? -1 : c.$EnumSwitchMapping$0[kotlinClassHeader$Kind0.ordinal()];
        if(v == 1 || v == 2 || v == 3) {
            Class class1 = member0.getDeclaringClass();
            A.checkNotNullExpressionValue(class1, "declaringClass");
            return new KPackageImpl(class1);
        }
        return null;
    }

    public static final Constructor getJavaConstructor(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        KCallableImpl kCallableImpl0 = Z.asKCallableImpl(h0);
        if(kCallableImpl0 != null) {
            e e0 = kCallableImpl0.getCaller();
            if(e0 != null) {
                Member member0 = e0.getMember();
                return member0 instanceof Constructor ? ((Constructor)member0) : null;
            }
        }
        return null;
    }

    public static void getJavaConstructor$annotations(h h0) {
    }

    public static final Field getJavaField(z z0) {
        A.checkNotNullParameter(z0, "<this>");
        H h0 = Z.asKPropertyImpl(z0);
        return h0 == null ? null : h0.getJavaField();
    }

    public static final Method getJavaGetter(z z0) {
        A.checkNotNullParameter(z0, "<this>");
        return d.getJavaMethod(z0.getGetter());
    }

    public static final Method getJavaMethod(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        KCallableImpl kCallableImpl0 = Z.asKCallableImpl(h0);
        if(kCallableImpl0 != null) {
            e e0 = kCallableImpl0.getCaller();
            if(e0 != null) {
                Member member0 = e0.getMember();
                return member0 instanceof Method ? ((Method)member0) : null;
            }
        }
        return null;
    }

    public static final Method getJavaSetter(p p0) {
        A.checkNotNullParameter(p0, "<this>");
        return d.getJavaMethod(p0.getSetter());
    }

    public static final Type getJavaType(kotlin.reflect.A a0) {
        A.checkNotNullParameter(a0, "<this>");
        Type type0 = ((KTypeImpl)a0).getJavaType();
        return type0 == null ? I.getJavaType(a0) : type0;
    }

    public static final h getKotlinFunction(Constructor constructor0) {
        A.checkNotNullParameter(constructor0, "<this>");
        Class class0 = constructor0.getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "declaringClass");
        for(Object object0: a.getKotlinClass(class0).getConstructors()) {
            if(A.areEqual(d.getJavaConstructor(((h)object0)), constructor0)) {
                return (h)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final h getKotlinFunction(Method method0) {
        A.checkNotNullParameter(method0, "<this>");
        if(Modifier.isStatic(method0.getModifiers())) {
            KPackageImpl kPackageImpl0 = d.a(method0);
            if(kPackageImpl0 != null) {
                Iterable iterable0 = kPackageImpl0.getMembers();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(object0 instanceof h) {
                        arrayList0.add(object0);
                    }
                }
                for(Object object1: arrayList0) {
                    if(A.areEqual(d.getJavaMethod(((h)object1)), method0)) {
                        return (h)object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return null;
            }
            Class class0 = method0.getDeclaringClass();
            A.checkNotNullExpressionValue(class0, "declaringClass");
            kotlin.reflect.d d0 = KClasses.getCompanionObject(a.getKotlinClass(class0));
            if(d0 != null) {
                for(Object object2: KClasses.getFunctions(d0)) {
                    Method method1 = d.getJavaMethod(((h)object2));
                    if(method1 == null || !A.areEqual(method1.getName(), method0.getName()) || !Arrays.equals(method1.getParameterTypes(), method0.getParameterTypes()) || !A.areEqual(method1.getReturnType(), method0.getReturnType())) {
                        continue;
                    }
                    goto label_30;
                }
                object2 = null;
            label_30:
                if(((h)object2) != null) {
                    return (h)object2;
                }
            }
        }
        Class class1 = method0.getDeclaringClass();
        A.checkNotNullExpressionValue(class1, "declaringClass");
        for(Object object3: KClasses.getFunctions(a.getKotlinClass(class1))) {
            if(A.areEqual(d.getJavaMethod(((h)object3)), method0)) {
                return (h)object3;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final z getKotlinProperty(Field field0) {
        A.checkNotNullParameter(field0, "<this>");
        if(field0.isSynthetic()) {
            return null;
        }
        KPackageImpl kPackageImpl0 = d.a(field0);
        if(kPackageImpl0 != null) {
            Iterable iterable0 = kPackageImpl0.getMembers();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                if(object0 instanceof z) {
                    arrayList0.add(object0);
                }
            }
            for(Object object1: arrayList0) {
                if(A.areEqual(d.getJavaField(((z)object1)), field0)) {
                    return (z)object1;
                }
                if(false) {
                    break;
                }
            }
            return null;
        }
        Class class0 = field0.getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "declaringClass");
        for(Object object2: KClasses.getMemberProperties(a.getKotlinClass(class0))) {
            if(A.areEqual(d.getJavaField(((w)object2)), field0)) {
                return (z)object2;
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

