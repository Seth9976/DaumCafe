package androidx.compose.ui.platform;

import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.View;

public final class t1 {
    public static final int $stable;
    public static final t1 INSTANCE;

    static {
        t1.INSTANCE = new t1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void invalidateContentRect(ActionMode actionMode0) {
        actionMode0.invalidateContentRect();
    }

    public final ActionMode startActionMode(View view0, ActionMode.Callback actionMode$Callback0, int v) {
        return view0.startActionMode(actionMode$Callback0, v);
    }
}

