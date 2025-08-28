package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;

public final class d implements f {
    public IBinder a;
    public static f sDefaultImpl;

    @Override  // android.support.v4.media.session.f
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(mediaDescriptionCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                mediaDescriptionCompat0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(41, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().addQueueItem(mediaDescriptionCompat0);
                goto label_10;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_10:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_13:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(mediaDescriptionCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                mediaDescriptionCompat0.writeToParcel(parcel0, 0);
            }
            parcel0.writeInt(v);
            if(!this.a.transact(42, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().addQueueItemAt(mediaDescriptionCompat0, v);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void adjustVolume(int v, int v1, String s) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(v);
            parcel0.writeInt(v1);
            parcel0.writeString(s);
            if(!this.a.transact(11, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().adjustVolume(v, v1, s);
                goto label_8;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_8:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_11:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override  // android.support.v4.media.session.f
    public void fastForward() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(22, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().fastForward();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public Bundle getExtras() {
        Bundle bundle1;
        Bundle bundle0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(0x1F, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                bundle0 = parcel1.readInt() == 0 ? null : ((Bundle)Bundle.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return bundle0;
        try {
        label_9:
            bundle1 = e.getDefaultImpl().getExtras();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return bundle1;
    }

    @Override  // android.support.v4.media.session.f
    public long getFlags() {
        long v1;
        long v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(9, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                v = e.getDefaultImpl().getFlags();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return v;
        try {
        label_8:
            parcel1.readException();
            v1 = parcel1.readLong();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v1;
    }

    public String getInterfaceDescriptor() {
        return "android.support.v4.media.session.IMediaSession";
    }

    @Override  // android.support.v4.media.session.f
    public PendingIntent getLaunchPendingIntent() {
        PendingIntent pendingIntent1;
        PendingIntent pendingIntent0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(8, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                pendingIntent0 = parcel1.readInt() == 0 ? null : ((PendingIntent)PendingIntent.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return pendingIntent0;
        try {
        label_9:
            pendingIntent1 = e.getDefaultImpl().getLaunchPendingIntent();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return pendingIntent1;
    }

    @Override  // android.support.v4.media.session.f
    public MediaMetadataCompat getMetadata() {
        MediaMetadataCompat mediaMetadataCompat1;
        MediaMetadataCompat mediaMetadataCompat0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(27, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                mediaMetadataCompat0 = parcel1.readInt() == 0 ? null : ((MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return mediaMetadataCompat0;
        try {
        label_9:
            mediaMetadataCompat1 = e.getDefaultImpl().getMetadata();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return mediaMetadataCompat1;
    }

    @Override  // android.support.v4.media.session.f
    public String getPackageName() {
        String s1;
        String s;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(6, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                s = e.getDefaultImpl().getPackageName();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return s;
        try {
        label_8:
            parcel1.readException();
            s1 = parcel1.readString();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return s1;
    }

    @Override  // android.support.v4.media.session.f
    public PlaybackStateCompat getPlaybackState() {
        PlaybackStateCompat playbackStateCompat1;
        PlaybackStateCompat playbackStateCompat0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(28, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                playbackStateCompat0 = parcel1.readInt() == 0 ? null : ((PlaybackStateCompat)PlaybackStateCompat.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return playbackStateCompat0;
        try {
        label_9:
            playbackStateCompat1 = e.getDefaultImpl().getPlaybackState();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return playbackStateCompat1;
    }

    @Override  // android.support.v4.media.session.f
    public List getQueue() {
        List list1;
        List list0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(29, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                list0 = e.getDefaultImpl().getQueue();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return list0;
        try {
        label_8:
            parcel1.readException();
            list1 = parcel1.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR);
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return list1;
    }

    @Override  // android.support.v4.media.session.f
    public CharSequence getQueueTitle() {
        CharSequence charSequence1;
        CharSequence charSequence0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(30, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                charSequence0 = parcel1.readInt() == 0 ? null : ((CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return charSequence0;
        try {
        label_9:
            charSequence1 = e.getDefaultImpl().getQueueTitle();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return charSequence1;
    }

    @Override  // android.support.v4.media.session.f
    public int getRatingType() {
        int v1;
        int v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(0x20, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                v = e.getDefaultImpl().getRatingType();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return v;
        try {
        label_8:
            parcel1.readException();
            v1 = parcel1.readInt();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v1;
    }

    @Override  // android.support.v4.media.session.f
    public int getRepeatMode() {
        int v1;
        int v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(37, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                v = e.getDefaultImpl().getRepeatMode();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return v;
        try {
        label_8:
            parcel1.readException();
            v1 = parcel1.readInt();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v1;
    }

    @Override  // android.support.v4.media.session.f
    public Bundle getSessionInfo() {
        Bundle bundle1;
        Bundle bundle0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(50, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                bundle0 = parcel1.readInt() == 0 ? null : ((Bundle)Bundle.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return bundle0;
        try {
        label_9:
            bundle1 = e.getDefaultImpl().getSessionInfo();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return bundle1;
    }

    @Override  // android.support.v4.media.session.f
    public int getShuffleMode() {
        int v1;
        int v;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(0x2F, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                v = e.getDefaultImpl().getShuffleMode();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return v;
        try {
        label_8:
            parcel1.readException();
            v1 = parcel1.readInt();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return v1;
    }

    @Override  // android.support.v4.media.session.f
    public String getTag() {
        String s1;
        String s;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(7, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                s = e.getDefaultImpl().getTag();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return s;
        try {
        label_8:
            parcel1.readException();
            s1 = parcel1.readString();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return s1;
    }

    @Override  // android.support.v4.media.session.f
    public ParcelableVolumeInfo getVolumeAttributes() {
        ParcelableVolumeInfo parcelableVolumeInfo1;
        ParcelableVolumeInfo parcelableVolumeInfo0;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(this.a.transact(10, parcel0, parcel1, 0) || e.getDefaultImpl() == null) {
                parcel1.readException();
                parcelableVolumeInfo0 = parcel1.readInt() == 0 ? null : ((ParcelableVolumeInfo)ParcelableVolumeInfo.CREATOR.createFromParcel(parcel1));
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return parcelableVolumeInfo0;
        try {
        label_9:
            parcelableVolumeInfo1 = e.getDefaultImpl().getVolumeAttributes();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return parcelableVolumeInfo1;
    }

    @Override  // android.support.v4.media.session.f
    public boolean isCaptioningEnabled() {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            z = false;
            if(!this.a.transact(45, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().isCaptioningEnabled();
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_9:
            parcel1.readException();
            if(parcel1.readInt() != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // android.support.v4.media.session.f
    public boolean isShuffleModeEnabledRemoved() {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            z = false;
            if(!this.a.transact(38, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().isShuffleModeEnabledRemoved();
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_9:
            parcel1.readException();
            if(parcel1.readInt() != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // android.support.v4.media.session.f
    public boolean isTransportControlEnabled() {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            z = false;
            if(!this.a.transact(5, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().isTransportControlEnabled();
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_9:
            parcel1.readException();
            if(parcel1.readInt() != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // android.support.v4.media.session.f
    public void next() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(20, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().next();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void pause() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(18, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().pause();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void play() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(13, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().play();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void playFromMediaId(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(14, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().playFromMediaId(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void playFromSearch(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(15, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().playFromSearch(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void playFromUri(Uri uri0, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(16, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().playFromUri(uri0, bundle0);
                goto label_15;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_15:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_18:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void prepare() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(33, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().prepare();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void prepareFromMediaId(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(34, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().prepareFromMediaId(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void prepareFromSearch(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(35, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().prepareFromSearch(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void prepareFromUri(Uri uri0, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(uri0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                uri0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(36, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().prepareFromUri(uri0, bundle0);
                goto label_15;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_15:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_18:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void previous() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(21, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().previous();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void rate(RatingCompat ratingCompat0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(ratingCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                ratingCompat0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(25, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().rate(ratingCompat0);
                goto label_10;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_10:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_13:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void rateWithExtras(RatingCompat ratingCompat0, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(ratingCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                ratingCompat0.writeToParcel(parcel0, 0);
            }
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(51, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().rateWithExtras(ratingCompat0, bundle0);
                goto label_15;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_15:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_18:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void registerCallbackListener(c c0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            if(!this.a.transact(3, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().registerCallbackListener(c0);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(mediaDescriptionCompat0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                mediaDescriptionCompat0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(43, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().removeQueueItem(mediaDescriptionCompat0);
                goto label_10;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_10:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_13:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void removeQueueItemAt(int v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(v);
            if(!this.a.transact(44, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().removeQueueItemAt(v);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void rewind() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(23, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().rewind();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void seekTo(long v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeLong(v);
            if(!this.a.transact(24, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().seekTo(v);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void sendCommand(String s, Bundle bundle0, MediaSessionCompat.ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(mediaSessionCompat$ResultReceiverWrapper0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                mediaSessionCompat$ResultReceiverWrapper0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(1, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().sendCommand(s, bundle0, mediaSessionCompat$ResultReceiverWrapper0);
                goto label_16;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_16:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_19:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void sendCustomAction(String s, Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeString(s);
            if(bundle0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                bundle0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(26, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().sendCustomAction(s, bundle0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_14:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public boolean sendMediaButton(KeyEvent keyEvent0) {
        boolean z1;
        boolean z;
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            z = true;
            if(keyEvent0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                keyEvent0.writeToParcel(parcel0, 0);
            }
            if(!this.a.transact(2, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                z1 = e.getDefaultImpl().sendMediaButton(keyEvent0);
                goto label_11;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_11:
        parcel1.recycle();
        parcel0.recycle();
        return z1;
        try {
        label_14:
            parcel1.readException();
            if(parcel1.readInt() == 0) {
                goto label_21;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
        }
        parcel1.recycle();
        parcel0.recycle();
        throw throwable0;
    label_21:
        z = false;
    label_22:
        parcel1.recycle();
        parcel0.recycle();
        return z;
    }

    @Override  // android.support.v4.media.session.f
    public void setCaptioningEnabled(boolean z) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(((int)z));
            if(!this.a.transact(46, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setCaptioningEnabled(z);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void setPlaybackSpeed(float f) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeFloat(f);
            if(!this.a.transact(49, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setPlaybackSpeed(f);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void setRepeatMode(int v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(v);
            if(!this.a.transact(39, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setRepeatMode(v);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void setShuffleMode(int v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(v);
            if(!this.a.transact(0x30, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setShuffleMode(v);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void setShuffleModeEnabledRemoved(boolean z) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(((int)z));
            if(!this.a.transact(40, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setShuffleModeEnabledRemoved(z);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void setVolumeTo(int v, int v1, String s) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeInt(v);
            parcel0.writeInt(v1);
            parcel0.writeString(s);
            if(!this.a.transact(12, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().setVolumeTo(v, v1, s);
                goto label_8;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_8:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_11:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void skipToQueueItem(long v) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeLong(v);
            if(!this.a.transact(17, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().skipToQueueItem(v);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void stop() {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if(!this.a.transact(19, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().stop();
                goto label_5;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_5:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_8:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }

    @Override  // android.support.v4.media.session.f
    public void unregisterCallbackListener(c c0) {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        try {
            parcel0.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcel0.writeStrongBinder((c0 == null ? null : c0.asBinder()));
            if(!this.a.transact(4, parcel0, parcel1, 0) && e.getDefaultImpl() != null) {
                e.getDefaultImpl().unregisterCallbackListener(c0);
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
    label_6:
        parcel1.recycle();
        parcel0.recycle();
        return;
        try {
        label_9:
            parcel1.readException();
        }
        catch(Throwable throwable0) {
            parcel1.recycle();
            parcel0.recycle();
            throw throwable0;
        }
        parcel1.recycle();
        parcel0.recycle();
    }
}

