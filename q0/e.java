package q0;

import android.view.View;
import android.view.ViewGroup.OnHierarchyChangeListener;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class e implements ViewGroup.OnHierarchyChangeListener {
    public final CoordinatorLayout b;

    public e(CoordinatorLayout coordinatorLayout0) {
        super();
        this.b = coordinatorLayout0;
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewAdded(View view0, View view1) {
        ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0 = this.b.s;
        if(viewGroup$OnHierarchyChangeListener0 != null) {
            viewGroup$OnHierarchyChangeListener0.onChildViewAdded(view0, view1);
        }
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewRemoved(View view0, View view1) {
        this.b.g(2);
        ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0 = this.b.s;
        if(viewGroup$OnHierarchyChangeListener0 != null) {
            viewGroup$OnHierarchyChangeListener0.onChildViewRemoved(view0, view1);
        }
    }
}

