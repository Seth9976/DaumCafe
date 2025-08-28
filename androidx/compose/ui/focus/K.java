package androidx.compose.ui.focus;

import O.l;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;

public abstract class k {
    public static final l calculateBoundingRect(View view0) {
        int[] arr_v = j.Companion.getTempCoordinates();
        view0.getLocationInWindow(arr_v);
        int v = arr_v[0];
        return new l(((float)v), ((float)arr_v[1]), ((float)v) + ((float)view0.getWidth()), ((float)arr_v[1]) + ((float)view0.getHeight()));
    }

    public static final boolean requestInteropFocus(View view0, Integer integer0, Rect rect0) {
        if(integer0 == null) {
            return view0.requestFocus();
        }
        if(!(view0 instanceof ViewGroup)) {
            return view0.requestFocus(((int)integer0), rect0);
        }
        if(((ViewGroup)view0).isFocused()) {
            return true;
        }
        if(((ViewGroup)view0).isFocusable() && !view0.hasFocus()) {
            return view0.requestFocus(((int)integer0), rect0);
        }
        if(view0 instanceof AndroidComposeView) {
            return view0.requestFocus(((int)integer0), rect0);
        }
        if(rect0 != null) {
            View view1 = FocusFinder.getInstance().findNextFocusFromRect(((ViewGroup)view0), rect0, ((int)integer0));
            return view1 == null ? view0.requestFocus(((int)integer0), rect0) : view1.requestFocus(((int)integer0), rect0);
        }
        View view2 = view0.hasFocus() ? view0.findFocus() : null;
        View view3 = FocusFinder.getInstance().findNextFocus(((ViewGroup)view0), view2, ((int)integer0));
        return view3 == null ? view0.requestFocus(((int)integer0)) : view3.requestFocus(((int)integer0));
    }

    public static final Integer toAndroidFocusDirection-3ESFkO8(int v) {
        d d0 = e.Companion;
        if(e.equals-impl0(v, d0.getUp-dhqQ-8s())) {
            return 33;
        }
        if(e.equals-impl0(v, d0.getDown-dhqQ-8s())) {
            return 130;
        }
        if(e.equals-impl0(v, d0.getLeft-dhqQ-8s())) {
            return 17;
        }
        if(e.equals-impl0(v, d0.getRight-dhqQ-8s())) {
            return 66;
        }
        if(e.equals-impl0(v, d0.getNext-dhqQ-8s())) {
            return 2;
        }
        return e.equals-impl0(v, d0.getPrevious-dhqQ-8s()) ? 1 : null;
    }

    public static final e toFocusDirection(int v) {
        switch(v) {
            case 1: {
                return e.box-impl(e.Companion.getPrevious-dhqQ-8s());
            }
            case 2: {
                return e.box-impl(e.Companion.getNext-dhqQ-8s());
            }
            case 17: {
                return e.box-impl(e.Companion.getLeft-dhqQ-8s());
            }
            case 33: {
                return e.box-impl(e.Companion.getUp-dhqQ-8s());
            }
            case 66: {
                return e.box-impl(e.Companion.getRight-dhqQ-8s());
            }
            case 130: {
                return e.box-impl(e.Companion.getDown-dhqQ-8s());
            }
            default: {
                return null;
            }
        }
    }

    public static final LayoutDirection toLayoutDirection(int v) {
        switch(v) {
            case 0: {
                return LayoutDirection.Ltr;
            }
            case 1: {
                return LayoutDirection.Rtl;
            }
            default: {
                return null;
            }
        }
    }
}

