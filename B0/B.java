package b0;

import U7.p;
import android.graphics.RectF;
import androidx.privacysandbox.ads.adservices.topics.h;
import c0.l;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int[] getRangeForRect$ui_text_release(E e0, RectF rectF0, int v, p p0) {
        if(v == 1) {
            l l0 = new l(e0.getText(), e0.getWordIterator());
            return h.C(e0.getLayout(), rectF0, c0.b.INSTANCE.toAndroidSegmentFinder$ui_text_release(l0), new a(p0));
        }
        h.x();
        return h.C(e0.getLayout(), rectF0, h.t(h.s(e0.getText(), e0.getTextPaint())), new a(p0));
    }
}

