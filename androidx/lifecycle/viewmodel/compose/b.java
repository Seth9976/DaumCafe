package androidx.lifecycle.viewmodel.compose;

import android.view.View;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.P0;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;

public abstract class b {
    public static final P0 findViewTreeViewModelStoreOwner(o o0, int v) {
        ((s)o0).startReplaceableGroup(0x52686103);
        P0 p00 = ViewTreeViewModelStoreOwner.get(((View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView())));
        ((s)o0).endReplaceableGroup();
        return p00;
    }
}

