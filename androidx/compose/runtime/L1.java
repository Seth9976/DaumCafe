package androidx.compose.runtime;

import kotlinx.coroutines.flow.h;

public interface l1 {
    long getChangeCount();

    boolean getHasPendingWork();

    h getState();
}

