package androidx.compose.ui.text.font;

import android.content.Context;
import kotlin.f;

public abstract class m {
    @f
    public static final s createFontFamilyResolver(p p0) {
        return new FontFamilyResolverImpl(new l(p0), null, null, null, null, 30, null);
    }

    @f
    public static final s createFontFamilyResolver(p p0, Context context0) {
        return new FontFamilyResolverImpl(new k(p0, context0.getApplicationContext()), null, null, null, null, 30, null);
    }
}

