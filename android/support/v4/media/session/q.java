package android.support.v4.media.session;

import J1.h;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession.Token;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import r1.n;

public final class q {
    public static final String COMMAND_ADD_QUEUE_ITEM = "android.support.v4.media.session.command.ADD_QUEUE_ITEM";
    public static final String COMMAND_ADD_QUEUE_ITEM_AT = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT";
    public static final String COMMAND_ARGUMENT_INDEX = "android.support.v4.media.session.command.ARGUMENT_INDEX";
    public static final String COMMAND_ARGUMENT_MEDIA_DESCRIPTION = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION";
    public static final String COMMAND_GET_EXTRA_BINDER = "android.support.v4.media.session.command.GET_EXTRA_BINDER";
    public static final String COMMAND_REMOVE_QUEUE_ITEM = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM";
    public static final String COMMAND_REMOVE_QUEUE_ITEM_AT = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT";
    public final m a;
    public final MediaSessionCompat.Token b;
    public final ConcurrentHashMap c;

    public q(Context context0, E e0) {
        super();
        this.c = new ConcurrentHashMap();
        if(e0 == null) {
            throw new IllegalArgumentException("session must not be null");
        }
        MediaSessionCompat.Token mediaSessionCompat$Token0 = e0.getSessionToken();
        this.b = mediaSessionCompat$Token0;
        this.a = new m(context0, mediaSessionCompat$Token0);
    }

    public q(Context context0, MediaSessionCompat.Token mediaSessionCompat$Token0) {
        super();
        this.c = new ConcurrentHashMap();
        if(mediaSessionCompat$Token0 == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.b = mediaSessionCompat$Token0;
        this.a = new m(context0, mediaSessionCompat$Token0);
    }

    public static void a(Bundle bundle0, String s) {
        if(s == null) {
            return;
        }
        if((s.equals("android.support.v4.media.session.action.FOLLOW") || s.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle0 == null || !bundle0.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE"))) {
            throw new IllegalArgumentException("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action " + s + ".");
        }
    }

    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        this.a.addQueueItem(mediaDescriptionCompat0);
    }

    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        this.a.addQueueItem(mediaDescriptionCompat0, v);
    }

    public void adjustVolume(int v, int v1) {
        this.a.adjustVolume(v, v1);
    }

    public boolean dispatchMediaButtonEvent(KeyEvent keyEvent0) {
        if(keyEvent0 == null) {
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
        return this.a.dispatchMediaButtonEvent(keyEvent0);
    }

    public Bundle getExtras() {
        return this.a.getExtras();
    }

    public long getFlags() {
        return this.a.getFlags();
    }

    public static q getMediaController(Activity activity0) {
        Object object0 = activity0.getWindow().getDecorView().getTag(n.media_controller_compat_view_tag);
        if(object0 instanceof q) {
            return (q)object0;
        }
        MediaController mediaController0 = activity0.getMediaController();
        return mediaController0 == null ? null : new q(activity0, MediaSessionCompat.Token.fromToken(mediaController0.getSessionToken()));
    }

    public Object getMediaController() {
        return this.a.getMediaController();
    }

    public MediaMetadataCompat getMetadata() {
        return this.a.getMetadata();
    }

    public String getPackageName() {
        return this.a.getPackageName();
    }

    public android.support.v4.media.session.n getPlaybackInfo() {
        return this.a.getPlaybackInfo();
    }

    public PlaybackStateCompat getPlaybackState() {
        return this.a.getPlaybackState();
    }

    public List getQueue() {
        return this.a.getQueue();
    }

    public CharSequence getQueueTitle() {
        return this.a.getQueueTitle();
    }

    public int getRatingType() {
        return this.a.getRatingType();
    }

    public int getRepeatMode() {
        return this.a.getRepeatMode();
    }

    public h getSession2Token() {
        return this.b.getSession2Token();
    }

    public PendingIntent getSessionActivity() {
        return this.a.getSessionActivity();
    }

    public Bundle getSessionInfo() {
        return this.a.getSessionInfo();
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.b;
    }

    public int getShuffleMode() {
        return this.a.getShuffleMode();
    }

    public o getTransportControls() {
        return this.a.getTransportControls();
    }

    public boolean isCaptioningEnabled() {
        return this.a.isCaptioningEnabled();
    }

    public boolean isSessionReady() {
        return this.a.isSessionReady();
    }

    public void registerCallback(j j0) {
        this.registerCallback(j0, null);
    }

    public void registerCallback(j j0, Handler handler0) {
        if(j0 == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if(this.c.putIfAbsent(j0, Boolean.TRUE) != null) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if(handler0 == null) {
            handler0 = new Handler();
        }
        j0.b(handler0);
        this.a.registerCallback(j0, handler0);
    }

    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        this.a.removeQueueItem(mediaDescriptionCompat0);
    }

    @Deprecated
    public void removeQueueItemAt(int v) {
        List list0 = this.getQueue();
        if(list0 != null && v >= 0 && v < list0.size()) {
            MediaSessionCompat.QueueItem mediaSessionCompat$QueueItem0 = (MediaSessionCompat.QueueItem)list0.get(v);
            if(mediaSessionCompat$QueueItem0 != null) {
                this.removeQueueItem(mediaSessionCompat$QueueItem0.getDescription());
            }
        }
    }

    public void sendCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        if(TextUtils.isEmpty(s)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        this.a.sendCommand(s, bundle0, resultReceiver0);
    }

    public static void setMediaController(Activity activity0, q q0) {
        activity0.getWindow().getDecorView().setTag(n.media_controller_compat_view_tag, q0);
        activity0.setMediaController((q0 == null ? null : new MediaController(activity0, ((MediaSession.Token)q0.getSessionToken().getToken()))));
    }

    public void setVolumeTo(int v, int v1) {
        this.a.setVolumeTo(v, v1);
    }

    public void unregisterCallback(j j0) {
        if(j0 == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if(this.c.remove(j0) == null) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
            return;
        }
        try {
            this.a.unregisterCallback(j0);
        }
        catch(Throwable throwable0) {
            j0.b(null);
            throw throwable0;
        }
        j0.b(null);
    }
}

