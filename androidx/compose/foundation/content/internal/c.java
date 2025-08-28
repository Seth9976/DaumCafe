package androidx.compose.foundation.content.internal;

import androidx.compose.foundation.content.ReceiveContentNode;
import androidx.compose.foundation.content.d;

public final class c extends e {
    public static final int $stable = 8;
    public final ReceiveContentNode a;
    public final b b;

    public c(ReceiveContentNode receiveContentNode0) {
        super();
        this.a = receiveContentNode0;
        this.b = new b(this);
    }

    public static final d access$getParentReceiveContentListener(c c0) {
        e e0 = g.getReceiveContentConfiguration(c0.a);
        return e0 == null ? null : e0.getReceiveContentListener();
    }

    @Override  // androidx.compose.foundation.content.internal.e
    public d getReceiveContentListener() {
        return this.b;
    }

    public final ReceiveContentNode getReceiveContentNode() {
        return this.a;
    }
}

