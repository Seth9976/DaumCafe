package b0;

import android.text.Spanned;

public abstract class u {
    public static final boolean hasSpan(Spanned spanned0, Class class0) {
        return spanned0.nextSpanTransition(-1, spanned0.length(), class0) != spanned0.length();
    }

    public static final boolean hasSpan(Spanned spanned0, Class class0, int v, int v1) {
        return spanned0.nextSpanTransition(v - 1, v1, class0) != v1;
    }
}

