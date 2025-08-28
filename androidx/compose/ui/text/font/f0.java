package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.A;

public final class f0 implements e0 {
    public f0() {
        super();
    }

    public static Typeface a(String s, T t0, int v) {
        G g0 = H.Companion;
        if(H.equals-impl0(v, g0.getNormal-_-LCdwA()) && A.areEqual(t0, T.Companion.getNormal()) && (s == null || s.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return s == null ? Typeface.create(Typeface.DEFAULT, t0.getWeight(), H.equals-impl0(v, g0.getItalic-_-LCdwA())) : Typeface.create(Typeface.create(s, 0), t0.getWeight(), H.equals-impl0(v, g0.getItalic-_-LCdwA()));
    }

    @Override  // androidx.compose.ui.text.font.e0
    public Typeface createDefault-FO1MlWM(T t0, int v) {
        return f0.a(null, t0, v);
    }

    @Override  // androidx.compose.ui.text.font.e0
    public Typeface createNamed-RetOiIg(X x0, T t0, int v) {
        return f0.a(x0.getName(), t0, v);
    }

    @Override  // androidx.compose.ui.text.font.e0
    public Typeface optionalOnDeviceFontFamilyByName-78DK7lM(String s, T t0, int v, P p0, Context context0) {
        r r0 = t.Companion;
        if(A.areEqual(s, r0.getSansSerif().getName())) {
            return g0.setFontVariationSettings(this.createNamed-RetOiIg(r0.getSansSerif(), t0, v), p0, context0);
        }
        if(A.areEqual(s, r0.getSerif().getName())) {
            return g0.setFontVariationSettings(this.createNamed-RetOiIg(r0.getSerif(), t0, v), p0, context0);
        }
        if(A.areEqual(s, r0.getMonospace().getName())) {
            return g0.setFontVariationSettings(this.createNamed-RetOiIg(r0.getMonospace(), t0, v), p0, context0);
        }
        if(A.areEqual(s, r0.getCursive().getName())) {
            return g0.setFontVariationSettings(this.createNamed-RetOiIg(r0.getCursive(), t0, v), p0, context0);
        }
        if(s.length() == 0) {
            return g0.setFontVariationSettings(null, p0, context0);
        }
        Typeface typeface0 = f0.a(s, t0, v);
        boolean z = H.equals-impl0(v, H.Companion.getItalic-_-LCdwA());
        return A.areEqual(typeface0, l0.INSTANCE.create(Typeface.DEFAULT, t0.getWeight(), z)) || A.areEqual(typeface0, f0.a(null, t0, v)) ? g0.setFontVariationSettings(null, p0, context0) : g0.setFontVariationSettings(typeface0, p0, context0);
    }
}

