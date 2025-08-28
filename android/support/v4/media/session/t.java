package android.support.v4.media.session;

import J1.b;
import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession.Callback;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.util.Log;
import s0.w;

public final class t extends MediaSession.Callback {
    public final u a;

    public t(u u0) {
        this.a = u0;
        super();
    }

    public final x a() {
        x x0;
        Object object0 = this.a.a;
        __monitor_enter(object0);
        try {
            x0 = (x)this.a.c.get();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        u u0 = x0.getCallback();
        return this.a == u0 ? x0 : null;
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        try {
            if(s.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                Bundle bundle1 = new Bundle();
                MediaSessionCompat.Token mediaSessionCompat$Token0 = x0.getSessionToken();
                f f0 = mediaSessionCompat$Token0.getExtraBinder();
                w.putBinder(bundle1, "android.support.v4.media.session.EXTRA_BINDER", (f0 == null ? null : f0.asBinder()));
                b.putVersionedParcelable(bundle1, "android.support.v4.media.session.SESSION_TOKEN2", mediaSessionCompat$Token0.getSession2Token());
                resultReceiver0.send(0, bundle1);
            }
            else {
                u u0 = this.a;
                if(s.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                    u0.onAddQueueItem(((MediaDescriptionCompat)bundle0.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION")));
                }
                else if(s.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                    u0.onAddQueueItem(((MediaDescriptionCompat)bundle0.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION")), bundle0.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
                else if(s.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                    u0.onRemoveQueueItem(((MediaDescriptionCompat)bundle0.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION")));
                }
                else if(!s.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                    u0.onCommand(s, bundle0, resultReceiver0);
                }
                else if(x0.h != null) {
                    int v = bundle0.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    MediaSessionCompat.QueueItem mediaSessionCompat$QueueItem0 = v < 0 || v >= x0.h.size() ? null : ((MediaSessionCompat.QueueItem)x0.h.get(v));
                    if(mediaSessionCompat$QueueItem0 != null) {
                        u0.onRemoveQueueItem(mediaSessionCompat$QueueItem0.getDescription());
                    }
                }
            }
        }
        catch(BadParcelableException unused_ex) {
            Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onCustomAction(String s, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        try {
            u u0 = this.a;
            if(s.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                Uri uri1 = (Uri)bundle0.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                Bundle bundle5 = bundle0.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                E.ensureClassLoader(bundle5);
                u0.onPlayFromUri(uri1, bundle5);
            }
            else if(s.equals("android.support.v4.media.session.action.PREPARE")) {
                u0.onPrepare();
            }
            else if(s.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                String s2 = bundle0.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                Bundle bundle4 = bundle0.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                E.ensureClassLoader(bundle4);
                u0.onPrepareFromMediaId(s2, bundle4);
            }
            else if(s.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                String s1 = bundle0.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                Bundle bundle3 = bundle0.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                E.ensureClassLoader(bundle3);
                u0.onPrepareFromSearch(s1, bundle3);
            }
            else if(s.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                Uri uri0 = (Uri)bundle0.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                Bundle bundle2 = bundle0.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                E.ensureClassLoader(bundle2);
                u0.onPrepareFromUri(uri0, bundle2);
            }
            else if(s.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                u0.onSetCaptioningEnabled(bundle0.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
            }
            else if(s.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                u0.onSetRepeatMode(bundle0.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
            }
            else if(s.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                u0.onSetShuffleMode(bundle0.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
            }
            else if(s.equals("android.support.v4.media.session.action.SET_RATING")) {
                RatingCompat ratingCompat0 = (RatingCompat)bundle0.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                Bundle bundle1 = bundle0.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                E.ensureClassLoader(bundle1);
                u0.onSetRating(ratingCompat0, bundle1);
            }
            else if(s.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                u0.onSetPlaybackSpeed(bundle0.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
            }
            else {
                u0.onCustomAction(s, bundle0);
            }
        }
        catch(BadParcelableException unused_ex) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
        }
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onFastForward() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onFastForward();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public boolean onMediaButtonEvent(Intent intent0) {
        x x0 = this.a();
        if(x0 == null) {
            return false;
        }
        x0.setCurrentControllerInfo(null);
        return super.onMediaButtonEvent(intent0);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPause() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onPause();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPlay() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onPlay();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPlayFromMediaId(String s, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPlayFromMediaId(s, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPlayFromSearch(String s, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPlayFromSearch(s, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPlayFromUri(Uri uri0, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPlayFromUri(uri0, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPrepare() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onPrepare();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPrepareFromMediaId(String s, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPrepareFromMediaId(s, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPrepareFromSearch(String s, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPrepareFromSearch(s, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onPrepareFromUri(Uri uri0, Bundle bundle0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        E.ensureClassLoader(bundle0);
        this.a.onPrepareFromUri(uri0, bundle0);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onRewind() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onRewind();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSeekTo(long v) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onSeekTo(v);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSetPlaybackSpeed(float f) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onSetPlaybackSpeed(f);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSetRating(Rating rating0) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        RatingCompat ratingCompat0 = RatingCompat.fromRating(rating0);
        this.a.onSetRating(ratingCompat0);
        x0.setCurrentControllerInfo(null);
    }

    public void onSetRating(Rating rating0, Bundle bundle0) {
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSkipToNext() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onSkipToNext();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSkipToPrevious() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onSkipToPrevious();
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onSkipToQueueItem(long v) {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onSkipToQueueItem(v);
        x0.setCurrentControllerInfo(null);
    }

    @Override  // android.media.session.MediaSession$Callback
    public void onStop() {
        x x0 = this.a();
        if(x0 == null) {
            return;
        }
        this.a.onStop();
        x0.setCurrentControllerInfo(null);
    }
}

