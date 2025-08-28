package c0;

import android.os.Build.VERSION;
import android.text.TextPaint;

public abstract class h {
    public static final g createGraphemeClusterSegmentFinder(CharSequence charSequence0, TextPaint textPaint0) {
        return Build.VERSION.SDK_INT >= 29 ? new d(charSequence0, textPaint0) : new e(charSequence0);
    }
}

