package androidx.compose.foundation.interaction;

import O7.a;
import androidx.compose.runtime.D0;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class u implements i {
    public final ArrayList b;
    public final D0 c;

    public u(ArrayList arrayList0, D0 d00) {
        super();
        this.b = arrayList0;
        this.c = d00;
    }

    public final Object emit(l l0, d d0) {
        ArrayList arrayList0 = this.b;
        if(l0 instanceof r) {
            arrayList0.add(l0);
        }
        else if(l0 instanceof s) {
            arrayList0.remove(((s)l0).getPress());
        }
        else if(l0 instanceof q) {
            arrayList0.remove(((q)l0).getPress());
        }
        this.c.setValue(a.boxBoolean(!arrayList0.isEmpty()));
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

