package androidx.compose.foundation.relocation;

import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public final class f extends v {
    public static final int $stable = 8;
    public b o;

    public f(b b0) {
        super();
        this.o = b0;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.updateRequester(this.o);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        b b0 = this.o;
        if(b0 instanceof BringIntoViewRequesterImpl) {
            A.checkNotNull(b0, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((BringIntoViewRequesterImpl)b0).getModifiers().remove(this);
        }
    }

    public final void updateRequester(b b0) {
        b b1 = this.o;
        if(b1 instanceof BringIntoViewRequesterImpl) {
            A.checkNotNull(b1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((BringIntoViewRequesterImpl)b1).getModifiers().remove(this);
        }
        if(b0 instanceof BringIntoViewRequesterImpl) {
            ((BringIntoViewRequesterImpl)b0).getModifiers().add(this);
        }
        this.o = b0;
    }
}

