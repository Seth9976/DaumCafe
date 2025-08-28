package H1;

import G0.j;
import android.annotation.SuppressLint;
import android.os.Build.VERSION;
import android.view.View;

public class d0 extends c0 {
    public static boolean k = true;

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void setTransitionVisibility(View view0, int v) {
        if(Build.VERSION.SDK_INT == 28) {
            super.setTransitionVisibility(view0, v);
            return;
        }
        if(d0.k) {
            try {
                j.l(v, view0);
            }
            catch(NoSuchMethodError unused_ex) {
                d0.k = false;
            }
        }
    }
}

