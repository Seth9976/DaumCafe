package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.util.List;

public abstract class b extends Binder implements c {
    public b() {
        super();
        this.attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static c asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
        if(iInterface0 != null && iInterface0 instanceof c) {
            return (c)iInterface0;
        }
        c c0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = iBinder0;
        return c0;
    }

    public static c getDefaultImpl() {
        return a.sDefaultImpl;
    }

    @Override  // android.support.v4.media.session.c
    public abstract void onCaptioningEnabledChanged(boolean arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onEvent(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.c
    public abstract void onExtrasChanged(Bundle arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onMetadataChanged(MediaMetadataCompat arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onPlaybackStateChanged(PlaybackStateCompat arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onQueueChanged(List arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onQueueTitleChanged(CharSequence arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onRepeatModeChanged(int arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onSessionDestroyed();

    @Override  // android.support.v4.media.session.c
    public abstract void onSessionReady();

    @Override  // android.support.v4.media.session.c
    public abstract void onShuffleModeChanged(int arg1);

    @Override  // android.support.v4.media.session.c
    public abstract void onShuffleModeChangedRemoved(boolean arg1);

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        if(v != 0x5F4E5446) {
            boolean z = false;
            Bundle bundle0 = null;
            switch(v) {
                case 1: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    String s = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onEvent(s, bundle0);
                    return true;
                }
                case 2: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    this.onSessionDestroyed();
                    return true;
                }
                case 3: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (PlaybackStateCompat)PlaybackStateCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.onPlaybackStateChanged(((PlaybackStateCompat)bundle0));
                    return true;
                }
                case 4: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.onMetadataChanged(((MediaMetadataCompat)bundle0));
                    return true;
                }
                case 5: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    this.onQueueChanged(parcel0.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                }
                case 6: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
                    }
                    this.onQueueTitleChanged(((CharSequence)bundle0));
                    return true;
                }
                case 7: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.onExtrasChanged(bundle0);
                    return true;
                }
                case 8: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        bundle0 = (ParcelableVolumeInfo)ParcelableVolumeInfo.CREATOR.createFromParcel(parcel0);
                    }
                    this.onVolumeInfoChanged(((ParcelableVolumeInfo)bundle0));
                    return true;
                }
                case 9: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    this.onRepeatModeChanged(parcel0.readInt());
                    return true;
                }
                case 10: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        z = true;
                    }
                    this.onShuffleModeChangedRemoved(z);
                    return true;
                }
                case 11: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if(parcel0.readInt() != 0) {
                        z = true;
                    }
                    this.onCaptioningEnabledChanged(z);
                    return true;
                }
                case 12: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    this.onShuffleModeChanged(parcel0.readInt());
                    return true;
                }
                case 13: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    this.onSessionReady();
                    return true;
                }
                default: {
                    return super.onTransact(v, parcel0, parcel1, v1);
                }
            }
        }
        parcel1.writeString("android.support.v4.media.session.IMediaControllerCallback");
        return true;
    }

    @Override  // android.support.v4.media.session.c
    public abstract void onVolumeInfoChanged(ParcelableVolumeInfo arg1);

    public static boolean setDefaultImpl(c c0) {
        if(a.sDefaultImpl == null && c0 != null) {
            a.sDefaultImpl = c0;
            return true;
        }
        return false;
    }
}

