package android.support.v4.media;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.media.session.E;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.util.Log;
import java.lang.ref.WeakReference;

public final class a extends Handler {
    public final WeakReference a;
    public WeakReference b;

    public a(s s0) {
        super();
        this.a = new WeakReference(s0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        if(this.b != null && this.b.get() != null) {
            WeakReference weakReference0 = this.a;
            if(weakReference0.get() != null) {
                Bundle bundle0 = message0.getData();
                E.ensureClassLoader(bundle0);
                s s0 = (s)weakReference0.get();
                Messenger messenger0 = (Messenger)this.b.get();
                try {
                    switch(message0.what) {
                        case 1: {
                            Bundle bundle1 = bundle0.getBundle("data_root_hints");
                            E.ensureClassLoader(bundle1);
                            s0.onServiceConnected(messenger0, bundle0.getString("data_media_item_id"), ((MediaSessionCompat.Token)bundle0.getParcelable("data_media_session_token")), bundle1);
                            return;
                        }
                        case 2: {
                            s0.onConnectionFailed(messenger0);
                            return;
                        }
                        case 3: {
                            Bundle bundle2 = bundle0.getBundle("data_options");
                            E.ensureClassLoader(bundle2);
                            Bundle bundle3 = bundle0.getBundle("data_notify_children_changed_options");
                            E.ensureClassLoader(bundle3);
                            s0.onLoadChildren(messenger0, bundle0.getString("data_media_item_id"), bundle0.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                            return;
                        }
                        default: {
                            Log.w("MediaBrowserCompat", "Unhandled message: " + message0 + "\n  Client version: 1\n  Service version: " + message0.arg1);
                        }
                    }
                }
                catch(BadParcelableException unused_ex) {
                    Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                    if(message0.what == 1) {
                        s0.onConnectionFailed(messenger0);
                    }
                }
            }
        }
    }
}

