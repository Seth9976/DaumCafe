package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

public final class a0 {
    public int a;
    public int b;

    public a0(ViewGroup viewGroup0) {
        super();
    }

    public int getNestedScrollAxes() {
        return this.a | this.b;
    }

    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.onNestedScrollAccepted(view0, view1, v, 0);
    }

    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
        if(v1 == 1) {
            this.b = v;
            return;
        }
        this.a = v;
    }

    public void onStopNestedScroll(View view0) {
        this.onStopNestedScroll(view0, 0);
    }

    public void onStopNestedScroll(View view0, int v) {
        if(v == 1) {
            this.b = 0;
            return;
        }
        this.a = 0;
    }
}

