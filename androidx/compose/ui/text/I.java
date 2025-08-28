package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i implements CharSequence {
    public static final int $stable;
    public static final f Companion;
    public final String b;
    public final List c;
    public final List d;
    public final List e;
    public static final androidx.compose.runtime.saveable.i f;

    static {
        i.Companion = new f(null);
        i.f = Q.getAnnotatedStringSaver();
    }

    public i(String s, List list0, List list1) {
        Collection collection0 = list0;
        if(collection0.isEmpty()) {
            collection0 = null;
        }
        Collection collection1 = list1;
        if(collection1.isEmpty()) {
            collection1 = null;
        }
        this(s, ((List)collection0), ((List)collection1), null);
    }

    public i(String s, List list0, List list1, int v, s s1) {
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 4) != 0) {
            list1 = h0.emptyList();
        }
        this(s, list0, list1);
    }

    public i(String s, List list0, List list1, List list2) {
        super();
        this.b = s;
        this.c = list0;
        this.d = list1;
        this.e = list2;
        if(list1 != null) {
            List list3 = s0.sortedWith(list1, new h());
            if(list3 != null) {
                int v = list3.size();
                int v1 = -1;
                for(int v2 = 0; v2 < v; ++v2) {
                    g g0 = (g)list3.get(v2);
                    if(g0.getStart() < v1) {
                        throw new IllegalArgumentException("ParagraphStyle should not overlap");
                    }
                    if(g0.getEnd() > this.b.length()) {
                        throw new IllegalArgumentException(("ParagraphStyle range [" + g0.getStart() + ", " + g0.getEnd() + ") is out of boundary").toString());
                    }
                    v1 = g0.getEnd();
                }
            }
        }
    }

    public i(String s, List list0, List list1, List list2, int v, s s1) {
        if((v & 2) != 0) {
            list0 = null;
        }
        if((v & 4) != 0) {
            list1 = null;
        }
        if((v & 8) != 0) {
            list2 = null;
        }
        this(s, list0, list1, list2);
    }

    public static final androidx.compose.runtime.saveable.i access$getSaver$cp() {
        return i.f;
    }

    @Override
    public final char charAt(int v) {
        return this.get(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(!A.areEqual(this.b, ((i)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((i)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((i)object0).d) ? A.areEqual(this.e, ((i)object0).e) : false;
    }

    public char get(int v) {
        return this.b.charAt(v);
    }

    public final List getAnnotations$ui_text_release() {
        return this.e;
    }

    public int getLength() {
        return this.b.length();
    }

    public final List getLinkAnnotations(int v, int v1) {
        List list1;
        List list0 = this.e;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = list0.get(v3);
                g g0 = (g)object0;
                if(g0.getItem() instanceof r && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    list1.add(object0);
                }
            }
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return list1;
    }

    public final List getParagraphStyles() {
        return this.d == null ? h0.emptyList() : this.d;
    }

    public final List getParagraphStylesOrNull$ui_text_release() {
        return this.d;
    }

    public final List getSpanStyles() {
        return this.c == null ? h0.emptyList() : this.c;
    }

    public final List getSpanStylesOrNull$ui_text_release() {
        return this.c;
    }

    public final List getStringAnnotations(int v, int v1) {
        List list1;
        List list0 = this.e;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = list0.get(v3);
                g g0 = (g)object0;
                if(g0.getItem() instanceof String && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    list1.add(object0);
                }
            }
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return list1;
    }

    public final List getStringAnnotations(String s, int v, int v1) {
        List list1;
        List list0 = this.e;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = list0.get(v3);
                g g0 = (g)object0;
                if(g0.getItem() instanceof String && A.areEqual(s, g0.getTag()) && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    list1.add(object0);
                }
            }
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return list1;
    }

    public final String getText() {
        return this.b;
    }

    public final List getTtsAnnotations(int v, int v1) {
        List list1;
        List list0 = this.e;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = list0.get(v3);
                g g0 = (g)object0;
                if(g0.getItem() instanceof n0 && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    list1.add(object0);
                }
            }
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return list1;
    }

    @kotlin.f
    public final List getUrlAnnotations(int v, int v1) {
        List list1;
        List list0 = this.e;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = list0.get(v3);
                g g0 = (g)object0;
                if(g0.getItem() instanceof o0 && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    list1.add(object0);
                }
            }
        }
        A.checkNotNull(list1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return list1;
    }

    public final boolean hasEqualAnnotations(i i0) {
        return A.areEqual(this.e, i0.e);
    }

    public final boolean hasLinkAnnotations(int v, int v1) {
        List list0 = this.e;
        if(list0 != null) {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                g g0 = (g)list0.get(v3);
                if(g0.getItem() instanceof r && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasStringAnnotations(String s, int v, int v1) {
        List list0 = this.e;
        if(list0 != null) {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                g g0 = (g)list0.get(v3);
                if(g0.getItem() instanceof String && A.areEqual(s, g0.getTag()) && AnnotatedStringKt.intersect(v, v1, g0.getStart(), g0.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        int v1 = 0;
        int v2 = this.c == null ? 0 : this.c.hashCode();
        int v3 = this.d == null ? 0 : this.d.hashCode();
        List list0 = this.e;
        if(list0 != null) {
            v1 = list0.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public final int length() {
        return this.getLength();
    }

    public final i plus(i i0) {
        e e0 = new e(this);
        e0.append(i0);
        return e0.toAnnotatedString();
    }

    public i subSequence(int v, int v1) {
        if(v > v1) {
            throw new IllegalArgumentException(("start (" + v + ") should be less or equal to end (" + v1 + ')').toString());
        }
        String s = this.b;
        if(v == 0 && v1 == s.length()) {
            return this;
        }
        String s1 = s.substring(v, v1);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        return new i(s1, AnnotatedStringKt.access$filterRanges(this.c, v, v1), AnnotatedStringKt.access$filterRanges(this.d, v, v1), AnnotatedStringKt.access$filterRanges(this.e, v, v1));
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        return this.subSequence(v, v1);
    }

    public final i subSequence-5zc-tL8(long v) {
        return this.subSequence(androidx.compose.ui.text.h0.getMin-impl(v), androidx.compose.ui.text.h0.getMax-impl(v));
    }

    @Override
    public String toString() {
        return this.b;
    }
}

