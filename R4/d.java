package r4;

import N4.c;
import N4.j;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

public final class d implements c {
    public static final d zza;

    static {
        d.zza = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // N4.c
    public final Object then(j j0) {
        if(j0.isSuccessful()) {
            return (Bundle)j0.getResult();
        }
        if(Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: " + j0.getException());
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", j0.getException());
    }
}

