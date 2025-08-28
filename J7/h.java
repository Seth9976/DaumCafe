package J7;

import K7.a;
import android.view.View;
import androidx.recyclerview.widget.z1;

public final class h extends k {
    public final z1 a;
    public final l b;

    public h(l l0, z1 z10) {
        this.b = l0;
        super();
        this.a = z10;
    }

    @Override  // J7.k
    public void onAnimationCancel(View view0) {
        a.clear(view0);
    }

    @Override  // J7.k
    public void onAnimationEnd(View view0) {
        a.clear(view0);
        this.b.dispatchAddFinished(this.a);
        this.b.o.remove(this.a);
        this.b.e();
    }

    @Override  // J7.k
    public void onAnimationStart(View view0) {
        this.b.dispatchAddStarting(this.a);
    }
}

