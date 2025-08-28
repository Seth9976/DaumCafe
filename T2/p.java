package T2;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;
import com.bumptech.glide.request.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class p implements ViewTreeObserver.OnPreDrawListener {
    public final WeakReference b;

    public p(q q0) {
        super();
        this.b = new WeakReference(q0);
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        if(Log.isLoggable("ViewTarget", 2)) {
            Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
        }
        q q0 = (q)this.b.get();
        if(q0 != null) {
            ArrayList arrayList0 = q0.b;
            if(!arrayList0.isEmpty()) {
                View view0 = q0.a;
                int v = view0.getPaddingLeft();
                int v1 = view0.getPaddingRight();
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                int v2 = 0;
                int v3 = viewGroup$LayoutParams0 == null ? 0 : viewGroup$LayoutParams0.width;
                int v4 = q0.a(view0.getWidth(), v3, v1 + v);
                int v5 = view0.getPaddingTop();
                int v6 = view0.getPaddingBottom();
                ViewGroup.LayoutParams viewGroup$LayoutParams1 = view0.getLayoutParams();
                if(viewGroup$LayoutParams1 != null) {
                    v2 = viewGroup$LayoutParams1.height;
                }
                int v7 = q0.a(view0.getHeight(), v2, v6 + v5);
                if((v4 > 0 || v4 == 0x80000000) && (v7 > 0 || v7 == 0x80000000)) {
                    for(Object object0: new ArrayList(arrayList0)) {
                        ((k)(((m)object0))).onSizeReady(v4, v7);
                    }
                    ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
                    if(viewTreeObserver0.isAlive()) {
                        viewTreeObserver0.removeOnPreDrawListener(q0.d);
                    }
                    q0.d = null;
                    arrayList0.clear();
                }
            }
        }
        return true;
    }
}

