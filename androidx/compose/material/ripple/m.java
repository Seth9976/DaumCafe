package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.t;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;

public final class m implements i {
    public final RippleNode b;
    public final V c;

    public m(RippleNode rippleNode0, V v0) {
        super();
        this.b = rippleNode0;
        this.c = v0;
    }

    public final Object emit(l l0, d d0) {
        RippleNode rippleNode0 = this.b;
        if(l0 instanceof t) {
            if(rippleNode0.w) {
                rippleNode0.b(((t)l0));
                return L.INSTANCE;
            }
            rippleNode0.x.add(l0);
            return L.INSTANCE;
        }
        RippleNode.access$updateStateLayer(rippleNode0, l0, this.c);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

