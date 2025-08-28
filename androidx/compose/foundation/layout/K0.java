package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.d1;
import androidx.compose.ui.w;

public interface k0 extends m0 {
    @Override  // androidx.compose.foundation.layout.m0
    w align(w arg1, e arg2);

    @Override  // androidx.compose.foundation.layout.m0
    w alignBy(w arg1, l arg2);

    @Override  // androidx.compose.foundation.layout.m0
    w alignBy(w arg1, d1 arg2);

    @Override  // androidx.compose.foundation.layout.m0
    w fillMaxColumnWidth(w arg1, float arg2);

    int getShownItemCount();

    static void getShownItemCount$annotations() {
    }

    int getTotalItemCount();

    static void getTotalItemCount$annotations() {
    }

    @Override  // androidx.compose.foundation.layout.m0
    w weight(w arg1, float arg2, boolean arg3);
}

