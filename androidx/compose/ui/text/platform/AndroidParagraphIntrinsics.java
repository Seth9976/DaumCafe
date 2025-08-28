package androidx.compose.ui.text.platform;

import U7.r;
import android.graphics.Typeface;
import androidx.compose.runtime.a2;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.o0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.platform.extensions.d;
import androidx.compose.ui.text.z;
import b0.q;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class AndroidParagraphIntrinsics implements z {
    public static final int $stable = 8;
    public final String a;
    public final k0 b;
    public final List c;
    public final List d;
    public final s e;
    public final e f;
    public final AndroidTextPaint g;
    public final CharSequence h;
    public final q i;
    public u j;
    public final boolean k;
    public final int l;

    public AndroidParagraphIntrinsics(String s, k0 k00, List list0, List list1, s s1, e e0) {
        super();
        this.a = s;
        this.b = k00;
        this.c = list0;
        this.d = list1;
        this.e = s1;
        this.f = e0;
        AndroidTextPaint androidTextPaint0 = new AndroidTextPaint(1, e0.getDensity());
        this.g = androidTextPaint0;
        this.k = androidx.compose.ui.text.platform.e.access$getHasEmojiCompat(k00) ? ((Boolean)o.INSTANCE.getFontLoaded().getValue()).booleanValue() : false;
        this.l = androidx.compose.ui.text.platform.e.resolveTextDirectionHeuristics-HklW4sA(k00.getTextDirection-s_7X-co(), k00.getLocaleList());
        androidx.compose.ui.text.platform.AndroidParagraphIntrinsics.resolveTypeface.1 androidParagraphIntrinsics$resolveTypeface$10 = new r() {
            {
                AndroidParagraphIntrinsics.this = androidParagraphIntrinsics0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke-DPcqOEQ(((t)object0), ((T)object1), ((H)object2).unbox-impl(), ((J)object3).unbox-impl());
            }

            public final Typeface invoke-DPcqOEQ(t t0, T t1, int v, int v1) {
                a2 a20 = ((FontFamilyResolverImpl)AndroidParagraphIntrinsics.this.getFontFamilyResolver()).resolve-DPcqOEQ(t0, t1, v, v1);
                if(!(a20 instanceof o0)) {
                    u u0 = new u(a20, AndroidParagraphIntrinsics.access$getResolvedTypefaces$p(AndroidParagraphIntrinsics.this));
                    AndroidParagraphIntrinsics.access$setResolvedTypefaces$p(AndroidParagraphIntrinsics.this, u0);
                    return u0.getTypeface();
                }
                Object object0 = a20.getValue();
                A.checkNotNull(object0, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface)object0;
            }
        };
        d.setTextMotion(androidTextPaint0, k00.getTextMotion());
        S s2 = d.applySpanStyle(androidTextPaint0, k00.toSpanStyle(), androidParagraphIntrinsics$resolveTypeface$10, e0, !list0.isEmpty());
        if(s2 != null) {
            int v = list0.size();
            list0 = new ArrayList(v + 1);
            for(int v1 = 0; v1 < v + 1; ++v1) {
                ((ArrayList)list0).add((v1 == 0 ? new g(s2, 0, this.a.length()) : ((g)this.c.get(v1 - 1))));
            }
        }
        float f = this.g.getTextSize();
        CharSequence charSequence0 = androidx.compose.ui.text.platform.d.createCharSequence(this.a, f, this.b, list0, this.d, this.f, androidParagraphIntrinsics$resolveTypeface$10, this.k);
        this.h = charSequence0;
        this.i = new q(charSequence0, this.g, this.l);
    }

    public static final u access$getResolvedTypefaces$p(AndroidParagraphIntrinsics androidParagraphIntrinsics0) {
        return androidParagraphIntrinsics0.j;
    }

    public static final void access$setResolvedTypefaces$p(AndroidParagraphIntrinsics androidParagraphIntrinsics0, u u0) {
        androidParagraphIntrinsics0.j = u0;
    }

    public final CharSequence getCharSequence$ui_text_release() {
        return this.h;
    }

    public final e getDensity() {
        return this.f;
    }

    public final s getFontFamilyResolver() {
        return this.e;
    }

    // 去混淆评级： 低(40)
    @Override  // androidx.compose.ui.text.z
    public boolean getHasStaleResolvedFonts() {
        return (this.j == null ? false : this.j.isStaleResolvedFont()) || !this.k && androidx.compose.ui.text.platform.e.access$getHasEmojiCompat(this.b) && ((Boolean)o.INSTANCE.getFontLoaded().getValue()).booleanValue();
    }

    public final q getLayoutIntrinsics$ui_text_release() {
        return this.i;
    }

    @Override  // androidx.compose.ui.text.z
    public float getMaxIntrinsicWidth() {
        return this.i.getMaxIntrinsicWidth();
    }

    @Override  // androidx.compose.ui.text.z
    public float getMinIntrinsicWidth() {
        return this.i.getMinIntrinsicWidth();
    }

    public final List getPlaceholders() {
        return this.d;
    }

    public final List getSpanStyles() {
        return this.c;
    }

    public final k0 getStyle() {
        return this.b;
    }

    public final String getText() {
        return this.a;
    }

    public final int getTextDirectionHeuristic$ui_text_release() {
        return this.l;
    }

    public final AndroidTextPaint getTextPaint$ui_text_release() {
        return this.g;
    }
}

