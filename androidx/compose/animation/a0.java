package androidx.compose.animation;

import M7.e;
import java.util.Comparator;

public final class a0 implements Comparator {
    public a0() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        float f = -1.0f;
        Float float0 = (float)(Float.compare(((H)object0).getZIndex(), 0.0f) != 0 || !(((H)object0) instanceof SharedElementInternalState) || ((SharedElementInternalState)(((H)object0))).getParentState() != null ? ((H)object0).getZIndex() : -1.0f);
        if(((H)object1).getZIndex() != 0.0f || !(((H)object1) instanceof SharedElementInternalState) || ((SharedElementInternalState)(((H)object1))).getParentState() != null) {
            f = ((H)object1).getZIndex();
        }
        return e.compareValues(float0, f);
    }
}

