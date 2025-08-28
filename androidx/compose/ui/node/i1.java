package androidx.compose.ui.node;

import androidx.compose.ui.v;

public final class i1 extends v {
    public static final int $stable = 8;
    public boolean o;

    public i1() {
        super();
        this.setAggregateChildKindSet$ui_release(0);
    }

    public final boolean getAttachHasBeenRun() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.o = true;
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.o = false;
    }

    public final void setAttachHasBeenRun(boolean z) {
        this.o = z;
    }

    @Override
    public String toString() {
        return "<tail>";
    }
}

