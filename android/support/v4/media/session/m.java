package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController.PlaybackInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession.Token;
import android.media.session.PlaybackState;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class m implements k {
    public final MediaController a;
    public final Object b;
    public final ArrayList c;
    public final HashMap d;
    public Bundle e;
    public final MediaSessionCompat.Token f;

    public m(Context context0, MediaSessionCompat.Token mediaSessionCompat$Token0) {
        super();
        this.b = new Object();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.f = mediaSessionCompat$Token0;
        this.a = new MediaController(context0, ((MediaSession.Token)mediaSessionCompat$Token0.getToken()));
        if(mediaSessionCompat$Token0.getExtraBinder() == null) {
            MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver0 = new MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver(null);  // 初始化器: Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V
            mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver0.b = new WeakReference(this);
            this.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver0);
        }
    }

    public final void a() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
        if(mediaSessionCompat$Token0.getExtraBinder() == null) {
            return;
        }
        ArrayList arrayList0 = this.c;
        for(Object object0: arrayList0) {
            l l0 = new l(((j)object0));  // 初始化器: Landroid/support/v4/media/session/i;-><init>(Landroid/support/v4/media/session/j;)V
            this.d.put(((j)object0), l0);
            ((j)object0).c = l0;
            try {
                mediaSessionCompat$Token0.getExtraBinder().registerCallbackListener(l0);
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", remoteException0);
                break;
            }
            ((j)object0).a(13, null, null);
        }
        arrayList0.clear();
    }

    @Override  // android.support.v4.media.session.k
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        if((this.getFlags() & 4L) == 0L) {
            throw new UnsupportedOperationException("This session doesn\'t support queue management operations");
        }
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", mediaDescriptionCompat0);
        this.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM", bundle0, null);
    }

    @Override  // android.support.v4.media.session.k
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        if((this.getFlags() & 4L) == 0L) {
            throw new UnsupportedOperationException("This session doesn\'t support queue management operations");
        }
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", mediaDescriptionCompat0);
        bundle0.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", v);
        this.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle0, null);
    }

    @Override  // android.support.v4.media.session.k
    public void adjustVolume(int v, int v1) {
        this.a.adjustVolume(v, v1);
    }

    @Override  // android.support.v4.media.session.k
    public boolean dispatchMediaButtonEvent(KeyEvent keyEvent0) {
        return this.a.dispatchMediaButtonEvent(keyEvent0);
    }

    @Override  // android.support.v4.media.session.k
    public Bundle getExtras() {
        return this.a.getExtras();
    }

    @Override  // android.support.v4.media.session.k
    public long getFlags() {
        return this.a.getFlags();
    }

    @Override  // android.support.v4.media.session.k
    public Object getMediaController() {
        return this.a;
    }

    @Override  // android.support.v4.media.session.k
    public MediaMetadataCompat getMetadata() {
        MediaMetadata mediaMetadata0 = this.a.getMetadata();
        return mediaMetadata0 == null ? null : MediaMetadataCompat.fromMediaMetadata(mediaMetadata0);
    }

    @Override  // android.support.v4.media.session.k
    public String getPackageName() {
        return this.a.getPackageName();
    }

    @Override  // android.support.v4.media.session.k
    public n getPlaybackInfo() {
        MediaController.PlaybackInfo mediaController$PlaybackInfo0 = this.a.getPlaybackInfo();
        return mediaController$PlaybackInfo0 == null ? null : new n(mediaController$PlaybackInfo0.getPlaybackType(), AudioAttributesCompat.wrap(mediaController$PlaybackInfo0.getAudioAttributes()), mediaController$PlaybackInfo0.getVolumeControl(), mediaController$PlaybackInfo0.getMaxVolume(), mediaController$PlaybackInfo0.getCurrentVolume());
    }

    @Override  // android.support.v4.media.session.k
    public PlaybackStateCompat getPlaybackState() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
        if(mediaSessionCompat$Token0.getExtraBinder() != null) {
            try {
                return mediaSessionCompat$Token0.getExtraBinder().getPlaybackState();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", remoteException0);
            }
        }
        PlaybackState playbackState0 = this.a.getPlaybackState();
        return playbackState0 == null ? null : PlaybackStateCompat.fromPlaybackState(playbackState0);
    }

    @Override  // android.support.v4.media.session.k
    public List getQueue() {
        List list0 = this.a.getQueue();
        return list0 == null ? null : MediaSessionCompat.QueueItem.fromQueueItemList(list0);
    }

    @Override  // android.support.v4.media.session.k
    public CharSequence getQueueTitle() {
        return this.a.getQueueTitle();
    }

    @Override  // android.support.v4.media.session.k
    public int getRatingType() {
        return this.a.getRatingType();
    }

    @Override  // android.support.v4.media.session.k
    public int getRepeatMode() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
        if(mediaSessionCompat$Token0.getExtraBinder() != null) {
            try {
                return mediaSessionCompat$Token0.getExtraBinder().getRepeatMode();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", remoteException0);
            }
        }
        return -1;
    }

    @Override  // android.support.v4.media.session.k
    public PendingIntent getSessionActivity() {
        return this.a.getSessionActivity();
    }

    @Override  // android.support.v4.media.session.k
    public Bundle getSessionInfo() {
        if(this.e != null) {
            return new Bundle(this.e);
        }
        if(Build.VERSION.SDK_INT >= 29) {
            this.e = this.a.getSessionInfo();
        }
        else {
            MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
            if(mediaSessionCompat$Token0.getExtraBinder() != null) {
                try {
                    this.e = mediaSessionCompat$Token0.getExtraBinder().getSessionInfo();
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in getSessionInfo.", remoteException0);
                    this.e = Bundle.EMPTY;
                }
            }
        }
        Bundle bundle0 = E.unparcelWithClassLoader(this.e);
        this.e = bundle0;
        return bundle0 == null ? Bundle.EMPTY : new Bundle(this.e);
    }

    @Override  // android.support.v4.media.session.k
    public int getShuffleMode() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
        if(mediaSessionCompat$Token0.getExtraBinder() != null) {
            try {
                return mediaSessionCompat$Token0.getExtraBinder().getShuffleMode();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", remoteException0);
            }
        }
        return -1;
    }

    @Override  // android.support.v4.media.session.k
    public o getTransportControls() {
        return new p(this.a.getTransportControls());
    }

    @Override  // android.support.v4.media.session.k
    public boolean isCaptioningEnabled() {
        MediaSessionCompat.Token mediaSessionCompat$Token0 = this.f;
        if(mediaSessionCompat$Token0.getExtraBinder() != null) {
            try {
                return mediaSessionCompat$Token0.getExtraBinder().isCaptioningEnabled();
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", remoteException0);
            }
        }
        return false;
    }

    @Override  // android.support.v4.media.session.k
    public boolean isSessionReady() {
        return this.f.getExtraBinder() != null;
    }

    @Override  // android.support.v4.media.session.k
    public final void registerCallback(j j0, Handler handler0) {
        this.a.registerCallback(j0.a, handler0);
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.f.getExtraBinder() == null) {
                j0.c = null;
                this.c.add(j0);
            }
            else {
                l l0 = new l(j0);  // 初始化器: Landroid/support/v4/media/session/i;-><init>(Landroid/support/v4/media/session/j;)V
                this.d.put(j0, l0);
                j0.c = l0;
                try {
                    this.f.getExtraBinder().registerCallbackListener(l0);
                    j0.a(13, null, null);
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", remoteException0);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // android.support.v4.media.session.k
    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        if((this.getFlags() & 4L) == 0L) {
            throw new UnsupportedOperationException("This session doesn\'t support queue management operations");
        }
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", mediaDescriptionCompat0);
        this.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle0, null);
    }

    @Override  // android.support.v4.media.session.k
    public void sendCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        this.a.sendCommand(s, bundle0, resultReceiver0);
    }

    @Override  // android.support.v4.media.session.k
    public void setVolumeTo(int v, int v1) {
        this.a.setVolumeTo(v, v1);
    }

    @Override  // android.support.v4.media.session.k
    public final void unregisterCallback(j j0) {
        this.a.unregisterCallback(j0.a);
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.f.getExtraBinder() == null) {
                this.c.remove(j0);
            }
            else {
                try {
                    l l0 = (l)this.d.remove(j0);
                    if(l0 != null) {
                        j0.c = null;
                        this.f.getExtraBinder().unregisterCallbackListener(l0);
                    }
                }
                catch(RemoteException remoteException0) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", remoteException0);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

