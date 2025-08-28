package androidx.compose.foundation.lazy.layout;

import U7.p;
import androidx.compose.foundation.gestures.J;
import kotlin.coroutines.d;

public interface j {
    float calculateDistanceTo(int arg1);

    int getFirstVisibleItemIndex();

    int getFirstVisibleItemScrollOffset();

    int getItemCount();

    int getLastVisibleItemIndex();

    Object scroll(p arg1, d arg2);

    void snapToItem(J arg1, int arg2, int arg3);
}

