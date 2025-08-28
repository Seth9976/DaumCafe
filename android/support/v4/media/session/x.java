package android.support.v4.media.session;

import J1.h;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.media.AudioAttributes.Builder;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.VolumeProvider;
import android.media.session.MediaSession.QueueItem;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import r1.j;
import r1.r;

public abstract class x implements v {
    public final MediaSession a;
    public final MediaSessionCompat.Token b;
    public final Object c;
    public Bundle d;
    public boolean e;
    public final RemoteCallbackList f;
    public PlaybackStateCompat g;
    public List h;
    public MediaMetadataCompat i;
    public boolean j;
    public int k;
    public int l;
    public u m;
    public j n;

    public x(MediaSession mediaSession0, h h0, Bundle bundle0) {
        super();
        this.c = new Object();
        this.e = false;
        this.f = new RemoteCallbackList();
        this.a = mediaSession0;
        this.b = new MediaSessionCompat.Token(mediaSession0.getSessionToken(), new w(((y)this)), h0);
        this.d = bundle0;
        this.setFlags(3);
    }

    public x(Object object0) {
        super();
        this.c = new Object();
        this.e = false;
        this.f = new RemoteCallbackList();
        if(!(object0 instanceof MediaSession)) {
            throw new IllegalArgumentException("mediaSession is not a valid MediaSession object");
        }
        this.a = (MediaSession)object0;
        this.b = new MediaSessionCompat.Token(((MediaSession)object0).getSessionToken(), new w(((y)this)), null);
        this.d = null;
        this.setFlags(3);
    }

    @Override  // android.support.v4.media.session.v
    public u getCallback() {
        __monitor_enter(this.c);
        __monitor_exit(this.c);
        return this.m;
    }

    @Override  // android.support.v4.media.session.v
    public String getCallingPackage() {
        try {
            return (String)this.a.getClass().getMethod("getCallingPackage", null).invoke(this.a, null);
        }
        catch(Exception exception0) {
            Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", exception0);
            return null;
        }
    }

    @Override  // android.support.v4.media.session.v
    public j getCurrentControllerInfo() {
        __monitor_enter(this.c);
        __monitor_exit(this.c);
        return this.n;
    }

    @Override  // android.support.v4.media.session.v
    public Object getMediaSession() {
        return this.a;
    }

    @Override  // android.support.v4.media.session.v
    public PlaybackStateCompat getPlaybackState() {
        return this.g;
    }

    @Override  // android.support.v4.media.session.v
    public Object getRemoteControlClient() [...] // Inlined contents

    @Override  // android.support.v4.media.session.v
    public MediaSessionCompat.Token getSessionToken() {
        return this.b;
    }

    @Override  // android.support.v4.media.session.v
    public boolean isActive() {
        return this.a.isActive();
    }

    @Override  // android.support.v4.media.session.v
    public void release() {
        this.e = true;
        this.f.kill();
        this.a.setCallback(null);
        this.a.release();
    }

    @Override  // android.support.v4.media.session.v
    public void sendSessionEvent(String s, Bundle bundle0) {
        this.a.sendSessionEvent(s, bundle0);
    }

    @Override  // android.support.v4.media.session.v
    public void setActive(boolean z) {
        this.a.setActive(z);
    }

