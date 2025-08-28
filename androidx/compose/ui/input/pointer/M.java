package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.collection.G;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class m {
    public static final int $stable = 8;
    public final List a;
    public final g b;
    public final int c;
    public final int d;
    public int e;

    public m(List list0) {
        this(list0, null);
    }

    public m(List list0, g g0) {
        super();
        int v1;
        this.a = list0;
        this.b = g0;
        MotionEvent motionEvent0 = this.getMotionEvent$ui_release();
        this.c = motionEvent0 == null ? 0 : motionEvent0.getButtonState();
        MotionEvent motionEvent1 = this.getMotionEvent$ui_release();
        this.d = motionEvent1 == null ? 0 : motionEvent1.getMetaState();
        MotionEvent motionEvent2 = this.getMotionEvent$ui_release();
        if(motionEvent2 == null) {
            int v2 = list0.size();
            for(int v = 0; true; ++v) {
                if(v >= v2) {
                    v1 = p.Companion.getMove-7fucELk();
                    break;
                }
                y y0 = (y)list0.get(v);
                if(n.changedToUpIgnoreConsumed(y0)) {
                    v1 = p.Companion.getRelease-7fucELk();
                    break;
                }
                if(n.changedToDownIgnoreConsumed(y0)) {
                    v1 = p.Companion.getPress-7fucELk();
                    break;
                }
            }
        }
        else {
            switch(motionEvent2.getActionMasked()) {
                case 0: 
                case 5: {
                    v1 = p.Companion.getPress-7fucELk();
                    break;
                }
                case 1: 
                case 6: {
                    v1 = p.Companion.getRelease-7fucELk();
                    break;
                }
                case 2: 
                case 7: {
                    v1 = p.Companion.getMove-7fucELk();
                    break;
                }
                case 8: {
                    v1 = p.Companion.getScroll-7fucELk();
                    break;
                }
                case 9: {
                    v1 = p.Companion.getEnter-7fucELk();
                    break;
                }
                case 10: {
                    v1 = p.Companion.getExit-7fucELk();
                    break;
                }
                default: {
                    v1 = p.Companion.getUnknown-7fucELk();
                }
            }
        }
        this.e = v1;
    }

    public final List component1() {
        return this.a;
    }

    public final m copy(List list0, MotionEvent motionEvent0) {
        if(motionEvent0 == null) {
            return new m(list0, null);
        }
        boolean z = A.areEqual(motionEvent0, this.getMotionEvent$ui_release());
        g g0 = this.b;
        if(z) {
            return new m(list0, g0);
        }
        G g1 = new G(list0.size());
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            y y0 = (y)list0.get(v1);
            g1.put(y0.getId-J3iCeTQ(), y0);
            arrayList0.add(new C(y0.getId-J3iCeTQ(), y0.getUptimeMillis(), y0.getPosition-F1C5BW0(), y0.getPosition-F1C5BW0(), y0.getPressed(), y0.getPressure(), y0.getType-T8wyACA(), g0 != null && g0.activeHoverEvent-0FcD4WY(y0.getId-J3iCeTQ()), null, 0L, 0L, 0x700, null));
        }
        return new m(list0, new g(g1, new B(motionEvent0.getEventTime(), arrayList0, motionEvent0)));
    }

    public final int getButtons-ry648PA() {
        return this.c;
    }

    public final List getChanges() {
        return this.a;
    }

    public final g getInternalPointerEvent$ui_release() {
        return this.b;
    }

    public final int getKeyboardModifiers-k7X9c1A() {
        return this.d;
    }

    public final MotionEvent getMotionEvent$ui_release() {
        return this.b == null ? null : this.b.getMotionEvent();
    }

    public final int getType-7fucELk() {
        return this.e;
    }

    public final void setType-EhbLWgg$ui_release(int v) {
        this.e = v;
    }
}

