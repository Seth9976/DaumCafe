package q5;

import android.graphics.RectF;
import java.util.Arrays;

public final class l implements c {
    public final float a;

    public l(float f) {
        super();
        this.a = f;
    }

    // 去混淆评级： 低(20)
    public static l createFromCornerSize(RectF rectF0, c c0) {
        return c0 instanceof l ? ((l)c0) : new l(c0.getCornerSize(rectF0) / Math.min(rectF0.width(), rectF0.height()));
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? this.a == ((l)object0).a : false;
    }

    @Override  // q5.c
    public float getCornerSize(RectF rectF0) {
        return Math.min(rectF0.width(), rectF0.height()) * this.a;
    }

    public float getRelativePercent() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}

