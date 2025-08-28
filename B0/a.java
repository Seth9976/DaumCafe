package b0;

import U7.p;
import android.graphics.RectF;
import android.text.Layout.TextInclusionStrategy;

public final class a implements Layout.TextInclusionStrategy {
    public final p a;

    public a(p p0) {
        super();
        this.a = p0;
    }

    @Override  // android.text.Layout$TextInclusionStrategy
    public final boolean isSegmentInside(RectF rectF0, RectF rectF1) {
        return ((Boolean)this.a.invoke(rectF0, rectF1)).booleanValue();
    }
}

