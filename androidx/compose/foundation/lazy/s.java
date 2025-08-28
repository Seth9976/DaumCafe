package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.j0;
import androidx.compose.foundation.lazy.layout.r0;

public interface s {
    default r0 getPrefetchScheduler() {
        return null;
    }

    void onNestedPrefetch(j0 arg1, int arg2);

    void onScroll(r arg1, float arg2, n arg3);

    void onVisibleItemsUpdated(r arg1, n arg2);
}

