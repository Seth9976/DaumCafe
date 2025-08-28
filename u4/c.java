package u4;

import android.app.Activity;
import android.content.Intent;

public final class C extends F {
    public final Intent b;
    public final Activity c;
    public final int d;

    public C(Activity activity0, Intent intent0, int v) {
        this.b = intent0;
        this.c = activity0;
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

