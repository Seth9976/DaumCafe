package androidx.compose.foundation.content;

import U7.l;
import androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt;
import androidx.compose.foundation.content.internal.a;
import androidx.compose.foundation.content.internal.c;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.modifier.f;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.m;
import kotlin.L;
import kotlin.t;

public final class ReceiveContentNode extends m implements g, h {
    public static final int $stable = 8;
    public d q;
    public final f r;

    public ReceiveContentNode(d d0) {
        super();
        this.q = d0;
        c c0 = new c(this);
        this.r = androidx.compose.ui.modifier.h.modifierLocalMapOf(t.to(androidx.compose.foundation.content.internal.g.getModifierLocalReceiveContent(), c0));
        this.b(ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode(c0, new l() {
            {
                ReceiveContentNode.this = receiveContentNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((b)object0));
                return L.INSTANCE;
            }

            public final void invoke(b b0) {
                a.dragAndDropRequestPermission(ReceiveContentNode.this, b0);
            }
        }));
    }

    @Override  // androidx.compose.ui.modifier.g
    public Object getCurrent(androidx.compose.ui.modifier.c c0) {
        return g.super.getCurrent(c0);
    }

    @Override  // androidx.compose.ui.modifier.g
    public f getProvidedValues() {
        return this.r;
    }

    public final d getReceiveContentListener() {
        return this.q;
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(androidx.compose.ui.modifier.c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public final void setReceiveContentListener(d d0) {
        this.q = d0;
    }

    public final void updateNode(d d0) {
        this.q = d0;
    }
}

