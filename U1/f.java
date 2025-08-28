package U1;

import X1.b;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class f extends h {
    public final e f;

    public f(Context context0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "taskExecutor");
        super(context0, b0);
        this.f = new e(this);
    }

    public abstract IntentFilter getIntentFilter();

    public abstract void onBroadcastReceive(Intent arg1);

    @Override  // U1.h
    public void startTracking() {
        z.get().debug(g.access$getTAG$p(), this.getClass().getSimpleName() + ": registering receiver");
        IntentFilter intentFilter0 = this.getIntentFilter();
        this.b.registerReceiver(this.f, intentFilter0);
    }

    @Override  // U1.h
    public void stopTracking() {
        z.get().debug(g.access$getTAG$p(), this.getClass().getSimpleName() + ": unregistering receiver");
        this.b.unregisterReceiver(this.f);
    }
}

