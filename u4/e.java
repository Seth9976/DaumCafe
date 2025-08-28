package u4;

import android.content.Intent;
import t4.k;

public final class E extends F {
    public final Intent b;
    public final k c;

    public E(Intent intent0, k k0) {
        this.b = intent0;
        this.c = k0;
        super();
    }

    @Override  // u4.F
    public final void zaa() {
        Intent intent0 = this.b;
        if(intent0 != null) {
            this.c.startActivityForResult(intent0, 2);
        }
    }
}

