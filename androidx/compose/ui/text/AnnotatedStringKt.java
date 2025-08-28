package androidx.compose.ui.text;

import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class AnnotatedStringKt {
    public static final i a;

    static {
        AnnotatedStringKt.a = new i("", null, null, 6, null);
    }

    public static final i AnnotatedString(String s, C c0) {
        return new i(s, h0.emptyList(), f0.listOf(new g(c0, 0, s.length())));
    }

    public static final i AnnotatedString(String s, S s1, C c0) {
        List list0 = f0.listOf(new g(s1, 0, s.length()));
        return c0 == null ? new i(s, list0, h0.emptyList()) : new i(s, list0, f0.listOf(new g(c0, 0, s.length())));
    }

    public static i AnnotatedString$default(String s, S s1, C c0, int v, Object object0) {
        if((v & 4) != 0) {
            c0 = null;
        }
        return AnnotatedStringKt.AnnotatedString(s, s1, c0);
    }

    public static final List a(i i0, int v, int v1) {
        if(v == v1) {
            return null;
        }
        List list0 = i0.getSpanStylesOrNull$ui_text_release();
        if(list0 == null) {
            return null;
        }
        if(v == 0 && v1 >= i0.getText().length()) {
            return list0;
        }
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v2 = list0.size();
        for(int v4 = 0; v4 < v2; ++v4) {
            Object object0 = list0.get(v4);
            if(AnnotatedStringKt.intersect(v, v1, ((g)object0).getStart(), ((g)object0).getEnd())) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList(arrayList0.size());
        int v5 = arrayList0.size();
        for(int v3 = 0; v3 < v5; ++v3) {
            g g0 = (g)arrayList0.get(v3);
            list1.add(new g(g0.getItem(), B.coerceIn(g0.getStart(), v, v1) - v, B.coerceIn(g0.getEnd(), v, v1) - v));
        }
        return list1;
    }

    public static final List access$filterRanges(List list0, int v, int v1) {
        if(v > v1) {
            throw new IllegalArgumentException(("start (" + v + ") should be less than or equal to end (" + v1 + ')').toString());
        }
        if(list0 != null) {
            ArrayList arrayList0 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v4 = 0; v4 < v2; ++v4) {
                Object object0 = list0.get(v4);
                if(AnnotatedStringKt.intersect(v, v1, ((g)object0).getStart(), ((g)object0).getEnd())) {
                    arrayList0.add(object0);
                }
            }
            ArrayList arrayList1 = new ArrayList(arrayList0.size());
            int v5 = arrayList0.size();
            for(int v3 = 0; v3 < v5; ++v3) {
                g g0 = (g)arrayList0.get(v3);
                arrayList1.add(new g(g0.getItem(), Math.max(v, g0.getStart()) - v, Math.min(v1, g0.getEnd()) - v, g0.getTag()));
            }
            if(!arrayList1.isEmpty()) {
                return arrayList1;
            }
        }
        return null;
    }

    public static final List access$getLocalAnnotations(i i0, int v, int v1) {
        List list0 = null;
        if(v != v1) {
            List list1 = i0.getAnnotations$ui_text_release();
            if(list1 != null) {
                if(v == 0 && v1 >= i0.getText().length()) {
                    return list1;
                }
                ArrayList arrayList0 = new ArrayList(list1.size());
                int v2 = list1.size();
                for(int v4 = 0; v4 < v2; ++v4) {
                    Object object0 = list1.get(v4);
                    if(AnnotatedStringKt.intersect(v, v1, ((g)object0).getStart(), ((g)object0).getEnd())) {
                        arrayList0.add(object0);
                    }
                }
                list0 = new ArrayList(arrayList0.size());
                int v5 = arrayList0.size();
                for(int v3 = 0; v3 < v5; ++v3) {
                    g g0 = (g)arrayList0.get(v3);
                    ((ArrayList)list0).add(new g(g0.getItem(), B.coerceIn(g0.getStart(), v, v1) - v, B.coerceIn(g0.getEnd(), v, v1) - v, g0.getTag()));
                }
            }
        }
        return list0;
    }

    public static final List access$getLocalParagraphStyles(i i0, int v, int v1) {
        List list0 = null;
        if(v != v1) {
            List list1 = i0.getParagraphStylesOrNull$ui_text_release();
            if(list1 != null) {
                if(v == 0 && v1 >= i0.getText().length()) {
                    return list1;
                }
                ArrayList arrayList0 = new ArrayList(list1.size());
                int v2 = list1.size();
                for(int v4 = 0; v4 < v2; ++v4) {
                    Object object0 = list1.get(v4);
                    if(AnnotatedStringKt.intersect(v, v1, ((g)object0).getStart(), ((g)object0).getEnd())) {
                        arrayList0.add(object0);
                    }
                }
                list0 = new ArrayList(arrayList0.size());
                int v5 = arrayList0.size();
                for(int v3 = 0; v3 < v5; ++v3) {
                    g g0 = (g)arrayList0.get(v3);
                    ((ArrayList)list0).add(new g(g0.getItem(), B.coerceIn(g0.getStart(), v, v1) - v, B.coerceIn(g0.getEnd(), v, v1) - v));
                }
            }
        }
        return list0;
    }

    public static final i access$substringWithoutParagraphStyles(i i0, int v, int v1) {
        if(v != v1) {
            String s = i0.getText().substring(v, v1);
            A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
            return new i(s, AnnotatedStringKt.a(i0, v, v1), null, null, 12, null);
        }
        return new i("", AnnotatedStringKt.a(i0, v, v1), null, null, 12, null);
    }

    public static final i buildAnnotatedString(l l0) {
        e e0 = new e(0, 1, null);
        l0.invoke(e0);
        return e0.toAnnotatedString();
    }

    public static final i capitalize(i i0, f0.g g0) {
        return JvmAnnotatedString_jvmKt.transform(i0, new q(g0) {
            final f0.g $localeList;

            {
                this.$localeList = g0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((String)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
            }

            public final String invoke(String s, int v, int v1) {
                if(v == 0) {
                    String s1 = s.substring(0, v1);
                    A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                    return T.capitalize(s1, this.$localeList);
                }
                String s2 = s.substring(v, v1);
                A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
                return s2;
            }
        });
    }

    public static i capitalize$default(i i0, f0.g g0, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = f0.g.Companion.getCurrent();
        }
        return AnnotatedStringKt.capitalize(i0, g0);
    }

    public static final boolean contains(int v, int v1, int v2, int v3) {
        if(v <= v2 && v3 <= v1) {
            return v1 == v3 ? (v2 == v3 ? 1 : 0) == (v == v1 ? 1 : 0) : true;
        }
        return false;
    }

    public static final i decapitalize(i i0, f0.g g0) {
        return JvmAnnotatedString_jvmKt.transform(i0, new q(g0) {
            final f0.g $localeList;

            {
                this.$localeList = g0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((String)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
            }

            public final String invoke(String s, int v, int v1) {
                if(v == 0) {
                    String s1 = s.substring(0, v1);
                    A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                    return T.decapitalize(s1, this.$localeList);
                }
                String s2 = s.substring(v, v1);
                A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
                return s2;
            }
        });
    }

    public static i decapitalize$default(i i0, f0.g g0, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = f0.g.Companion.getCurrent();
        }
        return AnnotatedStringKt.decapitalize(i0, g0);
    }

    public static final i emptyAnnotatedString() {
        return AnnotatedStringKt.a;
    }

    // 去混淆评级： 低(20)
    public static final boolean intersect(int v, int v1, int v2, int v3) {
        return Math.max(v, v2) < Math.min(v1, v3) || AnnotatedStringKt.contains(v, v1, v2, v3) || AnnotatedStringKt.contains(v2, v3, v, v1);
    }

    public static final List mapEachParagraphStyle(i i0, C c0, p p0) {
        List list0 = AnnotatedStringKt.normalizedParagraphStyles(i0, c0);
        List list1 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = (g)list0.get(v1);
            list1.add(p0.invoke(AnnotatedStringKt.access$substringWithoutParagraphStyles(i0, g0.getStart(), g0.getEnd()), g0));
        }
        return list1;
    }

    public static final List normalizedParagraphStyles(i i0, C c0) {
        int v = i0.getText().length();
        List list0 = i0.getParagraphStylesOrNull$ui_text_release() == null ? h0.emptyList() : i0.getParagraphStylesOrNull$ui_text_release();
        List list1 = new ArrayList();
        int v1 = list0.size();
        int v2 = 0;
        int v3;
        for(v3 = 0; v2 < v1; v3 = v5) {
            g g0 = (g)list0.get(v2);
            C c1 = (C)g0.component1();
            int v4 = g0.component2();
            int v5 = g0.component3();
            if(v4 != v3) {
                list1.add(new g(c0, v3, v4));
            }
            list1.add(new g(c0.merge(c1), v4, v5));
            ++v2;
        }
        if(v3 != v) {
            list1.add(new g(c0, v3, v));
        }
        if(list1.isEmpty()) {
            list1.add(new g(c0, 0, 0));
        }
        return list1;
    }

    public static final i toLowerCase(i i0, f0.g g0) {
        return JvmAnnotatedString_jvmKt.transform(i0, new q(g0) {
            final f0.g $localeList;

            {
                this.$localeList = g0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((String)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
            }

            public final String invoke(String s, int v, int v1) {
                String s1 = s.substring(v, v1);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                return T.toLowerCase(s1, this.$localeList);
            }
        });
    }

    public static i toLowerCase$default(i i0, f0.g g0, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = f0.g.Companion.getCurrent();
        }
        return AnnotatedStringKt.toLowerCase(i0, g0);
    }

    public static final i toUpperCase(i i0, f0.g g0) {
        return JvmAnnotatedString_jvmKt.transform(i0, new q(g0) {
            final f0.g $localeList;

            {
                this.$localeList = g0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((String)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
            }

            public final String invoke(String s, int v, int v1) {
                String s1 = s.substring(v, v1);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                return T.toUpperCase(s1, this.$localeList);
            }
        });
    }

    public static i toUpperCase$default(i i0, f0.g g0, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = f0.g.Companion.getCurrent();
        }
        return AnnotatedStringKt.toUpperCase(i0, g0);
    }

    public static final Object withAnnotation(e e0, n0 n00, l l0) {
        Object object0;
        int v = e0.pushTtsAnnotation(n00);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }

    @f
    public static final Object withAnnotation(e e0, o0 o00, l l0) {
        Object object0;
        int v = e0.pushUrlAnnotation(o00);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }

    public static final Object withAnnotation(e e0, String s, String s1, l l0) {
        Object object0;
        int v = e0.pushStringAnnotation(s, s1);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }

    public static final Object withLink(e e0, r r0, l l0) {
        Object object0;
        int v = e0.pushLink(r0);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }

    public static final Object withStyle(e e0, C c0, l l0) {
        Object object0;
        int v = e0.pushStyle(c0);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }

    public static final Object withStyle(e e0, S s0, l l0) {
        Object object0;
        int v = e0.pushStyle(s0);
        try {
            object0 = l0.invoke(e0);
        }
        catch(Throwable throwable0) {
            e0.pop(v);
            throw throwable0;
        }
        e0.pop(v);
        return object0;
    }
}