    @Override  // android.support.v4.media.session.v
    public void setCallback(u u0, Handler handler0) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.m = u0;
            this.a.setCallback((u0 == null ? null : u0.b), handler0);
            if(u0 != null) {
                Object object1 = u0.a;
                __monitor_enter(object1);
                try {
                    u0.c = new WeakReference(this);
                    s s0 = u0.d;
                    s s1 = null;
                    if(s0 != null) {
                        s0.removeCallbacksAndMessages(null);
                    }
                    if(handler0 != null) {
                        s1 = new s(u0, handler0.getLooper());
                    }
                    u0.d = s1;
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object1);
                    throw throwable1;
                }
                __monitor_exit(object1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // android.support.v4.media.session.v
    public void setCaptioningEnabled(boolean z) {
        if(this.j != z) {
            this.j = z;
            RemoteCallbackList remoteCallbackList0 = this.f;
            for(int v = remoteCallbackList0.beginBroadcast() - 1; v >= 0; --v) {
                c c0 = (c)remoteCallbackList0.getBroadcastItem(v);
                try {
                    c0.onCaptioningEnabledChanged(z);
                }
                catch(RemoteException unused_ex) {
                }
            }
            remoteCallbackList0.finishBroadcast();
        }
    }

    @Override  // android.support.v4.media.session.v
    public void setCurrentControllerInfo(j j0) {
        __monitor_enter(this.c);
        this.n = j0;
        __monitor_exit(this.c);
    }

    @Override  // android.support.v4.media.session.v
    public void setExtras(Bundle bundle0) {
        this.a.setExtras(bundle0);
    }

    @Override  // android.support.v4.media.session.v
    @SuppressLint({"WrongConstant"})
    public void setFlags(int v) {
        this.a.setFlags(v | 3);
    }

    @Override  // android.support.v4.media.session.v
    public void setMediaButtonReceiver(PendingIntent pendingIntent0) {
        this.a.setMediaButtonReceiver(pendingIntent0);
    }

    @Override  // android.support.v4.media.session.v
    public void setMetadata(MediaMetadataCompat mediaMetadataCompat0) {
        this.i = mediaMetadataCompat0;
        MediaMetadata mediaMetadata0 = mediaMetadataCompat0 == null ? null : ((MediaMetadata)mediaMetadataCompat0.getMediaMetadata());
        this.a.setMetadata(mediaMetadata0);
    }

    @Override  // android.support.v4.media.session.v
    public void setPlaybackState(PlaybackStateCompat playbackStateCompat0) {
        this.g = playbackStateCompat0;
        RemoteCallbackList remoteCallbackList0 = this.f;
        for(int v = remoteCallbackList0.beginBroadcast() - 1; v >= 0; --v) {
            c c0 = (c)remoteCallbackList0.getBroadcastItem(v);
            try {
                c0.onPlaybackStateChanged(playbackStateCompat0);
            }
            catch(RemoteException unused_ex) {
            }
        }
        remoteCallbackList0.finishBroadcast();
        PlaybackState playbackState0 = playbackStateCompat0 == null ? null : ((PlaybackState)playbackStateCompat0.getPlaybackState());
        this.a.setPlaybackState(playbackState0);
    }

    @Override  // android.support.v4.media.session.v
    public void setPlaybackToLocal(int v) {
        AudioAttributes.Builder audioAttributes$Builder0 = new AudioAttributes.Builder();
        audioAttributes$Builder0.setLegacyStreamType(v);
        AudioAttributes audioAttributes0 = audioAttributes$Builder0.build();
        this.a.setPlaybackToLocal(audioAttributes0);
    }

    @Override  // android.support.v4.media.session.v
    public void setPlaybackToRemote(r r0) {
        VolumeProvider volumeProvider0 = (VolumeProvider)r0.getVolumeProvider();
        this.a.setPlaybackToRemote(volumeProvider0);
    }

    @Override  // android.support.v4.media.session.v
    public void setQueue(List list0) {
        this.h = list0;
        MediaSession mediaSession0 = this.a;
        if(list0 == null) {
            mediaSession0.setQueue(null);
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            arrayList0.add(((MediaSession.QueueItem)((MediaSessionCompat.QueueItem)object0).getQueueItem()));
        }
        mediaSession0.setQueue(arrayList0);
    }

    @Override  // android.support.v4.media.session.v
    public void setQueueTitle(CharSequence charSequence0) {
        this.a.setQueueTitle(charSequence0);
    }

    @Override  // android.support.v4.media.session.v
    public void setRatingType(int v) {
        this.a.setRatingType(v);
    }

    @Override  // android.support.v4.media.session.v
    public void setRepeatMode(int v) {
        if(this.k != v) {
            this.k = v;
            RemoteCallbackList remoteCallbackList0 = this.f;
            for(int v1 = remoteCallbackList0.beginBroadcast() - 1; v1 >= 0; --v1) {
                c c0 = (c)remoteCallbackList0.getBroadcastItem(v1);
                try {
                    c0.onRepeatModeChanged(v);
                }
                catch(RemoteException unused_ex) {
                }
            }
            remoteCallbackList0.finishBroadcast();
        }
    }

    @Override  // android.support.v4.media.session.v
    public void setSessionActivity(PendingIntent pendingIntent0) {
        this.a.setSessionActivity(pendingIntent0);
    }

    @Override  // android.support.v4.media.session.v
    public void setShuffleMode(int v) {
        if(this.l != v) {
            this.l = v;
            RemoteCallbackList remoteCallbackList0 = this.f;
            for(int v1 = remoteCallbackList0.beginBroadcast() - 1; v1 >= 0; --v1) {
                c c0 = (c)remoteCallbackList0.getBroadcastItem(v1);
                try {
                    c0.onShuffleModeChanged(v);
                }
                catch(RemoteException unused_ex) {
                }
            }
            remoteCallbackList0.finishBroadcast();
        }
    }
}

