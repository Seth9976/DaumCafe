package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.collection.G;
import java.util.List;

public final class g {
    public static final int $stable = 8;
    public final G a;
    public final B b;
    public boolean c;

    public g(G g0, B b0) {
        super();
        this.a = g0;
        this.b = b0;
    }

    public final boolean activeHoverEvent-0FcD4WY(long v) {
        List list0 = this.b.getPointers();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            Object object0 = list0.get(v2);
            if(x.equals-impl0(((C)object0).getId-J3iCeTQ(), v)) {
                return ((C)object0) == null ? false : ((C)object0).getActiveHover();
            }
        }
        return false;
    }

    public final G getChanges() {
        return this.a;
    }

    public final MotionEvent getMotionEvent() {
        return this.b.getMotionEvent();
    }

    public final B getPointerInputEvent() {
        return this.b;
    }

    public final boolean getSuppressMovementConsumption() {
        return this.c;
    }

    public final void setSuppressMovementConsumption(boolean z) {
        this.c = z;
    }
}

