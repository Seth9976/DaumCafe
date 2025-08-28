package O0;

import G0.u;
import G0.x;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.G0;

public final class c extends x {
    public final d b;

    public c(d d0) {
        this.b = d0;
        super();
    }

    @Override  // G0.x
    public u createAccessibilityNodeInfo(int v) {
        return u.obtain(this.b.f(v));
    }

    @Override  // G0.x
    public u findFocus(int v) {
        int v1 = v == 2 ? this.b.k : this.b.l;
        return v1 == 0x80000000 ? null : this.createAccessibilityNodeInfo(v1);
    }

    @Override  // G0.x
    public boolean performAction(int v, int v1, Bundle bundle0) {
        d d0 = this.b;
        View view0 = d0.i;
        if(v != -1) {
            switch(v1) {
                case 1: {
                    return d0.requestKeyboardFocusForVirtualView(v);
                }
                case 2: {
                    return d0.clearKeyboardFocusForVirtualView(v);
                }
                case 0x40: {
                    if(d0.h.isEnabled() && d0.h.isTouchExplorationEnabled()) {
                        int v2 = d0.k;
                        if(v2 != v) {
                            if(v2 != 0x80000000) {
                                d0.k = 0x80000000;
                                d0.i.invalidate();
                                d0.sendEventForVirtualView(v2, 0x10000);
                            }
                            d0.k = v;
                            view0.invalidate();
                            d0.sendEventForVirtualView(v, 0x8000);
                            return true;
                        }
                    }
                    break;
                }
                case 0x80: {
                    if(d0.k == v) {
                        d0.k = 0x80000000;
                        view0.invalidate();
                        d0.sendEventForVirtualView(v, 0x10000);
                        return true;
                    }
                    break;
                }
                default: {
                    return d0.g(v, v1);
                }
            }
            return false;
        }
        return G0.performAccessibilityAction(view0, v1, bundle0);
    }
}

