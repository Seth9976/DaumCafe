package androidx.navigation;

import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class n0 {
    public n0(s s0) {
        super();
    }

    public t0 fromArgType(String s, String s1) {
        t0 t00 = t0.IntType;
        if(A.areEqual(t00.getName(), s)) {
            return t00;
        }
        t0 t01 = t0.IntArrayType;
        if(A.areEqual(t01.getName(), s)) {
            return t01;
        }
        t0 t02 = t0.IntListType;
        if(A.areEqual(t02.getName(), s)) {
            return t02;
        }
        t0 t03 = t0.LongType;
        if(A.areEqual(t03.getName(), s)) {
            return t03;
        }
        t0 t04 = t0.LongArrayType;
        if(A.areEqual(t04.getName(), s)) {
            return t04;
        }
        t0 t05 = t0.LongListType;
        if(A.areEqual(t05.getName(), s)) {
            return t05;
        }
        t0 t06 = t0.BoolType;
        if(A.areEqual(t06.getName(), s)) {
            return t06;
        }
        t0 t07 = t0.BoolArrayType;
        if(A.areEqual(t07.getName(), s)) {
            return t07;
        }
        t0 t08 = t0.BoolListType;
        if(A.areEqual(t08.getName(), s)) {
            return t08;
        }
        t0 t09 = t0.StringType;
        if(A.areEqual(t09.getName(), s)) {
            return t09;
        }
        t0 t010 = t0.StringArrayType;
        if(A.areEqual(t010.getName(), s)) {
            return t010;
        }
        t0 t011 = t0.StringListType;
        if(A.areEqual(t011.getName(), s)) {
            return t011;
        }
        t0 t012 = t0.FloatType;
        if(A.areEqual(t012.getName(), s)) {
            return t012;
        }
        t0 t013 = t0.FloatArrayType;
        if(A.areEqual(t013.getName(), s)) {
            return t013;
        }
        t0 t014 = t0.FloatListType;
        if(A.areEqual(t014.getName(), s)) {
            return t014;
        }
        t0 t015 = t0.ReferenceType;
        if(A.areEqual(t015.getName(), s)) {
            return t015;
        }
        if(s != null && s.length() != 0) {
            try {
                String s2 = !N.startsWith$default(s, ".", false, 2, null) || s1 == null ? s : s1 + s;
                boolean z = N.endsWith$default(s, "[]", false, 2, null);
                if(z) {
                    s2 = s2.substring(0, s2.length() - 2);
                    A.checkNotNullExpressionValue(s2, "substring(...)");
                }
                Class class0 = Class.forName(s2);
                A.checkNotNullExpressionValue(class0, "clazz");
                t0 t016 = this.parseSerializableOrParcelableType$navigation_common_release(class0, z);
                if(t016 == null) {
                    throw new IllegalArgumentException((s2 + " is not Serializable or Parcelable.").toString());
                }
                return t016;
            }
            catch(ClassNotFoundException classNotFoundException0) {
            }
            throw new RuntimeException(classNotFoundException0);
        }
        return t09;
    }

    public final t0 inferFromValue(String s) {
        A.checkNotNullParameter(s, "value");
        try {
            t0.IntType.parseValue(s);
            A.checkNotNull(t0.IntType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.IntType;
        }
        catch(IllegalArgumentException unused_ex) {
            try {
                t0.LongType.parseValue(s);
                A.checkNotNull(t0.LongType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return t0.LongType;
            }
            catch(IllegalArgumentException unused_ex) {
                try {
                    t0.FloatType.parseValue(s);
                    A.checkNotNull(t0.FloatType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                    return t0.FloatType;
                }
                catch(IllegalArgumentException unused_ex) {
                    try {
                        t0.BoolType.parseValue(s);
                        A.checkNotNull(t0.BoolType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return t0.BoolType;
                    }
                    catch(IllegalArgumentException unused_ex) {
                        A.checkNotNull(t0.StringType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                        return t0.StringType;
                    }
                }
            }
        }
    }

    public final t0 inferFromValueType(Object object0) {
        if(object0 instanceof Integer) {
            A.checkNotNull(t0.IntType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.IntType;
        }
        if(object0 instanceof int[]) {
            A.checkNotNull(t0.IntArrayType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.IntArrayType;
        }
        if(object0 instanceof Long) {
            A.checkNotNull(t0.LongType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.LongType;
        }
        if(object0 instanceof long[]) {
            A.checkNotNull(t0.LongArrayType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.LongArrayType;
        }
        if(object0 instanceof Float) {
            A.checkNotNull(t0.FloatType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.FloatType;
        }
        if(object0 instanceof float[]) {
            A.checkNotNull(t0.FloatArrayType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.FloatArrayType;
        }
        if(object0 instanceof Boolean) {
            A.checkNotNull(t0.BoolType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.BoolType;
        }
        if(object0 instanceof boolean[]) {
            A.checkNotNull(t0.BoolArrayType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            return t0.BoolArrayType;
        }
        if(!(object0 instanceof String) && object0 != null) {
            if(object0 instanceof Object[] && ((Object[])object0) instanceof String[]) {
                A.checkNotNull(t0.StringArrayType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return t0.StringArrayType;
            }
            if(object0.getClass().isArray()) {
                Class class0 = object0.getClass().getComponentType();
                A.checkNotNull(class0);
                if(Parcelable.class.isAssignableFrom(class0)) {
                    Class class1 = object0.getClass().getComponentType();
                    A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new p0(class1);
                }
            }
            if(object0.getClass().isArray()) {
                Class class2 = object0.getClass().getComponentType();
                A.checkNotNull(class2);
                if(Serializable.class.isAssignableFrom(class2)) {
                    Class class3 = object0.getClass().getComponentType();
                    A.checkNotNull(class3, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    return new r0(class3);
                }
            }
            if(object0 instanceof Parcelable) {
                return new q0(object0.getClass());
            }
            if(object0 instanceof Enum) {
                return new o0(object0.getClass());
            }
            if(!(object0 instanceof Serializable)) {
                throw new IllegalArgumentException("Object of type " + object0.getClass().getName() + " is not supported for navigation arguments.");
            }
            return new s0(object0.getClass());
        }
        A.checkNotNull(t0.StringType, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
        return t0.StringType;
    }

    public final t0 parseSerializableOrParcelableType$navigation_common_release(Class class0, boolean z) {
        A.checkNotNullParameter(class0, "clazz");
        if(Parcelable.class.isAssignableFrom(class0)) {
            return z ? new p0(class0) : new q0(class0);
        }
        if(Enum.class.isAssignableFrom(class0) && !z) {
            return new o0(class0);
        }
        if(Serializable.class.isAssignableFrom(class0)) {
            return z ? new r0(class0) : new s0(class0);
        }
        return null;
    }
}

