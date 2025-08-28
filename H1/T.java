package H1;

import androidx.core.os.g;

public final class t implements g {
    public final I a;

    public t(I i0) {
        super();
        this.a = i0;
    }

    @Override  // androidx.core.os.g
    public void onCancel() {
        this.a.cancel();
    }
}

