package H1;

import android.view.View;
import android.view.ViewGroup;

public final class g0 extends J {
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final j0 e;

    public g0(j0 j00, ViewGroup viewGroup0, View view0, View view1) {
        this.e = j00;
        this.b = viewGroup0;
        this.c = view0;
        this.d = view1;
        super();
    }

    @Override  // H1.J
    public void onTransitionEnd(I i0) {
        this.d.setTag(y.save_overlay_view, null);
        new U(this.b).remove(this.c);
        i0.removeListener(this);
    }

    @Override  // H1.J
    public void onTransitionPause(I i0) {
        new U(this.b).remove(this.c);
    }

    @Override  // H1.J
    public void onTransitionResume(I i0) {
        View view0 = this.c;
        if(view0.getParent() == null) {
            new U(this.b).add(view0);
            return;
        }
        this.e.cancel();
    }
}

