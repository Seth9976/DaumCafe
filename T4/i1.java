package t4;

import android.app.Dialog;

public final class i1 extends v0 {
    public final Dialog a;
    public final j1 b;

    public i1(j1 j10, Dialog dialog0) {
        this.b = j10;
        this.a = dialog0;
        super();
    }

    @Override  // t4.v0
    public final void zaa() {
        this.b.c.d.set(null);
        this.b.c.c();
        Dialog dialog0 = this.a;
        if(dialog0.isShowing()) {
            dialog0.dismiss();
        }
    }
}

