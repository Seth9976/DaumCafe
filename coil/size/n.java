package coil.size;

import android.view.View;

public abstract class n {
    public static final ViewSizeResolver create(View view0) {
        return n.create$default(view0, false, 2, null);
    }

    public static final ViewSizeResolver create(View view0, boolean z) {
        return new h(view0, z);
    }

    public static ViewSizeResolver create$default(View view0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return n.create(view0, z);
    }
}

