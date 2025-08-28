package s5;

import S4.e;
import android.view.View;

public final class n implements e {
    public final v a;

    public n(v v0) {
        super();
        this.a = v0;
    }

    @Override  // S4.e
    public void onDismiss(View view0) {
        if(view0.getParent() != null) {
            view0.setVisibility(8);
        }
        C.b().dismiss(this.a.z, 0);
    }

    @Override  // S4.e
    public void onDragStateChanged(int v) {
        v v1 = this.a;
        switch(v) {
            case 0: {
                C.b().restoreTimeoutIfPaused(v1.z);
                return;
            }
            case 1: 
            case 2: {
                C.b().pauseTimeout(v1.z);
            }
        }
    }
}

