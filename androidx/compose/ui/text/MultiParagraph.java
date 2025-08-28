package androidx.compose.ui.text;

import O.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.platform.b;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.z;
import g0.c;
import g0.d;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.s;

public final class MultiParagraph {
    public static final int $stable = 8;
    public final MultiParagraphIntrinsics a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final List g;
    public final ArrayList h;

    @f
    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics0, int v, boolean z, float f) {
        this(multiParagraphIntrinsics0, d.Constraints$default(0, B.ceilToInt(f), 0, 0, 13, null), v, z, null);
    }

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics0, int v, boolean z, float f, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = 0x7FFFFFFF;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        this(multiParagraphIntrinsics0, v, z, f);
    }

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics0, long v, int v1, boolean z, int v2, s s0) {
        if((v2 & 4) != 0) {
            v1 = 0x7FFFFFFF;
        }
        if((v2 & 8) != 0) {
            z = false;
        }
        this(multiParagraphIntrinsics0, v, v1, z, null);
    }

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics0, long v, int v1, boolean z, s s0) {
        super();
        this.a = multiParagraphIntrinsics0;
        this.b = v1;
        if(c.getMinWidth-impl(v) != 0 || c.getMinHeight-impl(v) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        boolean z1 = false;
        ArrayList arrayList0 = new ArrayList();
        List list0 = multiParagraphIntrinsics0.getInfoList$ui_text_release();
        int v2 = list0.size();
        int v3 = 0;
        float f = 0.0f;
        int v4 = 0;
        while(v4 < v2) {
            y y0 = (y)list0.get(v4);
            w w0 = B.Paragraph-_EkL_-Y(y0.getIntrinsics(), d.Constraints$default(0, c.getMaxWidth-impl(v), 0, (c.getHasBoundedHeight-impl(v) ? Z7.B.coerceAtLeast(c.getMaxHeight-impl(v) - B.ceilToInt(f), 0) : c.getMaxHeight-impl(v)), 5, null), this.b - v3, z);
            float f1 = ((AndroidParagraph)w0).getHeight() + f;
            int v5 = ((AndroidParagraph)w0).getLineCount() + v3;
            int v6 = v5;
            arrayList0.add(new x(((AndroidParagraph)w0), y0.getStartIndex(), y0.getEndIndex(), v3, v5, f, f1));
            if(((AndroidParagraph)w0).getDidExceedMaxLines() || v6 == this.b && v4 != h0.getLastIndex(this.a.getInfoList$ui_text_release())) {
                z1 = true;
                v3 = v6;
                f = f1;
                break;
            }
            ++v4;
            v3 = v6;
            f = f1;
        }
        this.e = f;
        this.f = v3;
        this.c = z1;
        this.h = arrayList0;
        this.d = (float)c.getMaxWidth-impl(v);
        List list1 = new ArrayList(arrayList0.size());
        int v7 = arrayList0.size();
        for(int v8 = 0; v8 < v7; ++v8) {
            x x0 = (x)arrayList0.get(v8);
            List list2 = ((AndroidParagraph)x0.getParagraph()).getPlaceholderRects();
            ArrayList arrayList1 = new ArrayList(list2.size());
            int v9 = list2.size();
            for(int v10 = 0; v10 < v9; ++v10) {
                l l0 = (l)list2.get(v10);
                arrayList1.add((l0 == null ? null : x0.toGlobal(l0)));
            }
            n0.addAll(list1, arrayList1);
        }
        if(((ArrayList)list1).size() < this.a.getPlaceholders().size()) {
            int v11 = this.a.getPlaceholders().size() - ((ArrayList)list1).size();
            ArrayList arrayList2 = new ArrayList(v11);
            for(int v12 = 0; v12 < v11; ++v12) {
                arrayList2.add(null);
            }
            list1 = s0.plus(list1, arrayList2);
        }
        this.g = list1;
    }

    @f
    public MultiParagraph(i i0, k0 k00, float f, e e0, androidx.compose.ui.text.font.s s0, List list0, int v, boolean z) {
        this(new MultiParagraphIntrinsics(i0, k00, list0, e0, s0), d.Constraints$default(0, B.ceilToInt(f), 0, 0, 13, null), v, z, null);
    }

    public MultiParagraph(i i0, k0 k00, float f, e e0, androidx.compose.ui.text.font.s s0, List list0, int v, boolean z, int v1, s s1) {
        this(i0, k00, f, e0, s0, ((v1 & 0x20) == 0 ? list0 : h0.emptyList()), ((v1 & 0x40) == 0 ? v : 0x7FFFFFFF), ((v1 & 0x80) == 0 ? z : false));
    }

    public MultiParagraph(i i0, k0 k00, long v, e e0, androidx.compose.ui.text.font.s s0, List list0, int v1, boolean z, int v2, s s1) {
        this(i0, k00, v, e0, s0, ((v2 & 0x20) == 0 ? list0 : h0.emptyList()), ((v2 & 0x40) == 0 ? v1 : 0x7FFFFFFF), ((v2 & 0x80) == 0 ? z : false), null);
    }

    public MultiParagraph(i i0, k0 k00, long v, e e0, androidx.compose.ui.text.font.s s0, List list0, int v1, boolean z, s s1) {
        this(new MultiParagraphIntrinsics(i0, k00, list0, e0, s0), v, v1, z, null);
    }

    @f
    public MultiParagraph(i i0, k0 k00, List list0, int v, boolean z, float f, e e0, p p0) {
        this(new MultiParagraphIntrinsics(i0, k00, list0, e0, m.createFontFamilyResolver(p0)), d.Constraints$default(0, B.ceilToInt(f), 0, 0, 13, null), v, z, null);
    }

    public MultiParagraph(i i0, k0 k00, List list0, int v, boolean z, float f, e e0, p p0, int v1, s s0) {
        this(i0, k00, ((v1 & 4) == 0 ? list0 : h0.emptyList()), ((v1 & 8) == 0 ? v : 0x7FFFFFFF), ((v1 & 16) == 0 ? z : false), f, e0, p0);
    }

    public final void a(int v) {
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = this.a;
        if(v >= 0 && v < multiParagraphIntrinsics0.getAnnotatedString().getText().length()) {
            return;
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "offset(", ") is out of bounds [0, ");
        stringBuilder0.append(multiParagraphIntrinsics0.getAnnotatedString().length());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final void b(int v) {
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = this.a;
        if(v >= 0 && v <= multiParagraphIntrinsics0.getAnnotatedString().getText().length()) {
            return;
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "offset(", ") is out of bounds [0, ");
        stringBuilder0.append(multiParagraphIntrinsics0.getAnnotatedString().length());
        stringBuilder0.append(']');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final void c(int v) {
        int v1 = this.f;
        if(v < 0 || v >= v1) {
            throw new IllegalArgumentException(("lineIndex(" + v + ") is out of bounds [0, " + v1 + ')').toString());
        }
    }

    public final float[] fillBoundingBoxes-8ffj60Q(long v, float[] arr_f, int v1) {
        this.a(androidx.compose.ui.text.h0.getMin-impl(v));
        this.b(androidx.compose.ui.text.h0.getMax-impl(v));
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = v1;
        androidx.compose.ui.text.MultiParagraph.fillBoundingBoxes.1 multiParagraph$fillBoundingBoxes$10 = new U7.l(arr_f, ref$IntRef0, new Ref.FloatRef()) {
            final float[] $array;
            final Ref.IntRef $currentArrayStart;
            final Ref.FloatRef $currentHeight;
            final long $range;

            {
                this.$range = v;
                this.$array = arr_f;
                this.$currentArrayStart = ref$IntRef0;
                this.$currentHeight = ref$FloatRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x)object0));
                return L.INSTANCE;
            }

            public final void invoke(x x0) {
                float[] arr_f = this.$array;
                Ref.IntRef ref$IntRef0 = this.$currentArrayStart;
                Ref.FloatRef ref$FloatRef0 = this.$currentHeight;
                long v = i0.TextRange(x0.toLocalIndex((x0.getStartIndex() <= androidx.compose.ui.text.h0.getMin-impl(this.$range) ? androidx.compose.ui.text.h0.getMin-impl(this.$range) : x0.getStartIndex())), x0.toLocalIndex((x0.getEndIndex() >= androidx.compose.ui.text.h0.getMax-impl(this.$range) ? androidx.compose.ui.text.h0.getMax-impl(this.$range) : x0.getEndIndex())));
                ((AndroidParagraph)x0.getParagraph()).fillBoundingBoxes-8ffj60Q(v, arr_f, ref$IntRef0.element);
                int v1 = androidx.compose.ui.text.h0.getLength-impl(v) * 4 + ref$IntRef0.element;
                for(int v2 = ref$IntRef0.element; v2 < v1; v2 += 4) {
                    float f = ref$FloatRef0.element;
                    arr_f[v2 + 1] += f;
                    arr_f[v2 + 3] += f;
                }
                ref$IntRef0.element = v1;
                float f1 = ref$FloatRef0.element;
                ref$FloatRef0.element = ((AndroidParagraph)x0.getParagraph()).getHeight() + f1;
            }
        };
        u.findParagraphsByRange-Sb-Bc2M(this.h, v, multiParagraph$fillBoundingBoxes$10);
        return arr_f;
    }

    public final ResolvedTextDirection getBidiRunDirection(int v) {
        this.b(v);
        int v1 = v == this.a.getAnnotatedString().length() ? h0.getLastIndex(this.h) : u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getBidiRunDirection(x0.toLocalIndex(v));
    }

    public final l getBoundingBox(int v) {
        this.a(v);
        int v1 = u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobal(((AndroidParagraph)x0.getParagraph()).getBoundingBox(x0.toLocalIndex(v)));
    }

    public final l getCursorRect(int v) {
        this.b(v);
        int v1 = v == this.a.getAnnotatedString().length() ? h0.getLastIndex(this.h) : u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobal(((AndroidParagraph)x0.getParagraph()).getCursorRect(x0.toLocalIndex(v)));
    }

    public final boolean getDidExceedMaxLines() {
        return this.c;
    }

    // 去混淆评级： 低(20)
    public final float getFirstBaseline() {
        return this.h.isEmpty() ? 0.0f : ((AndroidParagraph)((x)this.h.get(0)).getParagraph()).getFirstBaseline();
    }

    public final float getHeight() {
        return this.e;
    }

    public final float getHorizontalPosition(int v, boolean z) {
        this.b(v);
        int v1 = v == this.a.getAnnotatedString().length() ? h0.getLastIndex(this.h) : u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getHorizontalPosition(x0.toLocalIndex(v), z);
    }

    public final MultiParagraphIntrinsics getIntrinsics() {
        return this.a;
    }

    public final float getLastBaseline() {
        ArrayList arrayList0 = this.h;
        if(arrayList0.isEmpty()) {
            return 0.0f;
        }
        x x0 = (x)s0.last(arrayList0);
        return x0.toGlobalYPosition(((AndroidParagraph)x0.getParagraph()).getLastBaseline());
    }

    public final float getLineBaseline(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobalYPosition(((AndroidParagraph)x0.getParagraph()).getLineBaseline(x0.toLocalLineIndex(v)));
    }

    public final float getLineBottom(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobalYPosition(((AndroidParagraph)x0.getParagraph()).getLineBottom(x0.toLocalLineIndex(v)));
    }

    public final int getLineCount() {
        return this.f;
    }

    public final int getLineEnd(int v, boolean z) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobalIndex(((AndroidParagraph)x0.getParagraph()).getLineEnd(x0.toLocalLineIndex(v), z));
    }

    public static int getLineEnd$default(MultiParagraph multiParagraph0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        return multiParagraph0.getLineEnd(v, z);
    }

    public final int getLineForOffset(int v) {
        int v1;
        ArrayList arrayList0 = this.h;
        if(v >= this.a.getAnnotatedString().length()) {
            v1 = h0.getLastIndex(arrayList0);
        }
        else {
            v1 = v >= 0 ? u.findParagraphByIndex(arrayList0, v) : 0;
        }
        x x0 = (x)arrayList0.get(v1);
        return x0.toGlobalLineIndex(((AndroidParagraph)x0.getParagraph()).getLineForOffset(x0.toLocalIndex(v)));
    }

    public final int getLineForVerticalPosition(float f) {
        int v = u.findParagraphByY(this.h, f);
        x x0 = (x)this.h.get(v);
        return x0.getLength() == 0 ? x0.getStartLineIndex() : x0.toGlobalLineIndex(((AndroidParagraph)x0.getParagraph()).getLineForVerticalPosition(x0.toLocalYPosition(f)));
    }

    public final float getLineHeight(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getLineHeight(x0.toLocalLineIndex(v));
    }

    public final float getLineLeft(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getLineLeft(x0.toLocalLineIndex(v));
    }

    public final float getLineRight(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getLineRight(x0.toLocalLineIndex(v));
    }

    public final int getLineStart(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobalIndex(((AndroidParagraph)x0.getParagraph()).getLineStart(x0.toLocalLineIndex(v)));
    }

    public final float getLineTop(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobalYPosition(((AndroidParagraph)x0.getParagraph()).getLineTop(x0.toLocalLineIndex(v)));
    }

    public final float getLineWidth(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getLineWidth(x0.toLocalLineIndex(v));
    }

    public final float getMaxIntrinsicWidth() {
        return this.a.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.b;
    }

    public final float getMinIntrinsicWidth() {
        return this.a.getMinIntrinsicWidth();
    }

    public final int getOffsetForPosition-k-4lQ0M(long v) {
        int v1 = u.findParagraphByY(this.h, O.i.getY-impl(v));
        x x0 = (x)this.h.get(v1);
        return x0.getLength() == 0 ? x0.getStartIndex() : x0.toGlobalIndex(((AndroidParagraph)x0.getParagraph()).getOffsetForPosition-k-4lQ0M(x0.toLocal-MK-Hz9U(v)));
    }

    public final ResolvedTextDirection getParagraphDirection(int v) {
        this.b(v);
        int v1 = v == this.a.getAnnotatedString().length() ? h0.getLastIndex(this.h) : u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return ((AndroidParagraph)x0.getParagraph()).getParagraphDirection(x0.toLocalIndex(v));
    }

    public final List getParagraphInfoList$ui_text_release() {
        return this.h;
    }

    public final U0 getPathForRange(int v, int v1) {
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = this.a;
        if(v >= 0 && v <= v1 && v1 <= multiParagraphIntrinsics0.getAnnotatedString().getText().length()) {
            if(v == v1) {
                return androidx.compose.ui.graphics.B.Path();
            }
            U0 u00 = androidx.compose.ui.graphics.B.Path();
            long v2 = i0.TextRange(v, v1);
            androidx.compose.ui.text.MultiParagraph.getPathForRange.2 multiParagraph$getPathForRange$20 = new U7.l(v, v1) {
                final int $end;
                final U0 $path;
                final int $start;

                {
                    this.$path = u00;
                    this.$start = v;
                    this.$end = v1;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((x)object0));
                    return L.INSTANCE;
                }

                public final void invoke(x x0) {
                    U0 u00 = x0.toGlobal(((AndroidParagraph)x0.getParagraph()).getPathForRange(x0.toLocalIndex(this.$start), x0.toLocalIndex(this.$end)));
                    U0.addPath-Uv8p0NA$default(this.$path, u00, 0L, 2, null);
                }
            };
            u.findParagraphsByRange-Sb-Bc2M(this.h, v2, multiParagraph$getPathForRange$20);
            return u00;
        }
        StringBuilder stringBuilder0 = B.e.t(v, v1, "Start(", ") or End(", ") is out of range [0..");
        stringBuilder0.append(multiParagraphIntrinsics0.getAnnotatedString().getText().length());
        stringBuilder0.append("), or start > end!");
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final List getPlaceholderRects() {
        return this.g;
    }

    public final long getRangeForRect-8-6BmAI(l l0, int v, X x0) {
        g0 g01;
        g0 g00;
        ArrayList arrayList0 = this.h;
        int v1 = u.findParagraphByY(arrayList0, l0.getTop());
        if(((x)arrayList0.get(v1)).getBottom() < l0.getBottom() && v1 != h0.getLastIndex(arrayList0)) {
            int v2 = u.findParagraphByY(arrayList0, l0.getBottom());
            long v3 = androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE();
            while(true) {
                g00 = androidx.compose.ui.text.h0.Companion;
                if(!androidx.compose.ui.text.h0.equals-impl0(v3, g00.getZero-d9O1mEE()) || v1 > v2) {
                    break;
                }
                Object object0 = arrayList0.get(v1);
                v3 = x.toGlobal-xdX6-G0$default(((x)object0), ((AndroidParagraph)((x)object0).getParagraph()).getRangeForRect-8-6BmAI(((x)object0).toLocal(l0), v, x0), false, 1, null);
                ++v1;
            }
            if(androidx.compose.ui.text.h0.equals-impl0(v3, g00.getZero-d9O1mEE())) {
                return g00.getZero-d9O1mEE();
            }
            long v4 = g00.getZero-d9O1mEE();
            while(true) {
                g01 = androidx.compose.ui.text.h0.Companion;
                if(!androidx.compose.ui.text.h0.equals-impl0(v4, g01.getZero-d9O1mEE()) || v1 > v2) {
                    break;
                }
                Object object1 = arrayList0.get(v2);
                v4 = x.toGlobal-xdX6-G0$default(((x)object1), ((AndroidParagraph)((x)object1).getParagraph()).getRangeForRect-8-6BmAI(((x)object1).toLocal(l0), v, x0), false, 1, null);
                --v2;
            }
            return androidx.compose.ui.text.h0.equals-impl0(v4, g01.getZero-d9O1mEE()) ? v3 : i0.TextRange(androidx.compose.ui.text.h0.getStart-impl(v3), androidx.compose.ui.text.h0.getEnd-impl(v4));
        }
        Object object2 = arrayList0.get(v1);
        return x.toGlobal-xdX6-G0$default(((x)object2), ((AndroidParagraph)((x)object2).getParagraph()).getRangeForRect-8-6BmAI(((x)object2).toLocal(l0), v, x0), false, 1, null);
    }

    public final float getWidth() {
        return this.d;
    }

    public final long getWordBoundary--jx7JFs(int v) {
        this.b(v);
        int v1 = v == this.a.getAnnotatedString().length() ? h0.getLastIndex(this.h) : u.findParagraphByIndex(this.h, v);
        x x0 = (x)this.h.get(v1);
        return x0.toGlobal-xdX6-G0(((AndroidParagraph)x0.getParagraph()).getWordBoundary--jx7JFs(x0.toLocalIndex(v)), false);
    }

    public final boolean isLineEllipsized(int v) {
        this.c(v);
        int v1 = u.findParagraphByLineIndex(this.h, v);
        return ((AndroidParagraph)((x)this.h.get(v1)).getParagraph()).isLineEllipsized(v);
    }

    public final void paint-LG529CI(T t0, long v, u1 u10, z z0, j j0, int v1) {
        t0.save();
        ArrayList arrayList0 = this.h;
        int v2 = arrayList0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            x x0 = (x)arrayList0.get(v3);
            ((AndroidParagraph)x0.getParagraph()).paint-LG529CI(t0, v, u10, z0, j0, v1);
            t0.translate(0.0f, ((AndroidParagraph)x0.getParagraph()).getHeight());
        }
        t0.restore();
    }

    public static void paint-LG529CI$default(MultiParagraph multiParagraph0, T t0, long v, u1 u10, z z0, j j0, int v1, int v2, Object object0) {
        multiParagraph0.paint-LG529CI(t0, ((v2 & 2) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v2 & 4) == 0 ? u10 : null), ((v2 & 8) == 0 ? z0 : null), ((v2 & 16) == 0 ? j0 : null), ((v2 & 0x20) == 0 ? v1 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    @f
    public final void paint-RPmYEkk(T t0, long v, u1 u10, z z0) {
        t0.save();
        ArrayList arrayList0 = this.h;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            x x0 = (x)arrayList0.get(v2);
            ((AndroidParagraph)x0.getParagraph()).paint-RPmYEkk(t0, v, u10, z0);
            t0.translate(0.0f, ((AndroidParagraph)x0.getParagraph()).getHeight());
        }
        t0.restore();
    }

    public static void paint-RPmYEkk$default(MultiParagraph multiParagraph0, T t0, long v, u1 u10, z z0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = b0.Companion.getUnspecified-0d7_KjU();
        }
        multiParagraph0.paint-RPmYEkk(t0, v, ((v1 & 4) == 0 ? u10 : null), ((v1 & 8) == 0 ? z0 : null));
    }

    public final void paint-hn5TExg(T t0, P p0, float f, u1 u10, z z0, j j0, int v) {
        b.drawMultiParagraph-7AXcY_I(this, t0, p0, f, u10, z0, j0, v);
    }

    public static void paint-hn5TExg$default(MultiParagraph multiParagraph0, T t0, P p0, float f, u1 u10, z z0, j j0, int v, int v1, Object object0) {
        multiParagraph0.paint-hn5TExg(t0, p0, ((v1 & 4) == 0 ? f : NaNf), ((v1 & 8) == 0 ? u10 : null), ((v1 & 16) == 0 ? z0 : null), ((v1 & 0x20) == 0 ? j0 : null), ((v1 & 0x40) == 0 ? v : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }
}

