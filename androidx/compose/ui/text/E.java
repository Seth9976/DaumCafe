package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class e implements Appendable {
    public static final int $stable = 8;
    public final StringBuilder b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;

    public e() {
        this(0, 1, null);
    }

    public e(int v) {
        super();
        this.b = new StringBuilder(v);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public e(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 16;
        }
        this(v);
    }

    public e(i i0) {
        this(0, 1, null);
        this.append(i0);
    }

    public e(String s) {
        this(0, 1, null);
        this.append(s);
    }

    public final void addLink(p p0, int v, int v1) {
        d d0 = new d(p0, v, v1, null, 8, null);
        this.e.add(d0);
    }

    public final void addLink(q q0, int v, int v1) {
        d d0 = new d(q0, v, v1, null, 8, null);
        this.e.add(d0);
    }

    public final void addStringAnnotation(String s, String s1, int v, int v1) {
        d d0 = new d(s1, v, v1, s);
        this.e.add(d0);
    }

    public final void addStyle(C c0, int v, int v1) {
        d d0 = new d(c0, v, v1, null, 8, null);
        this.d.add(d0);
    }

    public final void addStyle(S s0, int v, int v1) {
        d d0 = new d(s0, v, v1, null, 8, null);
        this.c.add(d0);
    }

    public final void addTtsAnnotation(n0 n00, int v, int v1) {
        d d0 = new d(n00, v, v1, null, 8, null);
        this.e.add(d0);
    }

    @f
    public final void addUrlAnnotation(o0 o00, int v, int v1) {
        d d0 = new d(o00, v, v1, null, 8, null);
        this.e.add(d0);
    }

    public e append(char c) {
        this.b.append(c);
        return this;
    }

    public e append(CharSequence charSequence0) {
        if(charSequence0 instanceof i) {
            this.append(((i)charSequence0));
            return this;
        }
        this.b.append(charSequence0);
        return this;
    }

    public e append(CharSequence charSequence0, int v, int v1) {
        if(charSequence0 instanceof i) {
            this.append(((i)charSequence0), v, v1);
            return this;
        }
        this.b.append(charSequence0, v, v1);
        return this;
    }

    @Override
    public Appendable append(char c) {
        return this.append(c);
    }

    @Override
    public Appendable append(CharSequence charSequence0) {
        return this.append(charSequence0);
    }

    @Override
    public Appendable append(CharSequence charSequence0, int v, int v1) {
        return this.append(charSequence0, v, v1);
    }

    @f
    public final void append(char c) {
        this.append(c);
    }

    public final void append(i i0) {
        int v = this.b.length();
        this.b.append(i0.getText());
        List list0 = i0.getSpanStylesOrNull$ui_text_release();
        if(list0 != null) {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                g g0 = (g)list0.get(v3);
                this.addStyle(((S)g0.getItem()), g0.getStart() + v, g0.getEnd() + v);
            }
        }
        List list1 = i0.getParagraphStylesOrNull$ui_text_release();
        if(list1 != null) {
            int v4 = list1.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                g g1 = (g)list1.get(v5);
                this.addStyle(((C)g1.getItem()), g1.getStart() + v, g1.getEnd() + v);
            }
        }
        List list2 = i0.getAnnotations$ui_text_release();
        if(list2 != null) {
            int v6 = list2.size();
            for(int v1 = 0; v1 < v6; ++v1) {
                g g2 = (g)list2.get(v1);
                d d0 = new d(g2.getItem(), g2.getStart() + v, g2.getEnd() + v, g2.getTag());
                this.e.add(d0);
            }
        }
    }

    public final void append(i i0, int v, int v1) {
        int v2 = this.b.length();
        this.b.append(i0.getText(), v, v1);
        List list0 = AnnotatedStringKt.a(i0, v, v1);
        if(list0 != null) {
            int v4 = list0.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                g g0 = (g)list0.get(v5);
                this.addStyle(((S)g0.getItem()), g0.getStart() + v2, g0.getEnd() + v2);
            }
        }
        List list1 = AnnotatedStringKt.access$getLocalParagraphStyles(i0, v, v1);
        if(list1 != null) {
            int v6 = list1.size();
            for(int v7 = 0; v7 < v6; ++v7) {
                g g1 = (g)list1.get(v7);
                this.addStyle(((C)g1.getItem()), g1.getStart() + v2, g1.getEnd() + v2);
            }
        }
        List list2 = AnnotatedStringKt.access$getLocalAnnotations(i0, v, v1);
        if(list2 != null) {
            int v8 = list2.size();
            for(int v3 = 0; v3 < v8; ++v3) {
                g g2 = (g)list2.get(v3);
                d d0 = new d(g2.getItem(), g2.getStart() + v2, g2.getEnd() + v2, g2.getTag());
                this.e.add(d0);
            }
        }
    }

    public final void append(String s) {
        this.b.append(s);
    }

    public final int getLength() {
        return this.b.length();
    }

    public final void pop() {
        ArrayList arrayList0 = this.f;
        if(arrayList0.isEmpty()) {
            throw new IllegalStateException("Nothing to pop.");
        }
        ((d)arrayList0.remove(arrayList0.size() - 1)).setEnd(this.b.length());
    }

    public final void pop(int v) {
        ArrayList arrayList0 = this.f;
        if(v >= arrayList0.size()) {
            throw new IllegalStateException((v + " should be less than " + arrayList0.size()).toString());
        }
        while(arrayList0.size() - 1 >= v) {
            this.pop();
        }
    }

    public final int pushLink(r r0) {
        d d0 = new d(r0, this.b.length(), 0, null, 12, null);
        this.f.add(d0);
        this.e.add(d0);
        return this.f.size() - 1;
    }

    public final int pushStringAnnotation(String s, String s1) {
        d d0 = new d(s1, this.b.length(), 0, s, 4, null);
        this.f.add(d0);
        this.e.add(d0);
        return this.f.size() - 1;
    }

    public final int pushStyle(C c0) {
        d d0 = new d(c0, this.b.length(), 0, null, 12, null);
        this.f.add(d0);
        this.d.add(d0);
        return this.f.size() - 1;
    }

    public final int pushStyle(S s0) {
        d d0 = new d(s0, this.b.length(), 0, null, 12, null);
        this.f.add(d0);
        this.c.add(d0);
        return this.f.size() - 1;
    }

    public final int pushTtsAnnotation(n0 n00) {
        d d0 = new d(n00, this.b.length(), 0, null, 12, null);
        this.f.add(d0);
        this.e.add(d0);
        return this.f.size() - 1;
    }

    @f
    public final int pushUrlAnnotation(o0 o00) {
        d d0 = new d(o00, this.b.length(), 0, null, 12, null);
        this.f.add(d0);
        this.e.add(d0);
        return this.f.size() - 1;
    }

    public final i toAnnotatedString() {
        ArrayList arrayList2;
        StringBuilder stringBuilder0 = this.b;
        String s = stringBuilder0.toString();
        ArrayList arrayList0 = this.c;
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v = arrayList0.size();
        for(int v2 = 0; true; ++v2) {
            arrayList2 = null;
            if(v2 >= v) {
                break;
            }
            arrayList1.add(((d)arrayList0.get(v2)).toRange(stringBuilder0.length()));
        }
        if(arrayList1.isEmpty()) {
            arrayList1 = null;
        }
        ArrayList arrayList3 = this.d;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int v3 = arrayList3.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            arrayList4.add(((d)arrayList3.get(v4)).toRange(stringBuilder0.length()));
        }
        if(arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.e;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int v5 = arrayList5.size();
        for(int v1 = 0; v1 < v5; ++v1) {
            arrayList6.add(((d)arrayList5.get(v1)).toRange(stringBuilder0.length()));
        }
        if(!arrayList6.isEmpty()) {
            arrayList2 = arrayList6;
        }
        return new i(s, arrayList1, arrayList4, arrayList2);
    }
}

