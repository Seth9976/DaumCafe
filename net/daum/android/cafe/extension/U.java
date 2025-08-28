package net.daum.android.cafe.extension;

import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.Y0;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class u implements i {
    public final Y0 b;

    public u(Y0 y00) {
        super();
        this.b = y00;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        ((ProduceStateScopeImpl)this.b).setValue(object0);
        return L.INSTANCE;
    }
}

