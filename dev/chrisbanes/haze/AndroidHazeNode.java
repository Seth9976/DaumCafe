package dev.chrisbanes.haze;

import O.i;
import android.content.Context;
import android.os.Build.VERSION;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.r;
import androidx.compose.ui.node.s;
import androidx.compose.ui.node.t;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.e;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class AndroidHazeNode extends g implements F, N0, h, r, t {
    public static final int $stable = 8;
    public a q;
    public final D0 r;
    public final D0 s;
    public final D0 t;

    public AndroidHazeNode(dev.chrisbanes.haze.h h0, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        super(h0, j0);
        this.q = new ScrimImpl();
        this.r = S1.mutableStateOf$default(i.box-impl(i.Companion.getUnspecified-F1C5BW0()), null, 2, null);
        this.s = S1.mutableStateOf$default(O.r.box-impl(O.r.Companion.getUnspecified-NH-jbRc()), null, 2, null);
        this.t = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public final void b() {
        boolean z = true;
        boolean z1 = !((Boolean)this.t.getValue()).booleanValue() || ((Boolean)androidx.compose.ui.node.i.currentValueOf(this, M0.getLocalInspectionMode())).booleanValue();
        if(Build.VERSION.SDK_INT < 0x20) {
            if(this.q instanceof ScrimImpl) {
                z = false;
            }
            else {
                this.q = new ScrimImpl();
            }
        }
        else if(z1 && !(this.q instanceof ScrimImpl)) {
            this.q = new ScrimImpl();
        }
        else if(z1 || !(this.q instanceof ScrimImpl)) {
            z = false;
        }
        else {
            this.q = new RenderNodeImpl(((Context)androidx.compose.ui.node.i.currentValueOf(this, AndroidCompositionLocals_androidKt.getLocalContext())));
        }
        if(this.q.update-38CYSgM(this.getState(), this.getStyle(), ((i)this.r.getValue()).unbox-impl(), ((e)androidx.compose.ui.node.i.currentValueOf(this, CompositionLocalsKt.getLocalDensity())), ((LayoutDirection)androidx.compose.ui.node.i.currentValueOf(this, CompositionLocalsKt.getLocalLayoutDirection()))) || z) {
            s.invalidateDraw(this);
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        boolean z = androidx.compose.ui.graphics.e.getNativeCanvas(((b)((Y)f0).getDrawContext()).getCanvas()).isHardwareAccelerated();
        D0 d00 = this.t;
        if(z != ((Boolean)d00.getValue()).booleanValue()) {
            d00.setValue(Boolean.valueOf(z));
            this.b();
        }
        this.q.draw(((Y)f0));
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.onObservedReadsChanged();
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        A.checkNotNullParameter(n0, "coordinates");
        this.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        O0.observeReads(this, new U7.a() {
            {
                AndroidHazeNode.this = androidHazeNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                AndroidHazeNode.this.b();
            }
        });
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        A.checkNotNullParameter(n0, "coordinates");
        i i0 = i.box-impl(i.plus-MK-Hz9U(O.positionInWindow(n0), k.calculateWindowOffset(this)));
        this.r.setValue(i0);
        O.r r0 = O.r.box-impl(B.toSize-ozmzZPI(n0.getSize-YbymL2g()));
        this.s.setValue(r0);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        O.r r0 = O.r.box-impl(B.toSize-ozmzZPI(v));
        this.s.setValue(r0);
    }

    @Override  // dev.chrisbanes.haze.g
    public void onUpdate() {
        this.b();
    }
}

