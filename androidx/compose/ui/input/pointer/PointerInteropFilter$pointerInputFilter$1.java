package androidx.compose.ui.input.pointer;

import O.i;
import U7.l;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.layout.N;
import java.util.List;
import kotlin.L;

public final class PointerInteropFilter.pointerInputFilter.1 extends F {
    public PointerInteropFilter.DispatchToViewState c;
    public final I d;

    public PointerInteropFilter.pointerInputFilter.1(I i0) {
        this.d = i0;
        super();
        this.c = PointerInteropFilter.DispatchToViewState.Unknown;
    }

    public final void a(m m0) {
        I i0;
        List list0 = m0.getChanges();
        int v = list0.size();
        for(int v2 = 0; true; ++v2) {
            i0 = this.d;
            if(v2 >= v) {
                break;
            }
            if(((y)list0.get(v2)).isConsumed()) {
                if(this.c == PointerInteropFilter.DispatchToViewState.Dispatching) {
                    N n0 = this.getLayoutCoordinates$ui_release();
                    if(n0 == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    J.toCancelMotionEventScope-d-4ec7I(m0, n0.localToRoot-MK-Hz9U(i.Companion.getZero-F1C5BW0()), new PointerInteropFilter.pointerInputFilter.1.dispatchToView.2(i0));
                }
                this.c = PointerInteropFilter.DispatchToViewState.NotDispatching;
                return;
            }
        }
        N n1 = this.getLayoutCoordinates$ui_release();
        if(n1 == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        J.toMotionEventScope-d-4ec7I(m0, n1.localToRoot-MK-Hz9U(i.Companion.getZero-F1C5BW0()), new PointerInteropFilter.pointerInputFilter.1.dispatchToView.3(this, i0));
        if(this.c == PointerInteropFilter.DispatchToViewState.Dispatching) {
            int v3 = list0.size();
            for(int v1 = 0; v1 < v3; ++v1) {
                ((y)list0.get(v1)).consume();
            }
            g g0 = m0.getInternalPointerEvent$ui_release();
            if(g0 != null) {
                g0.setSuppressMovementConsumption(!i0.getDisallowIntercept$ui_release());
            }
        }
    }

    public static final void access$setState$p(PointerInteropFilter.pointerInputFilter.1 pointerInteropFilter$pointerInputFilter$10, PointerInteropFilter.DispatchToViewState pointerInteropFilter$DispatchToViewState0) {
        pointerInteropFilter$pointerInputFilter$10.c = pointerInteropFilter$DispatchToViewState0;
    }

    @Override  // androidx.compose.ui.input.pointer.F
    public boolean getShareWithSiblings() {
        return true;
    }

    @Override  // androidx.compose.ui.input.pointer.F
    public void onCancel() {
        if(this.c == PointerInteropFilter.DispatchToViewState.Dispatching) {
            J.emptyCancelMotionEventScope(SystemClock.uptimeMillis(), new l() {
                {
                    I.this = i0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((MotionEvent)object0));
                    return L.INSTANCE;
                }

                public final void invoke(MotionEvent motionEvent0) {
                    I.this.getOnTouchEvent().invoke(motionEvent0);
                }
            });
            this.c = PointerInteropFilter.DispatchToViewState.Unknown;
            this.d.setDisallowIntercept$ui_release(false);
        }
    }

    @Override  // androidx.compose.ui.input.pointer.F
    public void onPointerEvent-H0pRuoY(m m0, PointerEventPass pointerEventPass0, long v) {
        boolean z;
        List list0 = m0.getChanges();
        I i0 = this.d;
        if(!i0.getDisallowIntercept$ui_release()) {
            z = false;
            int v1 = list0.size();
            int v2 = 0;
            while(true) {
                if(v2 >= v1) {
                    goto label_12;
                }
                y y0 = (y)list0.get(v2);
                if(n.changedToDownIgnoreConsumed(y0) || n.changedToUpIgnoreConsumed(y0)) {
                    break;
                }
                ++v2;
            }
        }
        z = true;
    label_12:
        if(this.c != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if(pointerEventPass0 == PointerEventPass.Initial && z) {
                this.a(m0);
            }
            if(pointerEventPass0 == PointerEventPass.Final && !z) {
                this.a(m0);
            }
        }
        if(pointerEventPass0 == PointerEventPass.Final) {
            int v3 = list0.size();
            for(int v4 = 0; true; ++v4) {
                if(v4 >= v3) {
                    this.c = PointerInteropFilter.DispatchToViewState.Unknown;
                    i0.setDisallowIntercept$ui_release(false);
                    break;
                }
                if(!n.changedToUpIgnoreConsumed(((y)list0.get(v4)))) {
                    break;
                }
            }
        }
    }
}

