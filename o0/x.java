package o0;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.H;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class x extends G {
    public boolean f;

    @Override  // o0.G
    public void setProperty(View view0, float f) {
        Method method0;
        if(view0 instanceof H) {
            ((H)view0).setProgress(this.get(f));
            return;
        }
        if(this.f) {
            return;
        }
        try {
            method0 = view0.getClass().getMethod("setProgress", Float.TYPE);
        }
        catch(NoSuchMethodException unused_ex) {
            this.f = true;
            method0 = null;
        }
        if(method0 != null) {
            try {
                method0.invoke(view0, this.get(f));
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.e("ViewSpline", "unable to setProgress", illegalAccessException0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.e("ViewSpline", "unable to setProgress", invocationTargetException0);
            }
        }
    }
}

