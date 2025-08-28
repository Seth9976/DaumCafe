package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import kotlin.L;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;

public final class d implements i {
    public final RippleIndicationInstance b;
    public final V c;

    public d(RippleIndicationInstance rippleIndicationInstance0, V v0) {
        super();
        this.b = rippleIndicationInstance0;
        this.c = v0;
    }

    public final Object emit(l l0, kotlin.coroutines.d d0) {
        V v0 = this.c;
        RippleIndicationInstance rippleIndicationInstance0 = this.b;
        if(l0 instanceof r) {
            rippleIndicationInstance0.addRipple(((r)l0), v0);
            return L.INSTANCE;
        }
        if(l0 instanceof s) {
            rippleIndicationInstance0.removeRipple(((s)l0).getPress());
            return L.INSTANCE;
        }
        if(l0 instanceof q) {
            rippleIndicationInstance0.removeRipple(((q)l0).getPress());
            return L.INSTANCE;
        }
        rippleIndicationInstance0.updateStateLayer$material_ripple_release(l0, v0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, kotlin.coroutines.d d0) {
        return this.emit(((l)object0), d0);
    }
}

