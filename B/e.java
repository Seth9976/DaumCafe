package B;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.I;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import j4.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public abstract class e {
    public static void A(b b0, long v) {
        b0.getCanvas().restore();
        b0.setSize-uvyYCjk(v);
    }

    public static void B(f f0, s s0, w w0, s s1, int v) {
        Updater.set-impl(s0, w0, f0.getSetModifier());
        s1.startReplaceGroup(v);
    }

    public static void C(String s, String s1, String s2) {
        v.w(s2, s + s1);
    }

    public static void D(StringBuilder stringBuilder0, int v, String s, int v1, String s1) {
        stringBuilder0.append(v);
        stringBuilder0.append(s);
        stringBuilder0.append(v1);
        stringBuilder0.append(s1);
    }

    public static int a(float f, int v, int v1) {
        return (Float.hashCode(f) + v) * v1;
    }

    public static int b(int v, int v1, l l0) {
        return (l0.hashCode() + v) * v1;
    }

    public static int c(a a0, int v, int v1) {
        return (a0.hashCode() + v) * v1;
    }

    public static int d(m0 m00, long v, ArrayList arrayList0, int v1, int v2) {
        arrayList0.add(m00.measure-BRTryo0(v));
        return v1 + v2;
    }

    public static long e(long v, long v1) {
        return v * v1;
    }

    public static I f(V v0, s s0) {
        I i0 = new I(v0);
        s0.updateRememberedValue(i0);
        return i0;
    }

    public static Integer g(f f0, s s0, w w0, int v) {
        Updater.set-impl(s0, w0, f0.getSetModifier());
        return v;
    }

    public static String h(float f, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(f);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static String i(int v, int v1, String s, String s1, String s2) [...] // Inlined contents

    public static String j(int v, String s) [...] // Inlined contents

    public static String k(int v, String s, String s1) [...] // Inlined contents

    public static String l(int v, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(v);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static String m(long v, String s) {
        return s + v;
    }

    public static String n(long v, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(v);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static String o(String s, String s1, String s2) [...] // Inlined contents

    public static String p(String s, List list0, String s1) [...] // Inlined contents

    public static String q(StringBuilder stringBuilder0, float f, char c) {
        stringBuilder0.append(f);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static String r(StringBuilder stringBuilder0, int v, char c) {
        stringBuilder0.append(v);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static String s(StringBuilder stringBuilder0, boolean z, char c) {
        stringBuilder0.append(z);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static StringBuilder t(int v, int v1, String s, String s1, String s2) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(v);
        stringBuilder0.append(s1);
        stringBuilder0.append(v1);
        stringBuilder0.append(s2);
        return stringBuilder0;
    }

    public static StringBuilder u(CharSequence charSequence0, String s, l l0, String s1, CharSequence charSequence1) {
        A.checkNotNullParameter(charSequence0, s);
        A.checkNotNullParameter(l0, s1);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(charSequence1);
        return stringBuilder0;
    }

    public static StringBuilder v(CharSequence charSequence0, String s, p p0, String s1, CharSequence charSequence1) {
        A.checkNotNullParameter(charSequence0, s);
        A.checkNotNullParameter(p0, s1);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(charSequence1);
        return stringBuilder0;
    }

    public static StringBuilder w(String s, int v, String s1, String s2, String s3) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(v);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        stringBuilder0.append(s3);
        return stringBuilder0;
    }

    public static StringBuilder x(String s, String s1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        return stringBuilder0;
    }

    public static StringBuilder y(String s, String s1, String s2) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        return stringBuilder0;
    }

    public static void z(int v, HashMap hashMap0, String s, int v1, String s1) {
        hashMap0.put(s, v);
        hashMap0.put(s1, v1);
    }
}

