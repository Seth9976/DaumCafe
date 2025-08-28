package androidx.compose.ui.contentcapture;

import android.os.Bundle;
import android.os.Parcel;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.node.LayoutNode;
import androidx.fragment.app.J;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.Y3;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.m;

public abstract class a {
    public static void A(int v, String s, String s1, String s2, StringBuilder stringBuilder0) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(v);
        stringBuilder0.append(s2);
    }

    public static void B(Parcel parcel0, int v, Boolean boolean0) {
        parcel0.writeInt(v);
        parcel0.writeInt(((int)boolean0.booleanValue()));
    }

    public static void C(Y3 y30) {
        if(y30 != null) {
            throw new ClassCastException();
        }
    }

    public static String D(String s, String s1) [...] // Inlined contents

    public static float a(float f, float f1, float f2, float f3) [...] // Inlined contents

    public static int b(int v, int v1, int v2, int v3) [...] // Inlined contents

    public static int c(int v, int v1, long v2) {
        return (Long.hashCode(v2) + v) * v1;
    }

    public static int d(int v, String s) {
        return String.valueOf(s).length() + v;
    }

    public static int e(LayoutNode layoutNode0) {
        return layoutNode0.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release();
    }

    public static Object f(Bundle bundle0, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(bundle0, s);
        A.checkNotNullParameter(s1, s2);
        return bundle0.get(s3);
    }

    public static Object g(e e0, int v) {
        return e0.removeAt(e0.getSize() - v);
    }

    public static String h(char c, String s, String s1) [...] // Inlined contents

    public static String i(int v, String s, String s1, String s2) [...] // Inlined contents

    public static String j(long v, String s, String s1) {
        return s + v + s1;
    }

    public static String k(RecyclerView recyclerView0, StringBuilder stringBuilder0) {
        stringBuilder0.append(recyclerView0.exceptionLabel());
        return stringBuilder0.toString();
    }

    public static String l(Class class0, String s) [...] // Inlined contents

    public static String m(Object object0, String s) [...] // Inlined contents

    public static String n(String s, int v, String s1, String s2, String s3) [...] // Inlined contents

    public static String o(String s, J j0, String s1) [...] // Inlined contents

    public static String p(String s, String s1) [...] // Inlined contents

    public static String q(String s, String s1, String s2, String s3) [...] // Inlined contents

    public static String r(String s, String s1, String s2, String s3, String s4) [...] // Inlined contents

    public static String s(StringBuilder stringBuilder0, String s, String s1, String s2) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        return stringBuilder0.toString();
    }

    public static String t(StringBuilder stringBuilder0, String s, String s1, String s2, String s3) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        stringBuilder0.append(s3);
        return stringBuilder0.toString();
    }

    public static String u(StringBuilder stringBuilder0, List list0, char c) {
        stringBuilder0.append(list0);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static StringBuilder v(String s, int v, String s1, String s2, String s3) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        stringBuilder0.append(v);
        stringBuilder0.append(s3);
        return stringBuilder0;
    }

    public static StringBuilder w(String s, String s1, String s2, String s3, String s4) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        stringBuilder0.append(s3);
        stringBuilder0.append(s4);
        return stringBuilder0;
    }

    public static KotlinNothingValueException x(int v, String s) {
        B1.a.throwSQLiteException(v, s);
        return new KotlinNothingValueException();
    }

    public static KotlinNothingValueException y(String s) {
        W.a.throwIllegalStateExceptionForNullCheck(s);
        return new KotlinNothingValueException();
    }

    public static m z(Class class0, String s, String s1, int v) {
        return G.mutableProperty1(new MutablePropertyReference1Impl(class0, s, s1, v));
    }
}

