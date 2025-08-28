package androidx.compose.ui.node;

import androidx.compose.runtime.a;
import androidx.compose.ui.platform.AndroidComposeView;

public final class m1 extends a {
    public static final int $stable;

    public m1(LayoutNode layoutNode0) {
        super(layoutNode0);
    }

    @Override  // androidx.compose.runtime.a
    public final void a() {
        ((LayoutNode)this.getRoot()).removeAll$ui_release();
    }

    public void insertBottomUp(int v, LayoutNode layoutNode0) {
        ((LayoutNode)this.getCurrent()).insertAt$ui_release(v, layoutNode0);
    }

    @Override  // androidx.compose.runtime.a
    public void insertBottomUp(int v, Object object0) {
        this.insertBottomUp(v, ((LayoutNode)object0));
    }

    public void insertTopDown(int v, LayoutNode layoutNode0) {
    }

    @Override  // androidx.compose.runtime.a
    public void insertTopDown(int v, Object object0) {
        this.insertTopDown(v, ((LayoutNode)object0));
    }

    @Override  // androidx.compose.runtime.a
    public void move(int v, int v1, int v2) {
        ((LayoutNode)this.getCurrent()).move$ui_release(v, v1, v2);
    }

    @Override  // androidx.compose.runtime.a
    public void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override  // androidx.compose.runtime.a
    public void onEndChanges() {
        super.onEndChanges();
        X0 x00 = ((LayoutNode)this.getRoot()).getOwner$ui_release();
        if(x00 != null) {
            ((AndroidComposeView)x00).onEndApplyChanges();
        }
    }

    @Override  // androidx.compose.runtime.a
    public void remove(int v, int v1) {
        ((LayoutNode)this.getCurrent()).removeAt$ui_release(v, v1);
    }
}

