package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.media.session.e;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.f;
import java.lang.ref.WeakReference;
import java.util.List;
import s0.w;

public abstract class p implements c, h, s {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final a d;
    public final f e;
    public int f;
    public v g;
    public Messenger h;
    public MediaSessionCompat.Token i;
    public Bundle j;

    public p(Context context0, ComponentName componentName0, d d0, Bundle bundle0) {
        super();
        this.d = new a(this);
        this.e = new f();
        this.a = context0;
        Bundle bundle1 = bundle0 == null ? new Bundle() : new Bundle(bundle0);
        this.c = bundle1;
        bundle1.putInt("extra_client_version", 1);
        bundle1.putInt("extra_calling_pid", Process.myPid());
        d0.b = this;
        this.b = new MediaBrowser(context0, componentName0, d0.a, bundle1);
    }

    @Override  // android.support.v4.media.h
    public void connect() {
        this.b.connect();
    }

    @Override  // android.support.v4.media.h
    public void disconnect() {
        v v0 = this.g;
        if(v0 != null) {
            Messenger messenger0 = this.h;
            if(messenger0 != null) {
                try {
                    v0.b(7, null, messenger0);
                }
                catch(RemoteException unused_ex) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
        }
        this.b.disconnect();
    }

    @Override  // android.support.v4.media.h
    public Bundle getExtras() {
        return this.b.getExtras();
    }

    @Override  // android.support.v4.media.h
    public void getItem(String s, g g0) {
        if(TextUtils.isEmpty(s)) {
            throw new IllegalArgumentException("mediaId is empty");
        }
        if(g0 == null) {
            throw new IllegalArgumentException("cb is null");
        }
        boolean z = this.b.isConnected();
        a a0 = this.d;
        if(!z) {
            Log.i("MediaBrowserCompat", "Not connected, unable to retrieve the MediaItem.");
            a0.post(new i(s, g0));
            return;
        }
        if(this.g == null) {
            a0.post(new j(s, g0));
            return;
        }
        MediaBrowserCompat.ItemReceiver mediaBrowserCompat$ItemReceiver0 = new MediaBrowserCompat.ItemReceiver(s, g0, a0);
        try {
            v v0 = this.g;
            Messenger messenger0 = this.h;
            v0.getClass();
            Bundle bundle0 = new Bundle();
            bundle0.putString("data_media_item_id", s);
            bundle0.putParcelable("data_result_receiver", mediaBrowserCompat$ItemReceiver0);
            v0.b(5, bundle0, messenger0);
        }
        catch(RemoteException unused_ex) {
            Log.i("MediaBrowserCompat", "Remote error getting media item: " + s);
            a0.post(new k(s, g0));
        }
    }

    @Override  // android.support.v4.media.h
    public Bundle getNotifyChildrenChangedOptions() {
        return this.j;
    }

    @Override  // android.support.v4.media.h
    public String getRoot() {
        return this.b.getRoot();
    }

    @Override  // android.support.v4.media.h
    public ComponentName getServiceComponent() {
        return this.b.getServiceComponent();
    }

    @Override  // android.support.v4.media.h
    public MediaSessionCompat.Token getSessionToken() {
        if(this.i == null) {
            this.i = MediaSessionCompat.Token.fromToken(this.b.getSessionToken());
        }
        return this.i;
    }

    @Override  // android.support.v4.media.h
    public boolean isConnected() {
        return this.b.isConnected();
    }

    @Override  // android.support.v4.media.c
    public void onConnected() {
        Bundle bundle0;
        MediaBrowser mediaBrowser0;
        try {
            mediaBrowser0 = this.b;
            bundle0 = mediaBrowser0.getExtras();
        }
        catch(IllegalStateException illegalStateException0) {
            Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", illegalStateException0);
            return;
        }
        if(bundle0 == null) {
            return;
        }
        this.f = bundle0.getInt("extra_service_version", 0);
        IBinder iBinder0 = w.getBinder(bundle0, "extra_messenger");
        if(iBinder0 != null) {
            this.g = new v(iBinder0, this.c);
            Messenger messenger0 = new Messenger(this.d);
            this.h = messenger0;
            this.d.getClass();
            this.d.b = new WeakReference(messenger0);
            try {
                v v0 = this.g;
                Messenger messenger1 = this.h;
                v0.getClass();
                Bundle bundle1 = new Bundle();
                bundle1.putString("data_package_name", this.a.getPackageName());
                bundle1.putInt("data_calling_pid", Process.myPid());
                bundle1.putBundle("data_root_hints", v0.b);
                v0.b(6, bundle1, messenger1);
            }
            catch(RemoteException unused_ex) {
                Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
            }
        }
        android.support.v4.media.session.f f0 = e.asInterface(w.getBinder(bundle0, "extra_session_binder"));
        if(f0 != null) {
            this.i = MediaSessionCompat.Token.fromToken(mediaBrowser0.getSessionToken(), f0);
        }
    }

    @Override  // android.support.v4.media.c
    public void onConnectionFailed() {
    }

    @Override  // android.support.v4.media.s
    public void onConnectionFailed(Messenger messenger0) {
    }

    @Override  // android.support.v4.media.c
    public void onConnectionSuspended() {
        this.g = null;
        this.h = null;
        this.i = null;
        this.d.getClass();
        this.d.b = new WeakReference(null);
    }

    @Override  // android.support.v4.media.s
    public void onLoadChildren(Messenger messenger0, String s, List list0, Bundle bundle0, Bundle bundle1) {
        if(this.h != messenger0) {
            return;
        }
        android.support.v4.media.w w0 = (android.support.v4.media.w)this.e.get(s);
        if(w0 == null) {
            if(A.b) {
                Log.d("MediaBrowserCompat", "onLoadChildren for id that isn\'t subscribed id=" + s);
            }
            return;
        }
        z z0 = w0.getCallback(bundle0);
        if(z0 != null) {
            if(bundle0 == null) {
                if(list0 == null) {
                    z0.onError(s);
                    return;
                }
                this.j = bundle1;
                z0.onChildrenLoaded(s, list0);
                this.j = null;
                return;
            }
            if(list0 == null) {
                z0.onError(s, bundle0);
                return;
            }
            this.j = bundle1;
            z0.onChildrenLoaded(s, list0, bundle0);
            this.j = null;
        }
    }

    @Override  // android.support.v4.media.s
    public void onServiceConnected(Messenger messenger0, String s, MediaSessionCompat.Token mediaSessionCompat$Token0, Bundle bundle0) {
    }

    @Override  // android.support.v4.media.h
    public void search(String s, Bundle bundle0, u u0) {
        if(!this.isConnected()) {
            throw new IllegalStateException("search() called while not connected");
        }
        a a0 = this.d;
        if(this.g == null) {
            Log.i("MediaBrowserCompat", "The connected service doesn\'t support search.");
            a0.post(new l(s, bundle0, u0));
            return;
        }
        MediaBrowserCompat.SearchResultReceiver mediaBrowserCompat$SearchResultReceiver0 = new MediaBrowserCompat.SearchResultReceiver(s, bundle0, u0, a0);
        try {
            v v0 = this.g;
            Messenger messenger0 = this.h;
            v0.getClass();
            Bundle bundle1 = new Bundle();
            bundle1.putString("data_search_query", s);
            bundle1.putBundle("data_search_extras", bundle0);
            bundle1.putParcelable("data_result_receiver", mediaBrowserCompat$SearchResultReceiver0);
            v0.b(8, bundle1, messenger0);
        }
        catch(RemoteException remoteException0) {
            Log.i("MediaBrowserCompat", "Remote error searching items with query: " + s, remoteException0);
            a0.post(new m(s, bundle0, u0));
        }
    }

    @Override  // android.support.v4.media.h
    public void sendCustomAction(String s, Bundle bundle0, android.support.v4.media.e e0) {
        if(!this.isConnected()) {
            throw new IllegalStateException("Cannot send a custom action (" + s + ") with extras " + bundle0 + " because the browser is not connected to the service.");
        }
        a a0 = this.d;
        if(this.g == null) {
            Log.i("MediaBrowserCompat", "The connected service doesn\'t support sendCustomAction.");
            if(e0 != null) {
                a0.post(new n(s, bundle0, e0));
            }
        }
        MediaBrowserCompat.CustomActionResultReceiver mediaBrowserCompat$CustomActionResultReceiver0 = new MediaBrowserCompat.CustomActionResultReceiver(s, bundle0, e0, a0);
        try {
            v v0 = this.g;
            Messenger messenger0 = this.h;
            v0.getClass();
            Bundle bundle1 = new Bundle();
            bundle1.putString("data_custom_action", s);
            bundle1.putBundle("data_custom_action_extras", bundle0);
            bundle1.putParcelable("data_result_receiver", mediaBrowserCompat$CustomActionResultReceiver0);
            v0.b(9, bundle1, messenger0);
        }
        catch(RemoteException remoteException0) {
            Log.i("MediaBrowserCompat", "Remote error sending a custom action: action=" + s + ", extras=" + bundle0, remoteException0);
            if(e0 != null) {
                a0.post(new o(s, bundle0, e0));
            }
        }
    }

    @Override  // android.support.v4.media.h
    public void subscribe(String s, Bundle bundle0, z z0) {
        f f0 = this.e;
        android.support.v4.media.w w0 = (android.support.v4.media.w)f0.get(s);
        if(w0 == null) {
            w0 = new android.support.v4.media.w();
            f0.put(s, w0);
        }
        z0.getClass();
        z0.c = new WeakReference(w0);
        Bundle bundle1 = bundle0 == null ? null : new Bundle(bundle0);
        w0.putCallback(bundle1, z0);
        v v0 = this.g;
        if(v0 == null) {
            this.b.subscribe(s, z0.a);
            return;
        }
        try {
            Messenger messenger0 = this.h;
            v0.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", s);
            w.putBinder(bundle2, "data_callback_token", z0.b);
            bundle2.putBundle("data_options", bundle1);
            v0.b(3, bundle2, messenger0);
        }
        catch(RemoteException unused_ex) {
            Log.i("MediaBrowserCompat", "Remote error subscribing media item: " + s);
        }
    }

    @Override  // android.support.v4.media.h
    public void unsubscribe(String s, z z0) {
        f f0 = this.e;
        android.support.v4.media.w w0 = (android.support.v4.media.w)f0.get(s);
        if(w0 == null) {
            return;
        }
        v v0 = this.g;
        if(v0 == null) {
            MediaBrowser mediaBrowser0 = this.b;
            if(z0 == null) {
                mediaBrowser0.unsubscribe(s);
            }
            else {
                List list0 = w0.getCallbacks();
                List list1 = w0.getOptionsList();
                for(int v1 = list0.size() - 1; v1 >= 0; --v1) {
                    if(list0.get(v1) == z0) {
                        list0.remove(v1);
                        list1.remove(v1);
                    }
                }
                if(list0.size() == 0) {
                    mediaBrowser0.unsubscribe(s);
                }
            }
        }
        else {
            try {
                if(z0 == null) {
                    v0.a(s, null, this.h);
                }
                else {
                    List list2 = w0.getCallbacks();
                    List list3 = w0.getOptionsList();
                    int v2 = list2.size() - 1;
                label_28:
                    while(v2 >= 0) {
                        if(list2.get(v2) == z0) {
                            this.g.a(s, z0.b, this.h);
                            list2.remove(v2);
                            list3.remove(v2);
                        }
                        --v2;
                    }
                }
            }
            catch(RemoteException unused_ex) {
                Log.d("MediaBrowserCompat", "removeSubscription failed with RemoteException parentId=" + s);
                if(true) {
                    goto label_37;
                }
                goto label_28;
            }
        }
    label_37:
        if(w0.isEmpty() || z0 == null) {
            f0.remove(s);
        }
    }
}

