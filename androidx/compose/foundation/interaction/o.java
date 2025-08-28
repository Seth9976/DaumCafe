package androidx.compose.foundation.interaction;

import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;

public interface o extends m {
    Object emit(l arg1, d arg2);

    @Override  // androidx.compose.foundation.interaction.m
    h getInteractions();

    boolean tryEmit(l arg1);
}

