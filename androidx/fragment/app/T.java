package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.Y;

public final class t implements Y {
    public final v b;

    public t(v v0) {
        super();
        this.b = v0;
    }

    public void onChanged(F f0) {
        if(f0 != null) {
            v v0 = this.b;
            if(v.access$200(v0)) {
                View view0 = v0.requireView();
                if(view0.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if(v.access$000(v0) != null) {
                    if(A0.isLoggingEnabled(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + v.access$000(v0));
                    }
                    v.access$000(v0).setContentView(view0);
                }
            }
        }
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((F)object0));
    }
}

