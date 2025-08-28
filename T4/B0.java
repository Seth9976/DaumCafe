package t4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.api.w;
import p4.b;

public final class b0 implements w {
    public final x a;
    public final boolean b;
    public final r c;
    public final e0 d;

    public b0(e0 e00, x x0, boolean z, r r0) {
        super();
        this.d = e00;
        this.a = x0;
        this.b = z;
        this.c = r0;
    }

    @Override  // com.google.android.gms.common.api.w
    public final void onResult(v v0) {
        e0 e00 = this.d;
        b.getInstance(e00.f).zac();
        if(((Status)v0).isSuccess() && e00.isConnected()) {
            e00.disconnect();
            e00.connect();
        }
        this.a.setResult(((Status)v0));
        if(this.b) {
            this.c.disconnect();
        }
    }
}

