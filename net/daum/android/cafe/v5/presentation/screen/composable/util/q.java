package net.daum.android.cafe.v5.presentation.screen.composable.util;

import B.e;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.W2;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.V;

public abstract class q {
    public static final CafeScrollableState rememberCafeScrollableState(V v0, LazyListState lazyListState0, W2 w20, o o0, int v1, int v2) {
        if((v2 & 1) != 0) {
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
            }
            v0 = ((I)object0).getCoroutineScope();
        }
        if((v2 & 2) != 0) {
            lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, o0, 0, 3);
        }
        if((v2 & 4) != 0) {
            w20 = null;
        }
        return new CafeScrollableState(v0, lazyListState0, w20);
    }
}

