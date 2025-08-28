package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g1 {
    public g1(s s0) {
        super();
    }

    public final SpecialEffectsController.Operation.State asOperationState(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        return view0.getAlpha() != 0.0f || view0.getVisibility() != 0 ? this.from(view0.getVisibility()) : SpecialEffectsController.Operation.State.INVISIBLE;
    }

    public final SpecialEffectsController.Operation.State from(int v) {
        switch(v) {
            case 0: {
                return SpecialEffectsController.Operation.State.VISIBLE;
            }
            case 4: {
                return SpecialEffectsController.Operation.State.INVISIBLE;
            }
            case 8: {
                return SpecialEffectsController.Operation.State.GONE;
            }
            default: {
                throw new IllegalArgumentException("Unknown visibility " + v);
            }
        }
    }
}

