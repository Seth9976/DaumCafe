package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;

public abstract class e extends Binder implements f {
    public e() {
        super();
        this.attachInterface(this, "android.support.v4.media.session.IMediaSession");
    }

    @Override  // android.support.v4.media.session.f
    public abstract void addQueueItem(MediaDescriptionCompat arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void addQueueItemAt(MediaDescriptionCompat arg1, int arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void adjustVolume(int arg1, int arg2, String arg3);

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static f asInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("android.support.v4.media.session.IMediaSession");
        if(iInterface0 != null && iInterface0 instanceof f) {
            return (f)iInterface0;
        }
        f f0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        f0.a = iBinder0;
        return f0;
    }

    @Override  // android.support.v4.media.session.f
    public abstract void fastForward();

    public static f getDefaultImpl() {
        return d.sDefaultImpl;
    }

    @Override  // android.support.v4.media.session.f
    public abstract Bundle getExtras();

    @Override  // android.support.v4.media.session.f
    public abstract long getFlags();

    @Override  // android.support.v4.media.session.f
    public abstract PendingIntent getLaunchPendingIntent();

    @Override  // android.support.v4.media.session.f
    public abstract MediaMetadataCompat getMetadata();

    @Override  // android.support.v4.media.session.f
    public abstract String getPackageName();

    @Override  // android.support.v4.media.session.f
    public abstract PlaybackStateCompat getPlaybackState();

    @Override  // android.support.v4.media.session.f
    public abstract List getQueue();

    @Override  // android.support.v4.media.session.f
    public abstract CharSequence getQueueTitle();

    @Override  // android.support.v4.media.session.f
    public abstract int getRatingType();

    @Override  // android.support.v4.media.session.f
    public abstract int getRepeatMode();

    @Override  // android.support.v4.media.session.f
    public abstract Bundle getSessionInfo();

    @Override  // android.support.v4.media.session.f
    public abstract int getShuffleMode();

    @Override  // android.support.v4.media.session.f
    public abstract String getTag();

    @Override  // android.support.v4.media.session.f
    public abstract ParcelableVolumeInfo getVolumeAttributes();

    @Override  // android.support.v4.media.session.f
    public abstract boolean isCaptioningEnabled();

    @Override  // android.support.v4.media.session.f
    public abstract boolean isShuffleModeEnabledRemoved();

    @Override  // android.support.v4.media.session.f
    public abstract boolean isTransportControlEnabled();

    @Override  // android.support.v4.media.session.f
    public abstract void next();

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) {
        if(v != 0x5F4E5446) {
            boolean z = false;
            KeyEvent keyEvent0 = null;
            switch(v) {
                case 1: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s = parcel0.readString();
                    Bundle bundle0 = parcel0.readInt() == 0 ? null : ((Bundle)Bundle.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (MediaSessionCompat.ResultReceiverWrapper)MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(parcel0);
                    }
                    this.sendCommand(s, bundle0, ((MediaSessionCompat.ResultReceiverWrapper)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 2: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (KeyEvent)KeyEvent.CREATOR.createFromParcel(parcel0);
                    }
                    boolean z1 = this.sendMediaButton(keyEvent0);
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z1));
                    return true;
                }
                case 3: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.registerCallbackListener(b.asInterface(parcel0.readStrongBinder()));
                    parcel1.writeNoException();
                    return true;
                }
                case 4: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.unregisterCallbackListener(b.asInterface(parcel0.readStrongBinder()));
                    parcel1.writeNoException();
                    return true;
                }
                case 5: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean z2 = this.isTransportControlEnabled();
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z2));
                    return true;
                }
                case 6: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s1 = this.getPackageName();
                    parcel1.writeNoException();
                    parcel1.writeString(s1);
                    return true;
                }
                case 7: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s2 = this.getTag();
                    parcel1.writeNoException();
                    parcel1.writeString(s2);
                    return true;
                }
                case 8: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent pendingIntent0 = this.getLaunchPendingIntent();
                    parcel1.writeNoException();
                    if(pendingIntent0 != null) {
                        parcel1.writeInt(1);
                        pendingIntent0.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 9: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long v2 = this.getFlags();
                    parcel1.writeNoException();
                    parcel1.writeLong(v2);
                    return true;
                }
                case 10: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ParcelableVolumeInfo parcelableVolumeInfo0 = this.getVolumeAttributes();
                    parcel1.writeNoException();
                    if(parcelableVolumeInfo0 != null) {
                        parcel1.writeInt(1);
                        parcelableVolumeInfo0.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 11: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.adjustVolume(parcel0.readInt(), parcel0.readInt(), parcel0.readString());
                    parcel1.writeNoException();
                    return true;
                }
                case 12: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.setVolumeTo(parcel0.readInt(), parcel0.readInt(), parcel0.readString());
                    parcel1.writeNoException();
                    return true;
                }
                case 13: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.play();
                    parcel1.writeNoException();
                    return true;
                }
                case 14: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s3 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.playFromMediaId(s3, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 15: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s4 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.playFromSearch(s4, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 16: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Uri uri0 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.playFromUri(uri0, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 17: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.skipToQueueItem(parcel0.readLong());
                    parcel1.writeNoException();
                    return true;
                }
                case 18: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.pause();
                    parcel1.writeNoException();
                    return true;
                }
                case 19: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.stop();
                    parcel1.writeNoException();
                    return true;
                }
                case 20: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.next();
                    parcel1.writeNoException();
                    return true;
                }
                case 21: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.previous();
                    parcel1.writeNoException();
                    return true;
                }
                case 22: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.fastForward();
                    parcel1.writeNoException();
                    return true;
                }
                case 23: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.rewind();
                    parcel1.writeNoException();
                    return true;
                }
                case 24: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.seekTo(parcel0.readLong());
                    parcel1.writeNoException();
                    return true;
                }
                case 25: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (RatingCompat)RatingCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.rate(((RatingCompat)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 26: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s5 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.sendCustomAction(s5, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 27: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    MediaMetadataCompat mediaMetadataCompat0 = this.getMetadata();
                    parcel1.writeNoException();
                    if(mediaMetadataCompat0 != null) {
                        parcel1.writeInt(1);
                        mediaMetadataCompat0.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 28: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PlaybackStateCompat playbackStateCompat0 = this.getPlaybackState();
                    parcel1.writeNoException();
                    if(playbackStateCompat0 != null) {
                        parcel1.writeInt(1);
                        playbackStateCompat0.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 29: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List list0 = this.getQueue();
                    parcel1.writeNoException();
                    parcel1.writeTypedList(list0);
                    return true;
                }
                case 30: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequence0 = this.getQueueTitle();
                    parcel1.writeNoException();
                    if(charSequence0 != null) {
                        parcel1.writeInt(1);
                        TextUtils.writeToParcel(charSequence0, parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 0x1F: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundle1 = this.getExtras();
                    parcel1.writeNoException();
                    if(bundle1 != null) {
                        parcel1.writeInt(1);
                        bundle1.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 0x20: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int v3 = this.getRatingType();
                    parcel1.writeNoException();
                    parcel1.writeInt(v3);
                    return true;
                }
                case 33: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.prepare();
                    parcel1.writeNoException();
                    return true;
                }
                case 34: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s6 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.prepareFromMediaId(s6, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 35: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String s7 = parcel0.readString();
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.prepareFromSearch(s7, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 36: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Uri uri1 = parcel0.readInt() == 0 ? null : ((Uri)Uri.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.prepareFromUri(uri1, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 37: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int v4 = this.getRepeatMode();
                    parcel1.writeNoException();
                    parcel1.writeInt(v4);
                    return true;
                }
                case 38: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean z3 = this.isShuffleModeEnabledRemoved();
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z3));
                    return true;
                }
                case 39: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.setRepeatMode(parcel0.readInt());
                    parcel1.writeNoException();
                    return true;
                }
                case 40: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        z = true;
                    }
                    this.setShuffleModeEnabledRemoved(z);
                    parcel1.writeNoException();
                    return true;
                }
                case 41: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.addQueueItem(((MediaDescriptionCompat)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 42: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.addQueueItemAt(((MediaDescriptionCompat)keyEvent0), parcel0.readInt());
                    parcel1.writeNoException();
                    return true;
                }
                case 43: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
                    }
                    this.removeQueueItem(((MediaDescriptionCompat)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                case 44: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.removeQueueItemAt(parcel0.readInt());
                    parcel1.writeNoException();
                    return true;
                }
                case 45: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean z4 = this.isCaptioningEnabled();
                    parcel1.writeNoException();
                    parcel1.writeInt(((int)z4));
                    return true;
                }
                case 46: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    if(parcel0.readInt() != 0) {
                        z = true;
                    }
                    this.setCaptioningEnabled(z);
                    parcel1.writeNoException();
                    return true;
                }
                case 0x2F: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int v5 = this.getShuffleMode();
                    parcel1.writeNoException();
                    parcel1.writeInt(v5);
                    return true;
                }
                case 0x30: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.setShuffleMode(parcel0.readInt());
                    parcel1.writeNoException();
                    return true;
                }
                case 49: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    this.setPlaybackSpeed(parcel0.readFloat());
                    parcel1.writeNoException();
                    return true;
                }
                case 50: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundle2 = this.getSessionInfo();
                    parcel1.writeNoException();
                    if(bundle2 != null) {
                        parcel1.writeInt(1);
                        bundle2.writeToParcel(parcel1, 1);
                        return true;
                    }
                    parcel1.writeInt(0);
                    return true;
                }
                case 51: {
                    parcel0.enforceInterface("android.support.v4.media.session.IMediaSession");
                    RatingCompat ratingCompat0 = parcel0.readInt() == 0 ? null : ((RatingCompat)RatingCompat.CREATOR.createFromParcel(parcel0));
                    if(parcel0.readInt() != 0) {
                        keyEvent0 = (Bundle)Bundle.CREATOR.createFromParcel(parcel0);
                    }
                    this.rateWithExtras(ratingCompat0, ((Bundle)keyEvent0));
                    parcel1.writeNoException();
                    return true;
                }
                default: {
                    return super.onTransact(v, parcel0, parcel1, v1);
                }
            }
        }
        parcel1.writeString("android.support.v4.media.session.IMediaSession");
        return true;
    }

    @Override  // android.support.v4.media.session.f
    public abstract void pause();

    @Override  // android.support.v4.media.session.f
    public abstract void play();

    @Override  // android.support.v4.media.session.f
    public abstract void playFromMediaId(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void playFromSearch(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void playFromUri(Uri arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void prepare();

    @Override  // android.support.v4.media.session.f
    public abstract void prepareFromMediaId(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void prepareFromSearch(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void prepareFromUri(Uri arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void previous();

    @Override  // android.support.v4.media.session.f
    public abstract void rate(RatingCompat arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void rateWithExtras(RatingCompat arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract void registerCallbackListener(c arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void removeQueueItem(MediaDescriptionCompat arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void removeQueueItemAt(int arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void rewind();

    @Override  // android.support.v4.media.session.f
    public abstract void seekTo(long arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void sendCommand(String arg1, Bundle arg2, MediaSessionCompat.ResultReceiverWrapper arg3);

    @Override  // android.support.v4.media.session.f
    public abstract void sendCustomAction(String arg1, Bundle arg2);

    @Override  // android.support.v4.media.session.f
    public abstract boolean sendMediaButton(KeyEvent arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void setCaptioningEnabled(boolean arg1);

    public static boolean setDefaultImpl(f f0) {
        if(d.sDefaultImpl == null && f0 != null) {
            d.sDefaultImpl = f0;
            return true;
        }
        return false;
    }

    @Override  // android.support.v4.media.session.f
    public abstract void setPlaybackSpeed(float arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void setRepeatMode(int arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void setShuffleMode(int arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void setShuffleModeEnabledRemoved(boolean arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void setVolumeTo(int arg1, int arg2, String arg3);

    @Override  // android.support.v4.media.session.f
    public abstract void skipToQueueItem(long arg1);

    @Override  // android.support.v4.media.session.f
    public abstract void stop();

    @Override  // android.support.v4.media.session.f
    public abstract void unregisterCallbackListener(c arg1);
}

