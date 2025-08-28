package androidx.compose.foundation.text;

import O.l;
import U7.a;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.platform.s1;

public final class b implements s1 {
    public final s1 a;
    public final s1 b;

    public b(s1 s10) {
        super();
        this.b = s10;
        this.a = s10;
    }

    @Override  // androidx.compose.ui.platform.s1
    public TextToolbarStatus getStatus() {
        return this.a.getStatus();
    }

    @Override  // androidx.compose.ui.platform.s1
    public void hide() {
        this.a.hide();
    }

    @Override  // androidx.compose.ui.platform.s1
    public void showMenu(l l0, a a0, a a1, a a2, a a3) {
        this.b.showMenu(l0, null, a1, null, a3);
    }
}

