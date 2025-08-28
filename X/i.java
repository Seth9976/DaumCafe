package x;

import android.net.Uri;
import android.os.Bundle;

public final class i implements Runnable {
    public final int b;
    public final Uri c;
    public final boolean d;
    public final Bundle e;
    public final j f;

    public i(j j0, int v, Uri uri0, boolean z, Bundle bundle0) {
        super();
        this.f = j0;
        this.b = v;
        this.c = uri0;
        this.d = z;
        this.e = bundle0;
    }

    @Override
    public void run() {
        this.f.b.onRelationshipValidationResult(this.b, this.c, this.d, this.e);
    }
}

