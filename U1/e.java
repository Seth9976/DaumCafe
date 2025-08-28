package U1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;

public final class e extends BroadcastReceiver {
    public final f a;

    public e(f f0) {
        this.a = f0;
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(intent0, "intent");
        this.a.onBroadcastReceive(intent0);
    }
}

