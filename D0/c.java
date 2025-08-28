package d0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import b0.G;
import kotlin.jvm.internal.A;

public final class c implements LeadingMarginSpan {
    public static final int $stable;

    public c() {
        super();
    }

    @Override  // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas0, Paint paint0, int v, int v1, int v2, int v3, int v4, CharSequence charSequence0, int v5, int v6, boolean z, Layout layout0) {
        if(layout0 != null && paint0 != null) {
            int v7 = layout0.getLineForOffset(v5);
            if(v7 == layout0.getLineCount() - 1 && G.isLineEllipsized(layout0, v7)) {
                float f = e.getEllipsizedLeftPadding(layout0, v7, paint0);
                float f1 = e.getEllipsizedRightPadding(layout0, v7, paint0) + f;
                if(f1 != 0.0f) {
                    A.checkNotNull(canvas0);
                    canvas0.translate(f1, 0.0f);
                }
            }
        }
    }

    @Override  // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }
}

