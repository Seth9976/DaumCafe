package com.google.common.base;

import U7.l;
import U7.p;
import V5.d;
import Y5.b;
import android.content.Context;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import com.kakao.keditor.Keditor;
import dagger.internal.e;
import f1.a;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.w;
import kotlin.sequences.t;
import kotlinx.coroutines.flow.j;
import m8.c;
import net.daum.android.cafe.E;
import net.daum.android.cafe.model.RequestResult.Companion.resultCodeMap.1;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;
import x8.i;

public abstract class z {
    public static boolean A(p p0, o o0, int v) {
        p0.invoke(o0, v);
        return false;
    }

    public static boolean B(s s0) {
        s0.endReplaceGroup();
        s0.endNode();
        return false;
    }

    public static boolean C(c c0, int v, String s) {
        Boolean boolean0 = c0.get(v);
        A.checkNotNullExpressionValue(boolean0, s);
        return boolean0.booleanValue();
    }

    public static float a(float f, float f1, float f2, float f3) [...] // Inlined contents

    public static int b(a a0, int v, int v1) {
        return (a0.hashCode() + v) * v1;
    }

    public static int c(OffsetDateTime offsetDateTime0, int v, int v1) {
        return (offsetDateTime0.hashCode() + v) * v1;
    }

    public static int d(OcafeImage ocafeImage0, int v, int v1) {
        return (ocafeImage0.hashCode() + v) * v1;
    }

    public static p e(f f0, o o0, n0 n00, o o1, F f1) {
        Updater.set-impl(o0, n00, f0.getSetMeasurePolicy());
        Updater.set-impl(o1, f1, f0.getSetResolvedCompositionLocals());
        return f0.getSetCompositeKeyHash();
    }

    public static d f(int v, V5.c c0) {
        return c0.withProperty(b.builder().tag(v).build()).build();
    }

    public static e g(net.daum.android.cafe.F f0, int v) {
        return dagger.internal.a.provider(new E(f0, v));
    }

    public static Object h(Keditor keditor0, Integer integer0) {
        Object object0 = keditor0.getLocalConfigs().get(integer0);
        A.checkNotNull(object0);
        return object0;
    }

    public static Object i(CharSequence charSequence0, int v, l l0) {
        return l0.invoke(Character.valueOf(charSequence0.charAt(v)));
    }

    public static String j(int v, int v1, String s) [...] // Inlined contents

    public static String k(int v, String s, String s1) {
        return s + s1;
    }

    public static String l(StringBuilder stringBuilder0, boolean z, String s) {
        stringBuilder0.append(z);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static String m(Locale locale0, String s, String s1, Locale locale1, String s2) {
        A.checkNotNullExpressionValue(locale0, s);
        String s3 = s1.toLowerCase(locale1);
        A.checkNotNullExpressionValue(s3, s2);
        return s3;
    }

    public static StringBuilder n(String s, long v, String s1, String s2) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(v);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        return stringBuilder0;
    }

    public static StringBuilder o(String s, i i0, String s1) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(i0);
        stringBuilder0.append(s1);
        return stringBuilder0;
    }

    public static ArrayList p(LinkedHashMap linkedHashMap0, Object object0) {
        ArrayList arrayList0 = new ArrayList();
        linkedHashMap0.put(object0, arrayList0);
        return arrayList0;
    }

    public static Iterator q(Iterable iterable0, String s, l l0, String s1) {
        A.checkNotNullParameter(iterable0, s);
        A.checkNotNullParameter(l0, s1);
        return iterable0.iterator();
    }

    public static Iterator r(t t0, String s, l l0, String s1) {
        A.checkNotNullParameter(t0, s);
        A.checkNotNullParameter(l0, s1);
        return t0.iterator();
    }

    public static KotlinNothingValueException s() {
        j.noImpl();
        return new KotlinNothingValueException();
    }

    public static w t(Class class0, String s, String s1, int v) {
        return G.property1(new PropertyReference1Impl(class0, s, s1, v));
    }

    public static net.daum.android.cafe.widget.cafelayout.navigationbar.d u(Context context0, String s, Context context1, net.daum.android.cafe.widget.cafelayout.navigationbar.e e0, g g0) {
        A.checkNotNullParameter(context0, s);
        return new net.daum.android.cafe.widget.cafelayout.navigationbar.d(context1, e0, g0);
    }

    public static net.daum.android.cafe.widget.errorlayout.c v(Context context0, String s, Context context1) {
        A.checkNotNullParameter(context0, s);
        return new net.daum.android.cafe.widget.errorlayout.c(context1);
    }

    public static void w(int v, s s0, int v1, p p0) {
        s0.updateRememberedValue(v);
        s0.apply(v1, p0);
    }

    public static void x(int v, RequestResult.Companion.resultCodeMap.1 requestResult$Companion$resultCodeMap$10, String s, int v1, String s1) {
        requestResult$Companion$resultCodeMap$10.put(v, s);
        requestResult$Companion$resultCodeMap$10.put(v1, s1);
    }

    public static void y(Object object0) {
        if(object0 != null) {
            throw new ClassCastException();
        }
    }

    public static void z(StringBuilder stringBuilder0, String s, String s1, String s2, String s3) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        stringBuilder0.append(s3);
    }
}

