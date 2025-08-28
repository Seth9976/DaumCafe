package androidx.compose.ui.text;

import O.i;
import U7.p;
import Z7.B;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils.TruncateAt;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.d;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.text.style.z;
import b0.E;
import c0.k;
import d0.l;
import g0.c;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class AndroidParagraph implements w {
    public static final int $stable = 8;
    public final AndroidParagraphIntrinsics a;
    public final int b;
    public final boolean c;
    public final long d;
    public final E e;
    public final CharSequence f;
    public final List g;

    public AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics0, int v, boolean z, long v1, s s0) {
        super();
        List list0;
        Object object1;
        float f4;
        float f2;
        float f;
        ShaderBrushSpan[] arr_shaderBrushSpan;
        this.a = androidParagraphIntrinsics0;
        this.b = v;
        this.c = z;
        this.d = v1;
        if(c.getMinHeight-impl(v1) != 0 || c.getMinWidth-impl(v1) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if(v < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        k0 k00 = androidParagraphIntrinsics0.getStyle();
        this.f = b.access$shouldAttachIndentationFixSpan(k00, z) ? b.access$attachIndentationFixSpan(androidParagraphIntrinsics0.getCharSequence$ui_text_release()) : androidParagraphIntrinsics0.getCharSequence$ui_text_release();
        int v2 = b.access$toLayoutAlign-aXe7zB0(k00.getTextAlign-e0LSkKk());
        boolean z1 = x.equals-impl0(k00.getTextAlign-e0LSkKk(), x.Companion.getJustify-e0LSkKk());
        int v3 = b.access$toLayoutHyphenationFrequency--3fSNIE(k00.getParagraphStyle$ui_text_release().getHyphens-vmbZdU8());
        int v4 = b.access$toLayoutBreakStrategy-xImikfE(o.getStrategy-fcGXIks(k00.getLineBreak-rAG3T2k()));
        int v5 = b.access$toLayoutLineBreakStyle-hpcqdu8(o.getStrictness-usljTpc(k00.getLineBreak-rAG3T2k()));
        int v6 = b.access$toLayoutLineBreakWordStyle-wPN0Rpw(o.getWordBreak-jp8hJ3c(k00.getLineBreak-rAG3T2k()));
        TextUtils.TruncateAt textUtils$TruncateAt0 = z ? TextUtils.TruncateAt.END : null;
        E e0 = this.a(v2, ((int)z1), textUtils$TruncateAt0, v, v3, v4, v5, v6);
        if(z && e0.getHeight() > c.getMaxHeight-impl(v1) && v > 1) {
            int v7 = b.access$numberOfLinesThatFitMaxHeight(e0, c.getMaxHeight-impl(v1));
            if(v7 >= 0 && v7 != v) {
                e0 = this.a(v2, ((int)z1), textUtils$TruncateAt0, B.coerceAtLeast(v7, 1), v3, v4, v5, v6);
            }
        }
        this.e = e0;
        this.getTextPaint$ui_text_release().setBrush-12SF9DM(k00.getBrush(), O.s.Size(this.getWidth(), this.getHeight()), k00.getAlpha());
        E e1 = this.e;
        if(e1.getText() instanceof Spanned) {
            CharSequence charSequence0 = e1.getText();
            A.checkNotNull(charSequence0, "null cannot be cast to non-null type android.text.Spanned");
            int v8 = ((Spanned)charSequence0).length();
            Class class0 = ShaderBrushSpan.class;
            if(((Spanned)charSequence0).nextSpanTransition(-1, v8, class0) == ((Spanned)charSequence0).length()) {
                arr_shaderBrushSpan = null;
            }
            else {
                CharSequence charSequence1 = e1.getText();
                A.checkNotNull(charSequence1, "null cannot be cast to non-null type android.text.Spanned");
                arr_shaderBrushSpan = (ShaderBrushSpan[])((Spanned)charSequence1).getSpans(0, e1.getText().length(), class0);
            }
        }
        else {
            arr_shaderBrushSpan = null;
        }
        if(arr_shaderBrushSpan != null) {
            for(Object object0: arr_shaderBrushSpan) {
                ((ShaderBrushSpan)object0).setSize-uvyYCjk(O.s.Size(this.getWidth(), this.getHeight()));
            }
        }
        CharSequence charSequence2 = this.f;
        if(charSequence2 instanceof Spanned) {
            Object[] arr_object = ((Spanned)charSequence2).getSpans(0, charSequence2.length(), l.class);
            ArrayList arrayList0 = new ArrayList(arr_object.length);
            for(int v9 = 0; v9 < arr_object.length; ++v9) {
                l l0 = (l)arr_object[v9];
                int v10 = ((Spanned)charSequence2).getSpanStart(l0);
                int v11 = ((Spanned)charSequence2).getSpanEnd(l0);
                int v12 = this.e.getLineForOffset(v10);
                if(this.e.getLineEllipsisCount(v12) > 0 && v11 > this.e.getLineEllipsisOffset(v12) || v11 > this.e.getLineEnd(v12) || v12 >= this.b) {
                    object1 = null;
                }
                else {
                    switch(a.$EnumSwitchMapping$0[this.getBidiRunDirection(v10).ordinal()]) {
                        case 1: {
                            f = this.getHorizontalPosition(v10, true);
                            break;
                        }
                        case 2: {
                            f = this.getHorizontalPosition(v10, true) - ((float)l0.getWidthPx());
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    float f1 = ((float)l0.getWidthPx()) + f;
                    E e2 = this.e;
                    switch(l0.getVerticalAlign()) {
                        case 0: {
                            f2 = e2.getLineBaseline(v12) - ((float)l0.getHeightPx());
                            break;
                        }
                        case 1: {
                            f2 = e2.getLineTop(v12);
                            break;
                        }
                        case 2: {
                            f2 = e2.getLineBottom(v12) - ((float)l0.getHeightPx());
                            break;
                        }
                        case 3: {
                            float f3 = e2.getLineTop(v12);
                            f2 = (e2.getLineBottom(v12) + f3 - ((float)l0.getHeightPx())) / 2.0f;
                            break;
                        }
                        case 4: {
                            f4 = (float)l0.getFontMetrics().ascent;
                            f2 = e2.getLineBaseline(v12) + f4;
                            break;
                        }
                        case 5: {
                            float f5 = (float)l0.getFontMetrics().descent;
                            f2 = e2.getLineBaseline(v12) + f5 - ((float)l0.getHeightPx());
                            break;
                        }
                        case 6: {
                            Paint.FontMetricsInt paint$FontMetricsInt0 = l0.getFontMetrics();
                            f4 = (float)((paint$FontMetricsInt0.ascent + paint$FontMetricsInt0.descent - l0.getHeightPx()) / 2);
                            f2 = e2.getLineBaseline(v12) + f4;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("unexpected verticalAlignment");
                        }
                    }
                    object1 = new O.l(f, f2, f1, ((float)l0.getHeightPx()) + f2);
                }
                arrayList0.add(object1);
            }
            list0 = arrayList0;
        }
        else {
            list0 = h0.emptyList();
        }
        this.g = list0;
    }

    public AndroidParagraph(String s, k0 k00, List list0, List list1, int v, boolean z, long v1, androidx.compose.ui.text.font.s s1, e e0, s s2) {
        this(new AndroidParagraphIntrinsics(s, k00, list0, list1, s1, e0), v, z, v1, null);
    }

    public final E a(int v, int v1, TextUtils.TruncateAt textUtils$TruncateAt0, int v2, int v3, int v4, int v5, int v6) {
        AndroidTextPaint androidTextPaint0 = this.getTextPaint$ui_text_release();
        boolean z = d.isIncludeFontPaddingEnabled(this.a.getStyle());
        return new E(this.f, this.getWidth(), androidTextPaint0, v, textUtils$TruncateAt0, this.a.getTextDirectionHeuristic$ui_text_release(), 1.0f, 0.0f, z, true, v2, v4, v5, v6, v3, v1, null, null, this.a.getLayoutIntrinsics$ui_text_release(), 0x30080, null);
    }

    public final void b(T t0) {
        Canvas canvas0 = androidx.compose.ui.graphics.e.getNativeCanvas(t0);
        if(this.getDidExceedMaxLines()) {
            canvas0.save();
            canvas0.clipRect(0.0f, 0.0f, this.getWidth(), this.getHeight());
        }
        this.e.paint(canvas0);
        if(this.getDidExceedMaxLines()) {
            canvas0.restore();
        }
    }

    @Override  // androidx.compose.ui.text.w
    public void fillBoundingBoxes-8ffj60Q(long v, float[] arr_f, int v1) {
        this.e.fillBoundingBoxes(androidx.compose.ui.text.h0.getMin-impl(v), androidx.compose.ui.text.h0.getMax-impl(v), arr_f, v1);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.text.w
    public ResolvedTextDirection getBidiRunDirection(int v) {
        return this.e.isRtlCharAt(v) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }

    @Override  // androidx.compose.ui.text.w
    public O.l getBoundingBox(int v) {
        CharSequence charSequence0 = this.f;
        if(v >= 0 && v < charSequence0.length()) {
            RectF rectF0 = this.e.getBoundingBox(v);
            return new O.l(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "offset(", ") is out of bounds [0,");
        stringBuilder0.append(charSequence0.length());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final CharSequence getCharSequence$ui_text_release() {
        return this.f;
    }

    public static void getCharSequence$ui_text_release$annotations() {
    }

    public final long getConstraints-msEJaDk() {
        return this.d;
    }

    @Override  // androidx.compose.ui.text.w
    public O.l getCursorRect(int v) {
        CharSequence charSequence0 = this.f;
        if(v >= 0 && v <= charSequence0.length()) {
            float f = E.getPrimaryHorizontal$default(this.e, v, false, 2, null);
            int v1 = this.e.getLineForOffset(v);
            return new O.l(f, this.e.getLineTop(v1), f, this.e.getLineBottom(v1));
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "offset(", ") is out of bounds [0,");
        stringBuilder0.append(charSequence0.length());
        stringBuilder0.append(']');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // androidx.compose.ui.text.w
    public boolean getDidExceedMaxLines() {
        return this.e.getDidExceedMaxLines();
    }

    public final boolean getEllipsis() {
        return this.c;
    }

    @Override  // androidx.compose.ui.text.w
    public float getFirstBaseline() {
        return this.getLineBaseline(0);
    }

    @Override  // androidx.compose.ui.text.w
    public float getHeight() {
        return (float)this.e.getHeight();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.text.w
    public float getHorizontalPosition(int v, boolean z) {
        return z ? E.getPrimaryHorizontal$default(this.e, v, false, 2, null) : E.getSecondaryHorizontal$default(this.e, v, false, 2, null);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLastBaseline() {
        return this.getLineBaseline(this.getLineCount() - 1);
    }

    public final float getLineAscent$ui_text_release(int v) {
        return this.e.getLineAscent(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineBaseline(int v) {
        return this.e.getLineBaseline(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineBottom(int v) {
        return this.e.getLineBottom(v);
    }

    @Override  // androidx.compose.ui.text.w
    public int getLineCount() {
        return this.e.getLineCount();
    }

    public final float getLineDescent$ui_text_release(int v) {
        return this.e.getLineDescent(v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.text.w
    public int getLineEnd(int v, boolean z) {
        return z ? this.e.getLineVisibleEnd(v) : this.e.getLineEnd(v);
    }

    @Override  // androidx.compose.ui.text.w
    public int getLineForOffset(int v) {
        return this.e.getLineForOffset(v);
    }

    @Override  // androidx.compose.ui.text.w
    public int getLineForVerticalPosition(float f) {
        return this.e.getLineForVertical(((int)f));
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineHeight(int v) {
        return this.e.getLineHeight(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineLeft(int v) {
        return this.e.getLineLeft(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineRight(int v) {
        return this.e.getLineRight(v);
    }

    @Override  // androidx.compose.ui.text.w
    public int getLineStart(int v) {
        return this.e.getLineStart(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineTop(int v) {
        return this.e.getLineTop(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getLineWidth(int v) {
        return this.e.getLineWidth(v);
    }

    @Override  // androidx.compose.ui.text.w
    public float getMaxIntrinsicWidth() {
        return this.a.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.b;
    }

    @Override  // androidx.compose.ui.text.w
    public float getMinIntrinsicWidth() {
        return this.a.getMinIntrinsicWidth();
    }

    @Override  // androidx.compose.ui.text.w
    public int getOffsetForPosition-k-4lQ0M(long v) {
        int v1 = this.e.getLineForVertical(((int)i.getY-impl(v)));
        return this.e.getOffsetForHorizontal(v1, i.getX-impl(v));
    }

    @Override  // androidx.compose.ui.text.w
    public ResolvedTextDirection getParagraphDirection(int v) {
        int v1 = this.e.getLineForOffset(v);
        return this.e.getParagraphDirection(v1) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final AndroidParagraphIntrinsics getParagraphIntrinsics() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.w
    public U0 getPathForRange(int v, int v1) {
        CharSequence charSequence0 = this.f;
        if(v >= 0 && v <= v1 && v1 <= charSequence0.length()) {
            Path path0 = new Path();
            this.e.getSelectionPath(v, v1, path0);
            return androidx.compose.ui.graphics.B.asComposePath(path0);
        }
        StringBuilder stringBuilder0 = B.e.t(v, v1, "start(", ") or end(", ") is out of range [0..");
        stringBuilder0.append(charSequence0.length());
        stringBuilder0.append("], or start > end!");
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // androidx.compose.ui.text.w
    public List getPlaceholderRects() {
        return this.g;
    }

    @Override  // androidx.compose.ui.text.w
    public long getRangeForRect-8-6BmAI(O.l l0, int v, X x0) {
        RectF rectF0 = k1.toAndroidRectF(l0);
        int v1 = b.access$toLayoutTextGranularity-duNsdkg(v);
        androidx.compose.ui.text.AndroidParagraph.getRangeForRect.range.1 androidParagraph$getRangeForRect$range$10 = new p() {
            final X $inclusionStrategy;

            {
                this.$inclusionStrategy = x0;
                super(2);
            }

            public final Boolean invoke(RectF rectF0, RectF rectF1) {
                O.l l0 = k1.toComposeRect(rectF0);
                O.l l1 = k1.toComposeRect(rectF1);
                return Boolean.valueOf(this.$inclusionStrategy.isIncluded(l0, l1));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((RectF)object0), ((RectF)object1));
            }
        };
        int[] arr_v = this.e.getRangeForRect(rectF0, v1, androidParagraph$getRangeForRect$range$10);
        return arr_v == null ? androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE() : i0.TextRange(arr_v[0], arr_v[1]);
    }

    public final Locale getTextLocale$ui_text_release() {
        return this.a.getTextPaint$ui_text_release().getTextLocale();
    }

    public static void getTextLocale$ui_text_release$annotations() {
    }

    public final AndroidTextPaint getTextPaint$ui_text_release() {
        return this.a.getTextPaint$ui_text_release();
    }

    public static void getTextPaint$ui_text_release$annotations() {
    }

    @Override  // androidx.compose.ui.text.w
    public float getWidth() {
        return (float)c.getMaxWidth-impl(this.d);
    }

    @Override  // androidx.compose.ui.text.w
    public long getWordBoundary--jx7JFs(int v) {
        k k0 = this.e.getWordIterator();
        return i0.TextRange(c0.i.getWordStart(k0, v), c0.i.getWordEnd(k0, v));
    }

    @Override  // androidx.compose.ui.text.w
    public boolean isLineEllipsized(int v) {
        return this.e.isLineEllipsized(v);
    }

    @Override  // androidx.compose.ui.text.w
    public void paint-LG529CI(T t0, long v, u1 u10, z z0, j j0, int v1) {
        int v2 = this.getTextPaint$ui_text_release().getBlendMode-0nO6VwU();
        AndroidTextPaint androidTextPaint0 = this.getTextPaint$ui_text_release();
        androidTextPaint0.setColor-8_81llA(v);
        androidTextPaint0.setShadow(u10);
        androidTextPaint0.setTextDecoration(z0);
        androidTextPaint0.setDrawStyle(j0);
        androidTextPaint0.setBlendMode-s9anfk8(v1);
        this.b(t0);
        this.getTextPaint$ui_text_release().setBlendMode-s9anfk8(v2);
    }

    @Override  // androidx.compose.ui.text.w
    public void paint-RPmYEkk(T t0, long v, u1 u10, z z0) {
        AndroidTextPaint androidTextPaint0 = this.getTextPaint$ui_text_release();
        androidTextPaint0.setColor-8_81llA(v);
        androidTextPaint0.setShadow(u10);
        androidTextPaint0.setTextDecoration(z0);
        this.b(t0);
    }

    @Override  // androidx.compose.ui.text.w
    public void paint-hn5TExg(T t0, P p0, float f, u1 u10, z z0, j j0, int v) {
        int v1 = this.getTextPaint$ui_text_release().getBlendMode-0nO6VwU();
        AndroidTextPaint androidTextPaint0 = this.getTextPaint$ui_text_release();
        androidTextPaint0.setBrush-12SF9DM(p0, O.s.Size(this.getWidth(), this.getHeight()), f);
        androidTextPaint0.setShadow(u10);
        androidTextPaint0.setTextDecoration(z0);
        androidTextPaint0.setDrawStyle(j0);
        androidTextPaint0.setBlendMode-s9anfk8(v);
        this.b(t0);
        this.getTextPaint$ui_text_release().setBlendMode-s9anfk8(v1);
    }
}

