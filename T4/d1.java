package t4;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

public abstract class d1 {
    public final int zac;

    public d1(int v) {
        super();
        this.zac = v;
    }

    public static Status a(RemoteException remoteException0) {
        return new Status(19, remoteException0.getClass().getSimpleName() + ": " + remoteException0.getLocalizedMessage());
    }

    public abstract void zad(Status arg1);

    public abstract void zae(Exception arg1);

    public abstract void zaf(q0 arg1);

    public abstract void zag(E arg1, boolean arg2);
}

