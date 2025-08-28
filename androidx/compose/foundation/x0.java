package androidx.compose.foundation;

import U7.l;
import U7.q;
import android.view.Surface;
import kotlin.coroutines.m;
import kotlinx.coroutines.V;

public interface x0 extends y0, V {
    @Override  // kotlinx.coroutines.V
    m getCoroutineContext();

    @Override  // androidx.compose.foundation.y0
    void onChanged(Surface arg1, q arg2);

    @Override  // androidx.compose.foundation.y0
    void onDestroyed(Surface arg1, l arg2);
}

