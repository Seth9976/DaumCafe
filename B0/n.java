package b0;

import android.text.Layout;

public abstract class n {
    public static final int getLineForOffset(Layout layout0, int v, boolean z) {
        if(v <= 0) {
            return 0;
        }
        if(v >= layout0.getText().length()) {
            return layout0.getLineCount() - 1;
        }
        int v1 = layout0.getLineForOffset(v);
        int v2 = layout0.getLineStart(v1);
        if(v2 != v && layout0.getLineEnd(v1) != v) {
            return v1;
        }
        if(v2 == v) {
            return z ? v1 - 1 : v1;
        }
        return z ? v1 : v1 + 1;
    }
}

