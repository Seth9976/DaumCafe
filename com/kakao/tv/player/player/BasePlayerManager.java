package com.kakao.tv.player.player;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import com.kakao.tv.common.model.DrmInfo;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.player.metadata.IMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import r3.L;
import r3.O;
import r3.b0;
import r3.f0;
import r3.j0;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001D\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H&\u00A2\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\bH&\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\bH&\u00A2\u0006\u0004\b\r\u0010\fJ\u000F\u0010\u000E\u001A\u00020\bH&\u00A2\u0006\u0004\b\u000E\u0010\fJ\u000F\u0010\u000F\u001A\u00020\bH&\u00A2\u0006\u0004\b\u000F\u0010\fJ;\u0010\u0016\u001A\u00020\b2\u0016\b\u0002\u0010\u0012\u001A\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0012\u0010\u0015\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H&\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\bH&\u00A2\u0006\u0004\b\u0018\u0010\fJ\u000F\u0010\u0019\u001A\u00020\bH&\u00A2\u0006\u0004\b\u0019\u0010\fJ\u0019\u0010\u001C\u001A\u00020\b2\b\b\u0002\u0010\u001B\u001A\u00020\u001AH&\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0017\u0010 \u001A\u00020\b2\u0006\u0010\u001F\u001A\u00020\u001EH&\u00A2\u0006\u0004\b \u0010!J\u0017\u0010#\u001A\u00020\b2\u0006\u0010#\u001A\u00020\"H&\u00A2\u0006\u0004\b#\u0010$J\u0019\u0010\'\u001A\u00020\b2\b\u0010&\u001A\u0004\u0018\u00010%H&\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010*\u001A\u00020\b2\u0006\u0010)\u001A\u00020\u0011H&\u00A2\u0006\u0004\b*\u0010+J\u001F\u0010/\u001A\u00020\b2\u0006\u0010-\u001A\u00020,2\u0006\u0010.\u001A\u00020,H&\u00A2\u0006\u0004\b/\u00100R$\u00102\u001A\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b2\u00103\u001A\u0004\b4\u00105\"\u0004\b6\u00107R\u001A\u0010\u0003\u001A\u00020\u00028\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\b\u0003\u00108\u001A\u0004\b9\u0010:R\u001C\u0010@\u001A\u00020;8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001C\u0010D\u001A\u00020\u001E8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\bA\u0010B\"\u0004\bC\u0010!R\u001E\u0010J\u001A\u0004\u0018\u00010E8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010M\u001A\u00020,8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bK\u0010LR\u0014\u0010O\u001A\u00020,8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bN\u0010LR\u0014\u0010Q\u001A\u00020\u001E8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bP\u0010BR\u0014\u0010S\u001A\u00020\u001E8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bR\u0010BR\u0014\u0010U\u001A\u00020\u001E8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bT\u0010BR\u001C\u0010X\u001A\u00020;8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\bV\u0010=\"\u0004\bW\u0010?R\u0014\u0010Y\u001A\u00020\u001A8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\bY\u0010ZR\u0014\u0010[\u001A\u00020\u001A8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b[\u0010ZR\u0014\u0010\\\u001A\u00020\u001A8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\\\u0010ZR\u001C\u0010_\u001A\u00020;8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b]\u0010=\"\u0004\b^\u0010?R\u001C\u0010b\u001A\u00020\u001A8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b`\u0010Z\"\u0004\ba\u0010\u001DR\u001A\u0010g\u001A\b\u0012\u0004\u0012\u00020d0c8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\be\u0010f\u00A8\u0006h"}, d2 = {"Lcom/kakao/tv/player/player/BasePlayerManager;", "Lr3/O;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/kakao/tv/common/model/VideoProfile;", "targetVideoProfile", "Lkotlin/L;", "setTargetVideoProfile", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "soundOff", "()V", "soundOn", "release", "initMediaPlayer", "", "", "headers", "", "Landroid/net/Uri;", "uris", "setDataSource", "(Ljava/util/Map;[Landroid/net/Uri;)V", "start", "rerty", "", "shouldStopLoading", "pause", "(Z)V", "", "position", "seekTo", "(J)V", "Lr3/b0;", "seekParameters", "(Lr3/b0;)V", "Lcom/kakao/tv/player/player/metadata/IMetadata;", "metadata", "setMetaDataCallback", "(Lcom/kakao/tv/player/player/metadata/IMetadata;)V", "languageCode", "setSubtitleLanguage", "(Ljava/lang/String;)V", "", "width", "height", "setPlayerSize", "(II)V", "Lcom/kakao/tv/common/model/DrmInfo;", "drmInfo", "Lcom/kakao/tv/common/model/DrmInfo;", "getDrmInfo", "()Lcom/kakao/tv/common/model/DrmInfo;", "setDrmInfo", "(Lcom/kakao/tv/common/model/DrmInfo;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "getFrameRate", "()F", "setFrameRate", "(F)V", "frameRate", "getRenderedFirstFrameElapsedTime", "()J", "setRenderedFirstFrameElapsedTime", "renderedFirstFrameElapsedTime", "Lr3/f0;", "getPlayer", "()Lr3/f0;", "setPlayer", "(Lr3/f0;)V", "player", "getVideoWidth", "()I", "videoWidth", "getVideoHeight", "videoHeight", "getCurrentPosition", "currentPosition", "getBufferedPosition", "bufferedPosition", "getDuration", "duration", "getSpeed", "setSpeed", "speed", "isPlaying", "()Z", "isLoading", "isCompleted", "getVideoAspectRatio", "setVideoAspectRatio", "videoAspectRatio", "getUseCache", "setUseCache", "useCache", "", "Lcom/kakao/tv/player/player/video/VideoTrack;", "getVideoTrackList", "()Ljava/util/List;", "videoTrackList", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BasePlayerManager implements O {
    private final Context context;
    private DrmInfo drmInfo;

    public BasePlayerManager(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
    }

    public abstract long getBufferedPosition();

    public final Context getContext() {
        return this.context;
    }

    public abstract long getCurrentPosition();

    public final DrmInfo getDrmInfo() {
        return this.drmInfo;
    }

    public abstract long getDuration();

    public abstract float getFrameRate();

    public abstract f0 getPlayer();

    public abstract long getRenderedFirstFrameElapsedTime();

    public abstract float getSpeed();

    public abstract boolean getUseCache();

    public abstract float getVideoAspectRatio();

    public abstract int getVideoHeight();

    public abstract List getVideoTrackList();

    public abstract int getVideoWidth();

    public abstract void initMediaPlayer();

    public abstract boolean isCompleted();

    public abstract boolean isLoading();

    public abstract boolean isPlaying();

    @Override  // r3.O
    public void onIsPlayingChanged(boolean z) {
        O.super.onIsPlayingChanged(z);
    }

    @Override  // r3.O
    public void onLoadingChanged(boolean z) {
        O.super.onLoadingChanged(z);
    }

    @Override  // r3.O
    public void onPlaybackParametersChanged(L l0) {
        O.super.onPlaybackParametersChanged(l0);
    }

    @Override  // r3.O
    public void onPlaybackSuppressionReasonChanged(int v) {
        O.super.onPlaybackSuppressionReasonChanged(v);
    }

    @Override  // r3.O
    public void onPlayerError(ExoPlaybackException exoPlaybackException0) {
        O.super.onPlayerError(exoPlaybackException0);
    }

    @Override  // r3.O
    public void onPlayerStateChanged(boolean z, int v) {
        O.super.onPlayerStateChanged(z, v);
    }

    @Override  // r3.O
    public void onPositionDiscontinuity(int v) {
        O.super.onPositionDiscontinuity(v);
    }

    @Override  // r3.O
    public void onRepeatModeChanged(int v) {
        O.super.onRepeatModeChanged(v);
    }

    @Override  // r3.O
    public void onSeekProcessed() {
        O.super.onSeekProcessed();
    }

    @Override  // r3.O
    public void onShuffleModeEnabledChanged(boolean z) {
        O.super.onShuffleModeEnabledChanged(z);
    }

    @Override  // r3.O
    public void onTimelineChanged(j0 j00, int v) {
        O.super.onTimelineChanged(j00, v);
    }

    @Override  // r3.O
    @Deprecated
    public void onTimelineChanged(j0 j00, Object object0, int v) {
        O.super.onTimelineChanged(j00, object0, v);
    }

    @Override  // r3.O
    public void onTracksChanged(TrackGroupArray trackGroupArray0, t t0) {
        O.super.onTracksChanged(trackGroupArray0, t0);
    }

    public abstract void pause(boolean arg1);

    public static void pause$default(BasePlayerManager basePlayerManager0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if((v & 1) != 0) {
            z = false;
        }
        basePlayerManager0.pause(z);
    }

    public abstract void release();

    public abstract void rerty();

    public abstract void seekParameters(b0 arg1);

    public abstract void seekTo(long arg1);

    public abstract void setDataSource(Map arg1, Uri[] arg2);

    public static void setDataSource$default(BasePlayerManager basePlayerManager0, Map map0, Uri[] arr_uri, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDataSource");
        }
        if((v & 1) != 0) {
            map0 = null;
        }
        basePlayerManager0.setDataSource(map0, arr_uri);
    }

    public final void setDrmInfo(DrmInfo drmInfo0) {
        this.drmInfo = drmInfo0;
    }

    public abstract void setFrameRate(float arg1);

    public abstract void setMetaDataCallback(IMetadata arg1);

    public abstract void setPlayer(f0 arg1);

    public abstract void setPlayerSize(int arg1, int arg2);

    public abstract void setRenderedFirstFrameElapsedTime(long arg1);

    public abstract void setSpeed(float arg1);

    public abstract void setSubtitleLanguage(String arg1);

    public abstract void setTargetVideoProfile(VideoProfile arg1);

    public abstract void setUseCache(boolean arg1);

    public abstract void setVideoAspectRatio(float arg1);

    public abstract void soundOff();

    public abstract void soundOn();

    public abstract void start();
}

