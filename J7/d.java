package J7;

import android.view.View;
import androidx.core.view.G0;
import androidx.core.view.a1;
import androidx.recyclerview.widget.z1;

public final class d extends k {
    public final z1 a;
    public final int b;
    public final int c;
    public final a1 d;
    public final l e;

    public d(l l0, z1 z10, int v, int v1, a1 a10) {
        super();
        this.e = l0;
        this.a = z10;
        this.b = v;
        this.c = v1;
        this.d = a10;
    }

    @Override  // J7.k
    public void onAnimationCancel(View view0) {
        if(this.b != 0) {
            G0.setTranslationX(view0, 0.0f);
        }
        if(this.c != 0) {
            G0.setTranslationY(view0, 0.0f);
        }
    }

    @Override  // J7.k
    public void onAnimationEnd(View view0) {
        this.d.setListener(null);
        this.e.dispatchMoveFinished(this.a);
        this.e.p.remove(this.a);
        this.e.e();
    }

    @Override  // J7.k
    public void onAnimationStart(View view0) {
        this.e.dispatchMoveStarting(this.a);
    }
}

