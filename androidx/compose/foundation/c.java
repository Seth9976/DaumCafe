package androidx.compose.foundation;

import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.g;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Ref.IntRef;
import kotlinx.coroutines.flow.i;

public final class C implements i {
    public final Ref.IntRef b;
    public final Ref.IntRef c;
    public final Ref.IntRef d;
    public final DefaultDebugIndication.DefaultDebugIndicationInstance e;

    public C(Ref.IntRef ref$IntRef0, Ref.IntRef ref$IntRef1, Ref.IntRef ref$IntRef2, DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0) {
        super();
        this.b = ref$IntRef0;
        this.c = ref$IntRef1;
        this.d = ref$IntRef2;
        this.e = defaultDebugIndication$DefaultDebugIndicationInstance0;
    }

    public final Object emit(l l0, d d0) {
        Ref.IntRef ref$IntRef0 = this.d;
        Ref.IntRef ref$IntRef1 = this.c;
        Ref.IntRef ref$IntRef2 = this.b;
        int v = 1;
        if(l0 instanceof r) {
            ++ref$IntRef2.element;
        }
        else if(l0 instanceof s) {
            --ref$IntRef2.element;
        }
        else if(l0 instanceof q) {
            --ref$IntRef2.element;
        }
        else if(l0 instanceof androidx.compose.foundation.interaction.i) {
            ++ref$IntRef1.element;
        }
        else if(l0 instanceof j) {
            --ref$IntRef1.element;
        }
        else if(l0 instanceof f) {
            ++ref$IntRef0.element;
        }
        else if(l0 instanceof g) {
            --ref$IntRef0.element;
        }
        int v1 = 0;
        boolean z = ref$IntRef2.element > 0;
        boolean z1 = ref$IntRef1.element > 0;
        boolean z2 = ref$IntRef0.element > 0;
        DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0 = this.e;
        if(DefaultDebugIndication.DefaultDebugIndicationInstance.access$isPressed$p(defaultDebugIndication$DefaultDebugIndicationInstance0) != z) {
            DefaultDebugIndication.DefaultDebugIndicationInstance.access$setPressed$p(defaultDebugIndication$DefaultDebugIndicationInstance0, z);
            v1 = 1;
        }
        if(DefaultDebugIndication.DefaultDebugIndicationInstance.access$isHovered$p(defaultDebugIndication$DefaultDebugIndicationInstance0) != z1) {
            DefaultDebugIndication.DefaultDebugIndicationInstance.access$setHovered$p(defaultDebugIndication$DefaultDebugIndicationInstance0, z1);
            v1 = 1;
        }
        if(DefaultDebugIndication.DefaultDebugIndicationInstance.access$isFocused$p(defaultDebugIndication$DefaultDebugIndicationInstance0) == z2) {
            v = v1;
        }
        else {
            DefaultDebugIndication.DefaultDebugIndicationInstance.access$setFocused$p(defaultDebugIndication$DefaultDebugIndicationInstance0, z2);
        }
        if(v != 0) {
            androidx.compose.ui.node.s.invalidateDraw(defaultDebugIndication$DefaultDebugIndicationInstance0);
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

