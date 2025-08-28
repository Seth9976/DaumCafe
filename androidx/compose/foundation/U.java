package androidx.compose.foundation;

import U7.a;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.semantics.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;

public class u extends AbstractClickableNode {
    public static final int $stable;

    public u(o o0, Y y0, boolean z, String s, l l0, a a0, s s1) {
        super(o0, y0, z, s, l0, a0, null);
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public Object clickPointerInput(H h0, d d0) {
        Object object0 = TapGestureDetectorKt.detectTapAndPress(h0, new ClickableNode.clickPointerInput.2(this, null), new ClickableNode.clickPointerInput.3(this), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    public final void update-QzZPfjk(o o0, Y y0, boolean z, String s, l l0, a a0) {
        this.g(o0, y0, z, s, l0, a0);
    }
}

