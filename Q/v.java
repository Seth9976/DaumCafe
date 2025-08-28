package q;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p.d;

public final class v extends FrameLayout implements d {
    public final CollapsibleActionView b;

    public v(View view0) {
        super(view0.getContext());
        this.b = (CollapsibleActionView)view0;
        this.addView(view0);
    }

    @Override  // p.d
    public void onActionViewCollapsed() {
        this.b.onActionViewCollapsed();
    }

    @Override  // p.d
    public void onActionViewExpanded() {
        this.b.onActionViewExpanded();
    }
}

