package android.support.v4.media.session;

import J1.b;
import J1.h;
import android.annotation.SuppressLint;
import android.media.session.MediaSession.Token;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import s0.w;

@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat.Token implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Object b;
    public final Object c;
    public f d;
    public h e;

    static {
        MediaSessionCompat.Token.CREATOR = new D();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaSessionCompat.Token(Object object0, f f0, h h0) {
        super();
        this.b = new Object();
        this.c = object0;
        this.d = f0;
        this.e = h0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof MediaSessionCompat.Token)) {
            return false;
        }
        Object object1 = this.c;
        if(object1 == null) {
            return ((MediaSessionCompat.Token)object0).c == null;
        }
        Object object2 = ((MediaSessionCompat.Token)object0).c;
        return object2 == null ? false : object1.equals(object2);
    }

    public static MediaSessionCompat.Token fromBundle(Bundle bundle0) {
        if(bundle0 == null) {
            return null;
        }
        f f0 = e.asInterface(w.getBinder(bundle0, "android.support.v4.media.session.EXTRA_BINDER"));
        h h0 = b.getVersionedParcelable(bundle0, "android.support.v4.media.session.SESSION_TOKEN2");
        MediaSessionCompat.Token mediaSessionCompat$Token0 = (MediaSessionCompat.Token)bundle0.getParcelable("android.support.v4.media.session.TOKEN");
        return mediaSessionCompat$Token0 == null ? null : new MediaSessionCompat.Token(mediaSessionCompat$Token0.c, f0, h0);
    }

    public static MediaSessionCompat.Token fromToken(Object object0) {
        return MediaSessionCompat.Token.fromToken(object0, null);
    }

    public static MediaSessionCompat.Token fromToken(Object object0, f f0) {
        if(object0 != null) {
            if(!(object0 instanceof MediaSession.Token)) {
                throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
            }
            return new MediaSessionCompat.Token(object0, f0, null);
        }
        return null;
    }

    public f getExtraBinder() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.d;
    }

    public h getSession2Token() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.e;
    }

    public Object getToken() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c == null ? 0 : this.c.hashCode();
    }

    public void setExtraBinder(f f0) {
        __monitor_enter(this.b);
        this.d = f0;
        __monitor_exit(this.b);
    }

    public void setSession2Token(h h0) {
        __monitor_enter(this.b);
        this.e = h0;
        __monitor_exit(this.b);
    }

    public Bundle toBundle() {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.v4.media.session.TOKEN", this);
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            f f0 = this.d;
            if(f0 != null) {
                w.putBinder(bundle0, "android.support.v4.media.session.EXTRA_BINDER", f0.asBinder());
            }
            h h0 = this.e;
            if(h0 != null) {
                b.putVersionedParcelable(bundle0, "android.support.v4.media.session.SESSION_TOKEN2", h0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return bundle0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(((Parcelable)this.c), v);
    }
}

