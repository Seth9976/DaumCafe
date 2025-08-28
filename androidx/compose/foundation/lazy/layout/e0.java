package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.semantics.b;
import kotlin.coroutines.d;

public interface e0 {
    b collectionInfo();

    int getContentPadding();

    float getMaxScrollOffset();

    float getScrollOffset();

    int getViewport();

    Object scrollToItem(int arg1, d arg2);
}

