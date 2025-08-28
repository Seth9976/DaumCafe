package f;

import U7.q;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class f extends Lambda implements q {
    public final Canvas a;
    public final float b;

    public f(Canvas canvas0, float f) {
        this.a = canvas0;
        this.b = f;
        super(3);
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((Bitmap)object0), "bitmap");
        float f = (float)this.a.getWidth();
        float f1 = (float)this.a.getWidth();
        RectF rectF0 = new RectF(f - this.b, ((Number)object1).floatValue(), f1, ((Number)object2).floatValue());
        this.a.drawBitmap(((Bitmap)object0), null, rectF0, null);
        return L.INSTANCE;
    }
}

