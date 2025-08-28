package androidx.compose.foundation.draganddrop;

import U7.l;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.draganddrop.g;
import androidx.compose.ui.node.m;
import kotlin.jvm.internal.A;

public final class c extends m {
    public l q;
    public g r;
    public d s;

    public c(l l0, g g0) {
        super();
        this.q = l0;
        this.r = g0;
    }

    public static final l access$getShouldStartDragAndDrop$p(c c0) {
        return c0.q;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.s = (d)this.b(DragAndDropNodeKt.DragAndDropModifierNode(new DragAndDropTargetNode.createAndAttachDragAndDropModifierNode.1(this), this.r));
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        d d0 = this.s;
        A.checkNotNull(d0);
        this.c(d0);
    }

    public final void update(l l0, g g0) {
        this.q = l0;
        if(!A.areEqual(g0, this.r)) {
            d d0 = this.s;
            if(d0 != null) {
                this.c(d0);
            }
            this.r = g0;
            this.s = (d)this.b(DragAndDropNodeKt.DragAndDropModifierNode(new DragAndDropTargetNode.createAndAttachDragAndDropModifierNode.1(this), this.r));
        }
    }
}

