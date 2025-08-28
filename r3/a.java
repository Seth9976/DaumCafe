package r3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

public final class a extends BroadcastReceiver implements Runnable {
    public final b b;
    public final Handler c;
    public final c d;

    public a(c c0, Handler handler0, b b0) {
        this.d = c0;
        super();
        this.c = handler0;
        this.b = b0;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        if("android.media.AUDIO_BECOMING_NOISY".equals(intent0.getAction())) {
            this.c.post(this);
        }
    }

    @Override
    public void run() {
        if(this.d.c) {
            ((d0)this.b).onAudioBecomingNoisy();
        }
    }
}

