package q5;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.V;

public abstract class k {
    public static d a(int v) {
        switch(v) {
            case 0: {
                return new m();
            }
            case 1: {
                return new e();
            }
            default: {
                return new m();
            }
        }
    }

    public static void setElevation(View view0, float f) {
        Drawable drawable0 = view0.getBackground();
        if(drawable0 instanceof j) {
            ((j)drawable0).setElevation(f);
        }
    }

    public static void setParentAbsoluteElevation(View view0) {
        Drawable drawable0 = view0.getBackground();
        if(drawable0 instanceof j) {
            k.setParentAbsoluteElevation(view0, ((j)drawable0));
        }
    }

    public static void setParentAbsoluteElevation(View view0, j j0) {
        if(j0.isElevationOverlayEnabled()) {
            j0.setParentAbsoluteElevation(V.getParentAbsoluteElevation(view0));
        }
    }
}

