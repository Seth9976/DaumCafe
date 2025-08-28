package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.A;

public class k {
    public final j1 a;

    public k(j1 j10) {
        A.checkNotNullParameter(j10, "operation");
        super();
        this.a = j10;
    }

    public final j1 getOperation() {
        return this.a;
    }

    public final boolean isVisibilityUnchanged() {
        View view0 = this.a.getFragment().mView;
        SpecialEffectsController.Operation.State specialEffectsController$Operation$State0 = view0 == null ? null : SpecialEffectsController.Operation.State.Companion.asOperationState(view0);
        SpecialEffectsController.Operation.State specialEffectsController$Operation$State1 = this.a.getFinalState();
        return specialEffectsController$Operation$State0 == specialEffectsController$Operation$State1 || specialEffectsController$Operation$State0 != SpecialEffectsController.Operation.State.VISIBLE && specialEffectsController$Operation$State1 != SpecialEffectsController.Operation.State.VISIBLE;
    }
}

