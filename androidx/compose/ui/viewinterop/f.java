package androidx.compose.ui.viewinterop;

import O.l;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.n;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import androidx.compose.ui.w;

public abstract class f {
    public static final boolean access$containsDescendant(View view0, View view1) {
        for(ViewParent viewParent0 = view1.getParent(); viewParent0 != null; viewParent0 = viewParent0.getParent()) {
            if(viewParent0 == view0.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect access$getCurrentlyFocusedRect(FocusOwner focusOwner0, View view0, View view1) {
        int[] arr_v = new int[2];
        view0.getLocationOnScreen(arr_v);
        int[] arr_v1 = new int[2];
        view1.getLocationOnScreen(arr_v1);
        l l0 = ((FocusOwnerImpl)focusOwner0).getFocusRect();
        return l0 == null ? null : new Rect(((int)l0.getLeft()) + arr_v[0] - arr_v1[0], ((int)l0.getTop()) + arr_v[1] - arr_v1[1], ((int)l0.getRight()) + arr_v[0] - arr_v1[0], ((int)l0.getBottom()) + arr_v[1] - arr_v1[1]);
    }

    public static final View access$getView(v v0) {
        View view0 = k.requireLayoutNode(v0.getNode()).getInteropView();
        if(view0 == null) {
            throw new IllegalStateException("Could not fetch interop view");
        }
        return view0;
    }

    public static final w focusInteropModifier(w w0) {
        return n.focusTarget(n.focusTarget(w0.then(FocusGroupPropertiesElement.INSTANCE)).then(FocusTargetPropertiesElement.INSTANCE));
    }
}

