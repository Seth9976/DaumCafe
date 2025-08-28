package s1;

import android.content.BroadcastReceiver.PendingResult;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.A;
import android.support.v4.media.d;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.media.session.q;
import android.view.KeyEvent;

public final class a extends d {
    public final Context c;
    public final Intent d;
    public final BroadcastReceiver.PendingResult e;
    public A f;

    public a(BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0, Context context0, Intent intent0) {
        super();
        this.c = context0;
        this.d = intent0;
        this.e = broadcastReceiver$PendingResult0;
    }

    @Override  // android.support.v4.media.d
    public void onConnected() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f.getSessionToken();
        new q(this.c, mediaSessionCompat$Token0).dispatchMediaButtonEvent(((KeyEvent)this.d.getParcelableExtra("android.intent.extra.KEY_EVENT")));
        this.f.disconnect();
        this.e.finish();
    }

    @Override  // android.support.v4.media.d
    public void onConnectionFailed() {
        this.f.disconnect();
        this.e.finish();
    }

    @Override  // android.support.v4.media.d
    public void onConnectionSuspended() {
        this.f.disconnect();
        this.e.finish();
    }
}

