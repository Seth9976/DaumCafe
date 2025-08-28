package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.util.List;

public final class a implements c {
    public IBinder a;
    public static c sDefaultImpl;

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    public String getInterfaceDescriptor() {
        return "android.support.v4.media.session.IMediaControllerCallback";
    }

    @Override  // android.support.v4.media.session.c
    public void onCaptioningEnabledChanged(boolean z) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeInt(((int)z));
            if(!this.a.transact(11, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onCaptioningEnabledChanged(z);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_9:
        parcel0.recycle();
        return;
    label_11:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onEvent(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(1, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onEvent(s, bundle0);
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_14:
        parcel0.recycle();
        return;
    label_16:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onExtrasChanged(Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(7, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onExtrasChanged(bundle0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_13:
        parcel0.recycle();
        return;
    label_15:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(mediaMetadataCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                mediaMetadataCompat0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(4, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onMetadataChanged(mediaMetadataCompat0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_13:
        parcel0.recycle();
        return;
    label_15:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(playbackStateCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                playbackStateCompat0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(3, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onPlaybackStateChanged(playbackStateCompat0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_13:
        parcel0.recycle();
        return;
    label_15:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onQueueChanged(List list0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeTypedList(list0);
            if(!this.a.transact(5, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onQueueChanged(list0);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_9:
        parcel0.recycle();
        return;
    label_11:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onQueueTitleChanged(CharSequence charSequence0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(charSequence0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                TextUtils.writeToParcel(charSequence0, parcel0, 0);
            }
            if(!this.a.transact(6, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onQueueTitleChanged(charSequence0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_13:
        parcel0.recycle();
        return;
    label_15:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onRepeatModeChanged(int v) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeInt(v);
            if(!this.a.transact(9, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onRepeatModeChanged(v);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_9:
        parcel0.recycle();
        return;
    label_11:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onSessionDestroyed() {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(!this.a.transact(2, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onSessionDestroyed();
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_8:
        parcel0.recycle();
        return;
    label_10:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onSessionReady() {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(!this.a.transact(13, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onSessionReady();
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_8:
        parcel0.recycle();
        return;
    label_10:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onShuffleModeChanged(int v) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeInt(v);
            if(!this.a.transact(12, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onShuffleModeChanged(v);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_9:
        parcel0.recycle();
        return;
    label_11:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onShuffleModeChangedRemoved(boolean z) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcel0.writeInt(((int)z));
            if(!this.a.transact(10, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onShuffleModeChangedRemoved(z);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
    label_9:
        parcel0.recycle();
        return;
    label_11:
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.c
    public void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo0) {
        Parcel parcel0 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if(parcelableVolumeInfo0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                parcelableVolumeInfo0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(8, parcel0, null, 1) && b.getDefaultImpl() != null) {
                b.getDefaultImpl().onVolumeInfoChanged(parcelableVolumeInfo0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        parcel0.recycle();
        throw throwable0;
    label_13:
        parcel0.recycle();
        return;
    label_15:
        parcel0.recycle();
    }
}

