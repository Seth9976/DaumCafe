package t4;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.v;
import u4.s;

public abstract class e extends BasePendingResult implements f {
    public final c p;
    public final j q;

    public e(j j0, r r0) {
        super(((r)s.checkNotNull(r0, "GoogleApiClient must not be null")));
        s.checkNotNull(j0, "Api must not be null");
        this.p = j0.zab();
        this.q = j0;
    }

    public abstract void c(b arg1);

    public final j getApi() {
        return this.q;
    }

    public final c getClientKey() {
        return this.p;
    }

    public final void run(b b0) {
        try {
            this.c(b0);
        }
        catch(DeadObjectException deadObjectException0) {
            this.setFailedResult(new Status(8, deadObjectException0.getLocalizedMessage(), null));
            throw deadObjectException0;
        }
        catch(RemoteException remoteException0) {
            this.setFailedResult(new Status(8, remoteException0.getLocalizedMessage(), null));
        }
    }

    @Override  // t4.f
    public final void setFailedResult(Status status0) {
        s.checkArgument(!status0.isSuccess(), "Failed result must not be success");
        this.setResult(this.createFailedResult(status0));
    }

    @Override  // t4.f
    public void setResult(Object object0) {
        this.setResult(((v)object0));
    }
}

