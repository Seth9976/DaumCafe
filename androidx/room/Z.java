package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class z extends x {
    public final B b;

    public z(B b0, String[] arr_s) {
        this.b = b0;
        super(arr_s);
    }

    @Override  // androidx.room.x
    public boolean isRemote$room_runtime_release() {
        return true;
    }

    @Override  // androidx.room.x
    public void onInvalidated(Set set0) {
        A.checkNotNullParameter(set0, "tables");
        B b0 = this.b;
        if(b0.e.get()) {
            return;
        }
        t t0 = b0.g;
        if(t0 != null) {
            try {
                t0.broadcastInvalidation(b0.f, ((String[])set0.toArray(new String[0])));
            }
            catch(RemoteException remoteException0) {
                Log.w("ROOM", "Cannot broadcast invalidation", remoteException0);
            }
        }
    }
}

