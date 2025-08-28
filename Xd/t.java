package xd;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.A;

public final class t implements InputFilter {
    public static final int $stable;
    public static final s Companion;
    public final int a;

    static {
        t.Companion = new s(null);
    }

    public t(int v) {
        super();
        this.a = v;
    }

    @Override  // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence0, int v, int v1, Spanned spanned0, int v2, int v3) {
        A.checkNotNullParameter(charSequence0, "source");
        A.checkNotNullParameter(spanned0, "dest");
        int v4 = t.Companion.countOccurrences(charSequence0.toString(), '\n');
        return t.Companion.countOccurrences(spanned0.toString(), '\n') >= this.a - 1 && v4 > 0 ? "" : null;
    }

    public final int getMax() {
        return this.a;
    }
}

