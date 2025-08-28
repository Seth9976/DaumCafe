package H1;

import android.annotation.SuppressLint;
import android.view.View;

public abstract class a0 extends f0 {
    public static boolean f = true;

    @Override  // H1.f0
    public void clearNonTransitionAlpha(View view0) {
    }

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public float getTransitionAlpha(View view0) {
        if(a0.f) {
            try {
                return view0.getTransitionAlpha();
            }
            catch(NoSuchMethodError unused_ex) {
                a0.f = false;
            }
        }
        return view0.getAlpha();
    }

    @Override  // H1.f0
    public void saveNonTransitionAlpha(View view0) {
    }

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void setTransitionAlpha(View view0, float f) {
        if(a0.f) {
            try {
                view0.setTransitionAlpha(f);
                return;
            }
            catch(NoSuchMethodError unused_ex) {
                a0.f = false;
            }
        }
        view0.setAlpha(f);
    }
}

