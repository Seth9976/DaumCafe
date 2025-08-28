package J7;

import android.view.animation.Interpolator;
import androidx.core.view.G0;
import androidx.recyclerview.widget.z1;

public final class n extends l {
    public n() {
        super();
    }

    public n(Interpolator interpolator0) {
        super();
        this.s = interpolator0;
    }

    @Override  // J7.l
    public final void b(z1 z10) {
        G0.animate(z10.itemView).translationY(0.0f).alpha(1.0f).setDuration(this.getAddDuration()).setInterpolator(this.s).setListener(new h(this, z10)).setStartDelay(this.h(z10)).start();
    }

    @Override  // J7.l
    public final void c(z1 z10) {
        G0.animate(z10.itemView).translationY(((float)(-z10.itemView.getHeight())) * 0.25f).alpha(0.0f).setDuration(this.getRemoveDuration()).setInterpolator(this.s).setListener(new i(this, z10)).setStartDelay(this.i(z10)).start();
    }

    @Override  // J7.l
    public final void j(z1 z10) {
        int v = z10.itemView.getHeight();
        G0.setTranslationY(z10.itemView, ((float)(-v)) * 0.25f);
        G0.setAlpha(z10.itemView, 0.0f);
    }
}

