package H1;

import android.view.View;
import java.util.ArrayList;

public final class r implements H {
    public final View b;
    public final ArrayList c;

    public r(View view0, ArrayList arrayList0) {
        super();
        this.b = view0;
        this.c = arrayList0;
    }

    @Override  // H1.H
    public void onTransitionCancel(I i0) {
    }

    @Override  // H1.H
    public void onTransitionEnd(I i0) {
        i0.removeListener(this);
        this.b.setVisibility(8);
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((View)arrayList0.get(v1)).setVisibility(0);
        }
    }

    @Override  // H1.H
    public void onTransitionPause(I i0) {
    }

    @Override  // H1.H
    public void onTransitionResume(I i0) {
    }

    @Override  // H1.H
    public void onTransitionStart(I i0) {
        i0.removeListener(this);
        i0.addListener(this);
    }
}

