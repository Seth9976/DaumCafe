package androidx.compose.foundation.interaction;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.h;

public final class p implements o {
    public final O a;

    public p() {
        super();
        this.a = Y.MutableSharedFlow$default(0, 16, BufferOverflow.DROP_OLDEST, 1, null);
    }

    @Override  // androidx.compose.foundation.interaction.o
    public Object emit(l l0, d d0) {
        Object object0 = this.getInteractions().emit(l0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public O getInteractions() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.interaction.o
    public h getInteractions() {
        return this.getInteractions();
    }

    @Override  // androidx.compose.foundation.interaction.o
    public boolean tryEmit(l l0) {
        return this.getInteractions().tryEmit(l0);
    }
}

