package androidx.compose.ui.input.pointer;

import U7.l;
import android.view.MotionEvent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "Lkotlin/L;", "invoke", "(Landroid/view/MotionEvent;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PointerInteropFilter.pointerInputFilter.1.dispatchToView.3 extends Lambda implements l {
    public PointerInteropFilter.pointerInputFilter.1.dispatchToView.3(PointerInteropFilter.pointerInputFilter.1 pointerInteropFilter$pointerInputFilter$10, I i0) {
        PointerInteropFilter.pointerInputFilter.1.this = pointerInteropFilter$pointerInputFilter$10;
        I.this = i0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((MotionEvent)object0));
        return L.INSTANCE;
    }

    public final void invoke(MotionEvent motionEvent0) {
        if(motionEvent0.getActionMasked() == 0) {
            PointerInteropFilter.DispatchToViewState pointerInteropFilter$DispatchToViewState0 = ((Boolean)I.this.getOnTouchEvent().invoke(motionEvent0)).booleanValue() ? PointerInteropFilter.DispatchToViewState.Dispatching : PointerInteropFilter.DispatchToViewState.NotDispatching;
            PointerInteropFilter.pointerInputFilter.1.access$setState$p(PointerInteropFilter.pointerInputFilter.1.this, pointerInteropFilter$DispatchToViewState0);
            return;
        }
        I.this.getOnTouchEvent().invoke(motionEvent0);
    }
}

