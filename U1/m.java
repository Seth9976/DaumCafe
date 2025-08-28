package U1;

import X1.b;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.z;
import kotlin.jvm.internal.A;

public final class m extends f {
    public m(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        super(context0, b0);
    }

    @Override  // U1.f
    public IntentFilter getIntentFilter() {
        IntentFilter intentFilter0 = new IntentFilter();
        intentFilter0.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter0.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter0;
    }

    @Override  // U1.f
    public void onBroadcastReceive(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        if(intent0.getAction() == null) {
            return;
        }
        z.get().debug(n.access$getTAG$p(), "Received " + intent0.getAction());
        String s = intent0.getAction();
        if(s != null) {
            switch(s) {
                case "android.intent.action.DEVICE_STORAGE_LOW": {
                    this.setState(Boolean.FALSE);
                    break;
                }
                case "android.intent.action.DEVICE_STORAGE_OK": {
                    this.setState(Boolean.TRUE);
                }
            }
        }
    }

    public Boolean readSystemState() {
        IntentFilter intentFilter0 = this.getIntentFilter();
        Intent intent0 = this.b.registerReceiver(null, intentFilter0);
        boolean z = true;
        if(intent0 != null && intent0.getAction() != null) {
            String s = intent0.getAction();
            if(s == null || s.hashCode() != -730838620 || !s.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override  // U1.h
    public Object readSystemState() {
        return this.readSystemState();
    }
}

