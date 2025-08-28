package androidx.compose.foundation.interaction;

import O7.a;
import androidx.compose.runtime.D0;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class k implements i {
    public final ArrayList b;
    public final D0 c;

    public k(ArrayList arrayList0, D0 d00) {
        super();
        this.b = arrayList0;
        this.c = d00;
    }

    public final Object emit(l l0, d d0) {
        ArrayList arrayList0 = this.b;
        if(l0 instanceof androidx.compose.foundation.interaction.i) {
            arrayList0.add(l0);
        }
        else if(l0 instanceof j) {
            arrayList0.remove(((j)l0).getEnter());
        }
        this.c.setValue(a.boxBoolean(!arrayList0.isEmpty()));
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

