package androidx.compose.ui.node;

import U7.a;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;

public abstract class O0 {
    public static final void observeReads(v v0, a a0) {
        Q0 q00 = v0.getOwnerScope$ui_release();
        if(q00 == null) {
            q00 = new Q0(((N0)v0));
            v0.setOwnerScope$ui_release(q00);
        }
        ((AndroidComposeView)k.requireOwner(v0)).getSnapshotObserver().observeReads$ui_release(q00, Q0.Companion.getOnObserveReadsChanged$ui_release(), a0);
    }
}

