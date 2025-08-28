package J7;

import android.view.View;
import androidx.core.view.G0;
import androidx.core.view.a1;

public final class e extends k {
    public final g a;
    public final a1 b;
    public final l c;

    public e(l l0, g g0, a1 a10) {
        super();
        this.c = l0;
        this.a = g0;
        this.b = a10;
    }

    @Override  // J7.k
    public void onAnimationEnd(View view0) {
        this.b.setListener(null);
        G0.setAlpha(view0, 1.0f);
        G0.setTranslationX(view0, 0.0f);
        G0.setTranslationY(view0, 0.0f);
        this.c.dispatchChangeFinished(this.a.oldHolder, true);
        this.c.r.remove(this.a.oldHolder);
        this.c.e();
    }

    @Override  // J7.k
    public void onAnimationStart(View view0) {
        this.c.dispatchChangeStarting(this.a.oldHolder, true);
    }
}

