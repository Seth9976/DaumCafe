package androidx.activity.compose;

import U7.p;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.v;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;

public abstract class f {
    public static final ViewGroup.LayoutParams a;

    static {
        f.a = new ViewGroup.LayoutParams(-2, -2);
    }

    public static final void setContent(ComponentActivity componentActivity0, v v0, p p0) {
        View view0 = ((ViewGroup)componentActivity0.getWindow().getDecorView().findViewById(0x1020002)).getChildAt(0);
        ComposeView composeView0 = view0 instanceof ComposeView ? ((ComposeView)view0) : null;
        if(composeView0 != null) {
            composeView0.setParentCompositionContext(v0);
            composeView0.setContent(p0);
            return;
        }
        ComposeView composeView1 = new ComposeView(componentActivity0, null, 0, 6, null);
        composeView1.setParentCompositionContext(v0);
        composeView1.setContent(p0);
        View view1 = componentActivity0.getWindow().getDecorView();
        if(ViewTreeLifecycleOwner.get(view1) == null) {
            ViewTreeLifecycleOwner.set(view1, componentActivity0);
        }
        if(ViewTreeViewModelStoreOwner.get(view1) == null) {
            ViewTreeViewModelStoreOwner.set(view1, componentActivity0);
        }
        if(ViewTreeSavedStateRegistryOwner.get(view1) == null) {
            ViewTreeSavedStateRegistryOwner.set(view1, componentActivity0);
        }
        componentActivity0.setContentView(composeView1, f.a);
    }

    public static void setContent$default(ComponentActivity componentActivity0, v v0, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v0 = null;
        }
        f.setContent(componentActivity0, v0, p0);
    }
}

