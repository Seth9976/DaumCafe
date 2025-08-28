package androidx.compose.ui.focus;

import U7.a;
import U7.l;
import androidx.compose.foundation.lazy.layout.W;
import androidx.compose.ui.layout.J0;
import androidx.compose.ui.node.h;
import androidx.compose.ui.v;

public final class FocusRestorerNode extends v implements B, u, h {
    public static final int $stable = 8;
    public a o;
    public J0 p;
    public final l q;
    public final l r;

    public FocusRestorerNode(a a0) {
        super();
        this.o = a0;
        this.q = new l() {
            {
                FocusRestorerNode.this = focusRestorerNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                FocusRequesterModifierNodeKt.saveFocusedChild(FocusRestorerNode.this);
                J0 j00 = FocusRestorerNode.access$getPinnedHandle$p(FocusRestorerNode.this);
                if(j00 != null) {
                    ((W)j00).release();
                }
                J0 j01 = FocusRequesterModifierNodeKt.pinFocusedChild(FocusRestorerNode.this);
                FocusRestorerNode.access$setPinnedHandle$p(FocusRestorerNode.this, j01);
                return FocusRequester.Companion.getDefault();
            }
        };
        this.r = new l() {
            {
                FocusRestorerNode.this = focusRestorerNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                FocusRequester focusRequester0;
                if(FocusRequesterModifierNodeKt.restoreFocusedChild(FocusRestorerNode.this)) {
                    focusRequester0 = FocusRequester.Companion.getCancel();
                }
                else {
                    a a0 = FocusRestorerNode.this.getOnRestoreFailed();
                    focusRequester0 = a0 == null ? null : ((FocusRequester)a0.invoke());
                }
                J0 j00 = FocusRestorerNode.access$getPinnedHandle$p(FocusRestorerNode.this);
                if(j00 != null) {
                    ((W)j00).release();
                }
                FocusRestorerNode.access$setPinnedHandle$p(FocusRestorerNode.this, null);
                return focusRequester0 == null ? FocusRequester.Companion.getDefault() : focusRequester0;
            }
        };
    }

    public static final J0 access$getPinnedHandle$p(FocusRestorerNode focusRestorerNode0) {
        return focusRestorerNode0.p;
    }

    public static final void access$setPinnedHandle$p(FocusRestorerNode focusRestorerNode0, J0 j00) {
        focusRestorerNode0.p = j00;
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        focusProperties0.setEnter(this.r);
        focusProperties0.setExit(this.q);
    }

    public final a getOnRestoreFailed() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        J0 j00 = this.p;
        if(j00 != null) {
            ((W)j00).release();
        }
        this.p = null;
        super.onDetach();
    }

    public final void setOnRestoreFailed(a a0) {
        this.o = a0;
    }
}

