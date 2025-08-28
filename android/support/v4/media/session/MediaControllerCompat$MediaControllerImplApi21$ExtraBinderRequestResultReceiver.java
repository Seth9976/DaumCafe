package android.support.v4.media.session;

import J1.b;
import J1.h;
import android.os.Bundle;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import s0.w;

class MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver extends ResultReceiver {
    public WeakReference b;

    @Override  // android.os.ResultReceiver
    public final void onReceiveResult(int v, Bundle bundle0) {
        m m0 = (m)this.b.get();
        if(m0 != null && bundle0 != null) {
            Object object0 = m0.b;
            __monitor_enter(object0);
            try {
                f f0 = e.asInterface(w.getBinder(bundle0, "android.support.v4.media.session.EXTRA_BINDER"));
                m0.f.setExtraBinder(f0);
                h h0 = b.getVersionedParcelable(bundle0, "android.support.v4.media.session.SESSION_TOKEN2");
                m0.f.setSession2Token(h0);
                m0.a();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
    }
}

