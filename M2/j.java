package M2;

import D2.r;
import D2.s;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.X;

public final class j implements s {
    public j() {
        super();
    }

    public X decode(Drawable drawable0, int v, int v1, r r0) {
        return drawable0 != null ? new h(drawable0) : null;  // 初始化器: LM2/f;-><init>(Landroid/graphics/drawable/Drawable;)V
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((Drawable)object0), v, v1, r0);
    }

    public boolean handles(Drawable drawable0, r r0) {
        return true;
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((Drawable)object0), r0);
    }
}

