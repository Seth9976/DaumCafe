package I1;

import android.graphics.drawable.Animatable2.AnimationCallback;
import android.graphics.drawable.Drawable;

public abstract class c {
    public b a;

    public c() {
        super();
    }

    public final Animatable2.AnimationCallback a() {
        if(this.a == null) {
            this.a = new b(this);
        }
        return this.a;
    }

    public void onAnimationEnd(Drawable drawable0) {
    }

    public void onAnimationStart(Drawable drawable0) {
    }
}

