package androidx.compose.animation;

import U7.p;
import Z7.B;
import androidx.compose.runtime.T0;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.C;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.platform.w1;
import g0.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.collections.F0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;

public abstract class j0 {
    public static boolean A(p p0, s s0, Integer integer0) {
        p0.invoke(s0, integer0);
        s0.endNode();
        return false;
    }

    public static boolean B(s s0) {
        s0.endNode();
        s0.endNode();
        return false;
    }

    public static int C(N0 n00, int v, int v1) {
        return (v - n00.getWidth()) / v1;
    }

    public static void D(int v, String s, String s1, String s2, StringBuilder stringBuilder0) {
        stringBuilder0.append(v);
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        T0.throwIllegalStateException(stringBuilder0.toString());
    }

    public static float a(float f, float f1, float f2, float f3) [...] // Inlined contents

    public static int b(float f, int v, int v1) {
        return (j.hashCode-impl(f) + v) * v1;
    }

    public static int c(int v, int v1, int v2) {
        return (v + v1) * v2;
    }

    public static int d(int v, int v1, long v2) {
        return (b0.hashCode-impl(v2) + v) * v1;
    }

    public static int e(int v, int v1, String s) {
        return (s.hashCode() + v) * v1;
    }

    public static int f(int v, int v1, boolean z) {
        return (Boolean.hashCode(z) + v) * v1;
    }

    public static int g(N0 n00, int v, int v1) {
        return (v - n00.getHeight()) / v1;
    }

    public static int h(Iterable iterable0, int v, int v1) {
        return B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(iterable0, v)), v1);
    }

    public static int i(List list0, int v, int v1) {
        return (list0.hashCode() + v) * v1;
    }

    public static w1 j(float f, w1 w10, String s, androidx.compose.ui.platform.N0 n00) {
        w10.set(s, j.box-impl(f));
        return n00.getProperties();
    }

    public static w1 k(boolean z, w1 w10, String s, androidx.compose.ui.platform.N0 n00) {
        w10.set(s, Boolean.valueOf(z));
        return n00.getProperties();
    }

    public static Object l(int v, List list0) {
        return list0.get(list0.size() - v);
    }

    public static String m(int v, int v1, String s, String s1) [...] // Inlined contents

    public static String n(int v, String s, String s1, Object[] arr_object) {
        String s2 = String.format(s, Arrays.copyOf(arr_object, v));
        A.checkNotNullExpressionValue(s2, s1);
        return s2;
    }

    public static String o(String s, int v, char c) [...] // Inlined contents

    public static String p(String s, String s1, String s2) [...] // Inlined contents

    public static String q(StringBuilder stringBuilder0, String s, char c) {
        stringBuilder0.append(s);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static String r(StringBuilder stringBuilder0, String s, String s1) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        return stringBuilder0.toString();
    }

    public static StringBuilder s(String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        return stringBuilder0;
    }

    public static StringBuilder t(String s, String s1) {
        A.checkNotNullExpressionValue(s, s1);
        return new StringBuilder();
    }

    public static ArrayList u(Map map0, Object object0) {
        ArrayList arrayList0 = new ArrayList();
        map0.put(object0, arrayList0);
        return arrayList0;
    }

    public static KotlinNothingValueException v() {
        C.unsupported();
        return new KotlinNothingValueException();
    }

    public static void w(float f, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(j.toString-impl(f));
        stringBuilder0.append(s);
    }

    public static void x(int v, p p0, s s0) {
        p0.invoke(s0, v);
        s0.endNode();
    }

    public static void y(int v, String s, String s1, String s2, StringBuilder stringBuilder0) {
        stringBuilder0.append(v);
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
    }

    public static void z(long v, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(b0.toString-impl(v));
        stringBuilder0.append(s);
    }
}

