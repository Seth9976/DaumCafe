package r;

import androidx.appcompat.widget.b;
import q.H;
import q.c;

public final class o extends c {
    public final b a;

    public o(b b0) {
        this.a = b0;
        super();
    }

    @Override  // q.c
    public H getPopup() {
        n n0 = this.a.z;
        return n0 != null ? n0.getPopup() : null;
    }
}

