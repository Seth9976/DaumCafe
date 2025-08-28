package J7;

import android.view.View;
import androidx.core.view.G0;
import androidx.core.view.a1;

public final class f extends k {
    public final g a;
    public final a1 b;
    public final View c;
    public final l d;

    public f(l l0, g g0, a1 a10, View view0) {
        super();
        this.d = l0;
        this.a = g0;
        this.b = a10;
        this.c = view0;
    }

    @Override  // J7.k
    public void onAnimationEnd(View view0) {
        this.b.setListener(null);
        G0.setAlpha(this.c, 1.0f);
        G0.setTranslationX(this.c, 0.0f);
        G0.setTranslationY(this.c, 0.0f);
        this.d.dispatchChangeFinished(this.a.newHolder, false);
        this.d.r.remove(this.a.newHolder);
        this.d.e();
    }

    @Override  // J7.k
    public void onAnimationStart(View view0) {
        this.d.dispatchChangeStarting(this.a.newHolder, false);
    }
}

