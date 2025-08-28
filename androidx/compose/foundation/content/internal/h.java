package androidx.compose.foundation.content.internal;

import U7.l;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.g;
import kotlin.jvm.internal.A;

public final class h implements g {
    public final e b;
    public final l c;

    public h(e e0, l l0) {
        super();
        this.b = e0;
        this.c = l0;
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onChanged(b b0) {
        g.super.onChanged(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public boolean onDrop(b b0) {
        this.c.invoke(b0);
        androidx.compose.foundation.content.g g0 = ReceiveContentDragAndDropNode_androidKt.toTransferableContent(b0);
        return !A.areEqual(g0, ((androidx.compose.foundation.content.internal.b)this.b.getReceiveContentListener()).onReceive(g0));
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onEnded(b b0) {
        ((androidx.compose.foundation.content.internal.b)this.b.getReceiveContentListener()).onDragEnd();
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onEntered(b b0) {
        ((androidx.compose.foundation.content.internal.b)this.b.getReceiveContentListener()).onDragEnter();
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onExited(b b0) {
        ((androidx.compose.foundation.content.internal.b)this.b.getReceiveContentListener()).onDragExit();
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onMoved(b b0) {
        g.super.onMoved(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onStarted(b b0) {
        ((androidx.compose.foundation.content.internal.b)this.b.getReceiveContentListener()).onDragStart();
    }
}

