package H1;

import android.annotation.SuppressLint;
import android.view.View;

public abstract class c0 extends b0 {
    public static boolean j = true;

    @Override  // H1.f0
    @SuppressLint({"NewApi"})
    public void setLeftTopRightBottom(View view0, int v, int v1, int v2, int v3) {
        if(c0.j) {
            try {
                view0.setLeftTopRightBottom(v, v1, v2, v3);
            }
            catch(NoSuchMethodError unused_ex) {
                c0.j = false;
            }
        }
    }
}

