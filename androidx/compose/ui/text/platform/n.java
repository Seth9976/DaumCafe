package androidx.compose.ui.text.platform;

import kotlinx.coroutines.L;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;

public abstract class n {
    public static final c1 a;

    static {
        n.a = j0.getMain();
    }

    public static final L getFontCacheManagementDispatcher() {
        return n.a;
    }
}

