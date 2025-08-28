package androidx.compose.foundation;

import U7.a;
import androidx.compose.foundation.gestures.E;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.v;

public final class ScrollSemanticsModifierNode extends v implements f1 {
    public ScrollState o;
    public boolean p;
    public E q;
    public boolean r;
    public boolean s;

    public ScrollSemanticsModifierNode(ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2) {
        super();
        this.o = scrollState0;
        this.p = z;
        this.q = e0;
        this.r = z1;
        this.s = z2;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        SemanticsPropertiesKt.setTraversalGroup(w0, true);
        m m0 = new m(new a() {
            {
                ScrollSemanticsModifierNode.this = scrollSemanticsModifierNode0;
                super(0);
            }

            public final Float invoke() {
                return (float)ScrollSemanticsModifierNode.this.getState().getValue();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a() {
            {
                ScrollSemanticsModifierNode.this = scrollSemanticsModifierNode0;
                super(0);
            }

            public final Float invoke() {
                return (float)ScrollSemanticsModifierNode.this.getState().getMaxValue();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, this.p);
        if(this.s) {
            SemanticsPropertiesKt.setVerticalScrollAxisRange(w0, m0);
            return;
        }
        SemanticsPropertiesKt.setHorizontalScrollAxisRange(w0, m0);
    }

    public final E getFlingBehavior() {
        return this.q;
    }

    public final boolean getReverseScrolling() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    public final ScrollState getState() {
        return this.o;
    }

    public final boolean isScrollable() {
        return this.r;
    }

    public final boolean isVertical() {
        return this.s;
    }

    public final void setFlingBehavior(E e0) {
        this.q = e0;
    }

    public final void setReverseScrolling(boolean z) {
        this.p = z;
    }

    public final void setScrollable(boolean z) {
        this.r = z;
    }

    public final void setState(ScrollState scrollState0) {
        this.o = scrollState0;
    }

    public final void setVertical(boolean z) {
        this.s = z;
    }
}

