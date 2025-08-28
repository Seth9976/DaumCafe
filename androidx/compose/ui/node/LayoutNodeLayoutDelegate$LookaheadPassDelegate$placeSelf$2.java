package androidx.compose.ui.node;

import U7.a;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LayoutNodeLayoutDelegate.LookaheadPassDelegate.placeSelf.2 extends Lambda implements a {
    final X0 $owner;
    final long $position;

    public LayoutNodeLayoutDelegate.LookaheadPassDelegate.placeSelf.2(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, X0 x00, long v) {
        LayoutNodeLayoutDelegate.this = layoutNodeLayoutDelegate0;
        this.$owner = x00;
        this.$position = v;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        M0 m00 = null;
        if(d0.isOutMostLookaheadRoot(LayoutNodeLayoutDelegate.access$getLayoutNode$p(LayoutNodeLayoutDelegate.this))) {
            NodeCoordinator nodeCoordinator0 = LayoutNodeLayoutDelegate.this.getOuterCoordinator().getWrappedBy$ui_release();
            if(nodeCoordinator0 != null) {
                m00 = nodeCoordinator0.getPlacementScope();
            }
        }
        else {
            NodeCoordinator nodeCoordinator1 = LayoutNodeLayoutDelegate.this.getOuterCoordinator().getWrappedBy$ui_release();
            if(nodeCoordinator1 != null) {
                k0 k00 = nodeCoordinator1.getLookaheadDelegate();
                if(k00 != null) {
                    m00 = k00.getPlacementScope();
                }
            }
        }
        if(m00 == null) {
            m00 = ((AndroidComposeView)this.$owner).getPlacementScope();
        }
        k0 k01 = LayoutNodeLayoutDelegate.this.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k01);
        M0.place-70tqf50$default(m00, k01, this.$position, 0.0f, 2, null);
    }
}

