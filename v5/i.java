package v5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import q5.j;

public abstract class i extends j {
    public static final int A;
    public g z;

    public final void l(float f, float f1, float f2, float f3) {
        RectF rectF0 = this.z.v;
        if(f != rectF0.left || f1 != rectF0.top || f2 != rectF0.right || f3 != rectF0.bottom) {
            rectF0.set(f, f1, f2, f3);
            this.invalidateSelf();
        }
    }

    @Override  // q5.j
    public Drawable mutate() {
        this.z = new g(this.z);
        return this;
    }
}

