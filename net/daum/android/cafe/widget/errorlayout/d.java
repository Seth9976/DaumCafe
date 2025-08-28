package net.daum.android.cafe.widget.errorlayout;

import android.view.View.OnClickListener;
import android.view.View;
import j4.v;
import java.util.ArrayList;
import java.util.List;
import okio.V;

public abstract class d {
    public static View a(c c0, int v, View.OnClickListener view$OnClickListener0) {
        return c0.addDescription(v).addBackButton(view$OnClickListener0).build();
    }

    public static Object b(ArrayList arrayList0, int v) {
        return arrayList0.get(arrayList0.size() - v);
    }

    public static String c(String s, float f, String s1) [...] // Inlined contents

    public static String d(StringBuilder stringBuilder0, List list0, String s) {
        stringBuilder0.append(list0);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public static String e(V v0, String s) [...] // Inlined contents

    public static StringBuilder f(int v, String s, String s1) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(v);
        stringBuilder0.append(s1);
        return stringBuilder0;
    }

    public static void g(int v, String s, String s1) {
        v.w(s1, s + v);
    }
}

