package androidx.compose.ui.text.font;

public abstract class v {
    public static final TypefaceRequestCache a;
    public static final AsyncTypefaceCache b;

    static {
        v.a = new TypefaceRequestCache();
        v.b = new AsyncTypefaceCache();
    }

    public static final AsyncTypefaceCache getGlobalAsyncTypefaceCache() {
        return v.b;
    }

    public static final TypefaceRequestCache getGlobalTypefaceRequestCache() {
        return v.a;
    }
}

