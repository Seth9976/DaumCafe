package androidx.core.splashscreen;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.view.ViewGroup;
import android.window.SplashScreenView;

public final class l implements ViewGroup.OnHierarchyChangeListener {
    public final n b;
    public final Activity c;

    public l(n n0, Activity activity0) {
        super();
        this.b = n0;
        this.c = activity0;
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewAdded(View view0, View view1) {
        if(k.B(view1)) {
            boolean z = this.b.computeDecorFitsWindow(((SplashScreenView)view1));
            this.b.setMDecorFitWindowInsets(z);
            ((ViewGroup)this.c.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
        }
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewRemoved(View view0, View view1) {
    }
}

