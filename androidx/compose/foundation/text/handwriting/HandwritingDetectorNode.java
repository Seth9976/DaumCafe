package androidx.compose.foundation.text.handwriting;

import U7.a;
import androidx.compose.foundation.text.input.internal.r;
import androidx.compose.foundation.text.input.internal.x;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.m;
import kotlin.LazyThreadSafetyMode;
import kotlin.l;
import kotlin.n;

public final class HandwritingDetectorNode extends m implements c1 {
    public a q;
    public final l r;
    public final StylusHandwritingNodeWithNegativePadding s;

    public HandwritingDetectorNode(a a0) {
        super();
        this.q = a0;
        androidx.compose.foundation.text.handwriting.HandwritingDetectorNode.composeImm.2 handwritingDetectorNode$composeImm$20 = new a() {
            {
                HandwritingDetectorNode.this = handwritingDetectorNode0;
                super(0);
            }

            public final r invoke() {
                return x.ComposeInputMethodManager(androidx.compose.ui.node.l.requireView(HandwritingDetectorNode.this));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.r = n.lazy(LazyThreadSafetyMode.NONE, handwritingDetectorNode$composeImm$20);
        this.s = (StylusHandwritingNodeWithNegativePadding)this.b(new StylusHandwritingNodeWithNegativePadding(new a() {
            {
                HandwritingDetectorNode.this = handwritingDetectorNode0;
                super(0);
            }

            public final Boolean invoke() {
                HandwritingDetectorNode.this.getCallback().invoke();
                HandwritingDetectorNode.access$getComposeImm(HandwritingDetectorNode.this).prepareStylusHandwritingDelegation();
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }));
    }

    public static final r access$getComposeImm(HandwritingDetectorNode handwritingDetectorNode0) {
        return (r)handwritingDetectorNode0.r.getValue();
    }

    public final a getCallback() {
        return this.q;
    }

    public final StylusHandwritingNodeWithNegativePadding getPointerInputNode() {
        return this.s;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        this.s.onCancelPointerInput();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        this.s.onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    public final void setCallback(a a0) {
        this.q = a0;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }
}

