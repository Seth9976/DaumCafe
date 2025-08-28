package r3;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

public final class c {
    public final Context a;
    public final a b;
    public boolean c;

    public c(Context context0, Handler handler0, b b0) {
        super();
        this.a = context0.getApplicationContext();
        this.b = new a(this, handler0, b0);
    }

    public void setEnabled(boolean z) {
        a a0 = this.b;
        Context context0 = this.a;
        if(z && !this.c) {
            context0.registerReceiver(a0, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.c = true;
            return;
        }
        if(!z && this.c) {
            context0.unregisterReceiver(a0);
            this.c = false;
        }
    }
}

