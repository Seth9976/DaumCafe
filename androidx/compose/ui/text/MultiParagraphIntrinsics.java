package androidx.compose.ui.text;

import U7.a;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.style.B;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.l;
import kotlin.n;

public final class MultiParagraphIntrinsics implements z {
    public static final int $stable = 8;
    public final i a;
    public final List b;
    public final l c;
    public final l d;
    public final ArrayList e;

    @f
    public MultiParagraphIntrinsics(i i0, k0 k00, List list0, e e0, p p0) {
        this(i0, k00, list0, e0, m.createFontFamilyResolver(p0));
    }

    public MultiParagraphIntrinsics(i i0, k0 k00, List list0, e e0, s s0) {
        super();
        this.a = i0;
        this.b = list0;
        androidx.compose.ui.text.MultiParagraphIntrinsics.minIntrinsicWidth.2 multiParagraphIntrinsics$minIntrinsicWidth$20 = new a() {
            {
                MultiParagraphIntrinsics.this = multiParagraphIntrinsics0;
                super(0);
            }

            public final Float invoke() {
                Object object0;
                List list0 = MultiParagraphIntrinsics.this.getInfoList$ui_text_release();
                if(list0.isEmpty()) {
                    object0 = null;
                }
                else {
                    Object object1 = list0.get(0);
                    float f = ((y)object1).getIntrinsics().getMinIntrinsicWidth();
                    int v = h0.getLastIndex(list0);
                    if(1 <= v) {
                        for(int v1 = 1; true; ++v1) {
                            Object object2 = list0.get(v1);
                            float f1 = ((y)object2).getIntrinsics().getMinIntrinsicWidth();
                            if(Float.compare(f, f1) < 0) {
                                object1 = object2;
                                f = f1;
                            }
                            if(v1 == v) {
                                break;
                            }
                        }
                    }
                    object0 = object1;
                }
                if(((y)object0) != null) {
                    z z0 = ((y)object0).getIntrinsics();
                    return z0 == null ? 0.0f : z0.getMinIntrinsicWidth();
                }
                return 0.0f;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.c = n.lazy(LazyThreadSafetyMode.NONE, multiParagraphIntrinsics$minIntrinsicWidth$20);
        androidx.compose.ui.text.MultiParagraphIntrinsics.maxIntrinsicWidth.2 multiParagraphIntrinsics$maxIntrinsicWidth$20 = new a() {
            {
                MultiParagraphIntrinsics.this = multiParagraphIntrinsics0;
                super(0);
            }

            public final Float invoke() {
                Object object0;
                List list0 = MultiParagraphIntrinsics.this.getInfoList$ui_text_release();
                if(list0.isEmpty()) {
                    object0 = null;
                }
                else {
                    Object object1 = list0.get(0);
                    float f = ((y)object1).getIntrinsics().getMaxIntrinsicWidth();
                    int v = h0.getLastIndex(list0);
                    if(1 <= v) {
                        for(int v1 = 1; true; ++v1) {
                            Object object2 = list0.get(v1);
                            float f1 = ((y)object2).getIntrinsics().getMaxIntrinsicWidth();
                            if(Float.compare(f, f1) < 0) {
                                object1 = object2;
                                f = f1;
                            }
                            if(v1 == v) {
                                break;
                            }
                        }
                    }
                    object0 = object1;
                }
                if(((y)object0) != null) {
                    z z0 = ((y)object0).getIntrinsics();
                    return z0 == null ? 0.0f : z0.getMaxIntrinsicWidth();
                }
                return 0.0f;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.d = n.lazy(LazyThreadSafetyMode.NONE, multiParagraphIntrinsics$maxIntrinsicWidth$20);
        C c0 = k00.toParagraphStyle();
        List list1 = AnnotatedStringKt.normalizedParagraphStyles(i0, c0);
        ArrayList arrayList0 = new ArrayList(list1.size());
        int v = list1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = (g)list1.get(v1);
            i i1 = AnnotatedStringKt.access$substringWithoutParagraphStyles(i0, g0.getStart(), g0.getEnd());
            arrayList0.add(new y(A.ParagraphIntrinsics(i1.getText(), k00.merge(MultiParagraphIntrinsics.access$resolveTextDirection(this, ((C)g0.getItem()), c0)), i1.getSpanStyles(), t.access$getLocalPlaceholders(this.getPlaceholders(), g0.getStart(), g0.getEnd()), e0, s0), g0.getStart(), g0.getEnd()));
        }
        this.e = arrayList0;
    }

    public static final C access$resolveTextDirection(MultiParagraphIntrinsics multiParagraphIntrinsics0, C c0, C c1) {
        multiParagraphIntrinsics0.getClass();
        return B.equals-impl0(c0.getTextDirection-s_7X-co(), B.Companion.getUnspecified-s_7X-co()) ? C.copy-ykzQM6k$default(c0, 0, c1.getTextDirection-s_7X-co(), 0L, null, null, null, 0, 0, null, 509, null) : c0;
    }

    public final i getAnnotatedString() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.z
    public boolean getHasStaleResolvedFonts() {
        ArrayList arrayList0 = this.e;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((y)arrayList0.get(v1)).getIntrinsics().getHasStaleResolvedFonts()) {
                return true;
            }
        }
        return false;
    }

    public final List getInfoList$ui_text_release() {
        return this.e;
    }

    @Override  // androidx.compose.ui.text.z
    public float getMaxIntrinsicWidth() {
        return ((Number)this.d.getValue()).floatValue();
    }

    @Override  // androidx.compose.ui.text.z
    public float getMinIntrinsicWidth() {
        return ((Number)this.c.getValue()).floatValue();
    }

    public final List getPlaceholders() {
        return this.b;
    }
}

