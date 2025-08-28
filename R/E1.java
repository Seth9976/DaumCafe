package r;

import android.content.Context;
import android.os.Build.VERSION;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import q.p;

public final class e1 extends Z0 implements a1 {
    public a1 J;
    public static final Method K;

    static {
        if(Build.VERSION.SDK_INT <= 28) {
            try {
                e1.K = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    public e1(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
    }

    @Override  // r.Z0
    public final H0 a(Context context0, boolean z) {
        H0 h00 = new d1(context0, z);
        ((d1)h00).setHoverListener(this);
        return h00;
    }

    @Override  // r.a1
    public void onItemHoverEnter(p p0, MenuItem menuItem0) {
        a1 a10 = this.J;
        if(a10 != null) {
            a10.onItemHoverEnter(p0, menuItem0);
        }
    }

    @Override  // r.a1
    public void onItemHoverExit(p p0, MenuItem menuItem0) {
        a1 a10 = this.J;
        if(a10 != null) {
            a10.onItemHoverExit(p0, menuItem0);
        }
    }

    public void setEnterTransition(Object object0) {
        b1.a(this.G, ((Transition)object0));
    }

    public void setExitTransition(Object object0) {
        b1.b(this.G, ((Transition)object0));
    }

    public void setHoverListener(a1 a10) {
        this.J = a10;
    }

    public void setTouchModal(boolean z) {
        L l0 = this.G;
        if(Build.VERSION.SDK_INT <= 28) {
            Method method0 = e1.K;
            if(method0 != null) {
                try {
                    method0.invoke(l0, Boolean.valueOf(z));
                }
                catch(Exception unused_ex) {
                    Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        }
        else {
            c1.a(l0, z);
        }
    }
}

