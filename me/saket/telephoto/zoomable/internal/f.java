package me.saket.telephoto.zoomable.internal;

import android.view.View;

public final class f implements e {
    public final View a;

    public f(View view0) {
        super();
        this.a = view0;
    }

    @Override  // me.saket.telephoto.zoomable.internal.e
    public void performHapticFeedback() {
        int v = d.INSTANCE.getGESTURE_END();
        this.a.performHapticFeedback(v);
    }
}

