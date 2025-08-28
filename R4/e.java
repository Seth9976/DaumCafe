package r4;

import N4.k;
import android.util.Log;
import java.io.IOException;

public final class e implements Runnable {
    public final k zza;

    public e(k k0) {
        super();
        this.zza = k0;
    }

    @Override
    public final void run() {
        IOException iOException0 = new IOException("TIMEOUT");
        if(this.zza.trySetException(iOException0)) {
            Log.w("Rpc", "No response");
        }
    }
}

