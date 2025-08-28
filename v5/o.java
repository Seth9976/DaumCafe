package v5;

import G0.g;
import G0.i;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.G0;

public final class o implements View.OnAttachStateChangeListener {
    public final q b;

    public o(q q0) {
        super();
        this.b = q0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        q q0 = this.b;
        if(q0.v != null) {
            AccessibilityManager accessibilityManager0 = q0.u;
            if(accessibilityManager0 != null && G0.isAttachedToWindow(q0)) {
                i.addTouchExplorationStateChangeListener(accessibilityManager0, q0.v);
            }
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        q q0 = this.b;
        g g0 = q0.v;
        if(g0 != null) {
            AccessibilityManager accessibilityManager0 = q0.u;
            if(accessibilityManager0 != null) {
                i.removeTouchExplorationStateChangeListener(accessibilityManager0, g0);
            }
        }
    }
}

