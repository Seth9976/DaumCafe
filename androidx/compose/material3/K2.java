package androidx.compose.material3;

import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class k2 implements i {
    public final SnapshotStateList b;

    public k2(SnapshotStateList snapshotStateList0) {
        super();
        this.b = snapshotStateList0;
    }

    public final Object emit(l l0, d d0) {
        SnapshotStateList snapshotStateList0 = this.b;
        if(l0 instanceof r) {
            snapshotStateList0.add(l0);
            return L.INSTANCE;
        }
        if(l0 instanceof s) {
            snapshotStateList0.remove(((s)l0).getPress());
            return L.INSTANCE;
        }
        if(l0 instanceof q) {
            snapshotStateList0.remove(((q)l0).getPress());
            return L.INSTANCE;
        }
        if(l0 instanceof b) {
            snapshotStateList0.add(l0);
            return L.INSTANCE;
        }
        if(l0 instanceof c) {
            snapshotStateList0.remove(((c)l0).getStart());
            return L.INSTANCE;
        }
        if(l0 instanceof a) {
            snapshotStateList0.remove(((a)l0).getStart());
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

