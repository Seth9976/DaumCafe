package androidx.compose.foundation.content.internal;

import Z7.B;
import androidx.compose.foundation.content.d;
import androidx.compose.foundation.content.g;

public final class b implements d {
    public int a;
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override  // androidx.compose.foundation.content.d
    public void onDragEnd() {
        ((b)this.b.getReceiveContentNode().getReceiveContentListener()).onDragEnd();
        this.a = 0;
    }

    @Override  // androidx.compose.foundation.content.d
    public void onDragEnter() {
        int v = this.a + 1;
        this.a = v;
        c c0 = this.b;
        if(v == 1) {
            ((b)c0.getReceiveContentNode().getReceiveContentListener()).onDragEnter();
        }
        d d0 = c.access$getParentReceiveContentListener(c0);
        if(d0 != null) {
            ((b)d0).onDragEnter();
        }
    }

    @Override  // androidx.compose.foundation.content.d
    public void onDragExit() {
        int v = this.a;
        int v1 = B.coerceAtLeast(v - 1, 0);
        this.a = v1;
        c c0 = this.b;
        if(v1 == 0 && v > 0) {
            ((b)c0.getReceiveContentNode().getReceiveContentListener()).onDragExit();
        }
        d d0 = c.access$getParentReceiveContentListener(c0);
        if(d0 != null) {
            ((b)d0).onDragExit();
        }
    }

    @Override  // androidx.compose.foundation.content.d
    public void onDragStart() {
        this.a = 0;
        ((b)this.b.getReceiveContentNode().getReceiveContentListener()).onDragStart();
    }

    @Override  // androidx.compose.foundation.content.d
    public g onReceive(g g0) {
        c c0 = this.b;
        g g1 = ((b)c0.getReceiveContentNode().getReceiveContentListener()).onReceive(g0);
        if(g1 == null) {
            return null;
        }
        d d0 = c.access$getParentReceiveContentListener(c0);
        return d0 == null ? g1 : ((b)d0).onReceive(g1);
    }
}

