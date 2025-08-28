package android.support.v4.media;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import s0.w;

public final class v {
    public final Messenger a;
    public final Bundle b;

    public v(IBinder iBinder0, Bundle bundle0) {
        super();
        this.a = new Messenger(iBinder0);
        this.b = bundle0;
    }

    public final void a(String s, Binder binder0, Messenger messenger0) {
        Bundle bundle0 = new Bundle();
        bundle0.putString("data_media_item_id", s);
        w.putBinder(bundle0, "data_callback_token", binder0);
        this.b(4, bundle0, messenger0);
    }

    public final void b(int v, Bundle bundle0, Messenger messenger0) {
        Message message0 = Message.obtain();
        message0.what = v;
        message0.arg1 = 1;
        message0.setData(bundle0);
        message0.replyTo = messenger0;
        this.a.send(message0);
    }
}

