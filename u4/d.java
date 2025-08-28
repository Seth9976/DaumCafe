package u4;

import android.content.Intent;
import androidx.fragment.app.J;

public final class D extends F {
    public final Intent b;
    public final J c;
    public final int d;

    public D(J j0, Intent intent0, int v) {
        this.b = intent0;
        this.c = j0;
        this.d = v;
        super();
    }

    @Override  // u4.F
    public final void zaa() {
        Intent intent0 = this.b;
        if(intent0 != null) {
            this.c.startActivityForResult(intent0, this.d);
        }
    }
}

