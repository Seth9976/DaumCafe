package androidx.compose.ui.text.font;

public abstract class g {
    public static final T getAndroidBold(S s0) {
        return s0.getW600();
    }

    public static final int getAndroidTypefaceStyle(boolean z, boolean z1) {
        if(z1 && z) {
            return 3;
        }
        if(z) {
            return 1;
        }
        return z1 ? 2 : 0;
    }

    public static final int getAndroidTypefaceStyle-FO1MlWM(T t0, int v) {
        return t0.compareTo(g.getAndroidBold(T.Companion)) < 0 ? g.getAndroidTypefaceStyle(false, H.equals-impl0(v, H.Companion.getItalic-_-LCdwA())) : g.getAndroidTypefaceStyle(true, H.equals-impl0(v, H.Companion.getItalic-_-LCdwA()));
    }
}

