package s5;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import com.google.android.material.internal.X;

public final class i implements Runnable {
    public final v b;

    public i(v v0) {
        super();
        this.b = v0;
    }

    @Override
    public void run() {
        v v0 = this.b;
        if(v0.i != null) {
            Context context0 = v0.h;
            if(context0 != null) {
                int v1 = X.getCurrentWindowBounds(context0).height();
                int[] arr_v = new int[2];
                v0.i.getLocationInWindow(arr_v);
                int v2 = arr_v[1];
                int v3 = v1 - (v0.i.getHeight() + v2) + ((int)v0.i.getTranslationY());
                int v4 = v0.t;
                if(v3 >= v4) {
                    v0.u = v4;
                    return;
                }
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = v0.i.getLayoutParams();
                if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(v.F, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                v0.u = v0.t;
                ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin = v0.t - v3 + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
                v0.i.requestLayout();
            }
        }
    }
}

