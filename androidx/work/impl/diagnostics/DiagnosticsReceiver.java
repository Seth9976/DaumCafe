package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.D;
import androidx.work.V;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.z;

public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a;

    static {
        DiagnosticsReceiver.a = z.tagWithPrefix("DiagnosticsRcvr");
    }

    public DiagnosticsReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        if(intent0 == null) {
            return;
        }
        z z0 = z.get();
        String s = DiagnosticsReceiver.a;
        z0.debug(s, "Requesting diagnostics");
        try {
            V.getInstance(context0).enqueue(D.from(DiagnosticsWorker.class));
        }
        catch(IllegalStateException illegalStateException0) {
            z.get().error(s, "WorkManager is not initialized", illegalStateException0);
        }
    }
}

