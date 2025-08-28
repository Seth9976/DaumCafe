package com.kakao.tv.player.common.delegate;

import Q3.N;
import Q3.O;
import android.content.Context;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import com.kakao.tv.common.model.qoe.QoeEvent;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.utils.NetworkUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r3.L;
import s3.d;
import s3.e;
import t3.f;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u000F\b\u0000\u0018\u0000 M2\u00020\u0001:\u0001MB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001A\u00020\u00072\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000F\u0010\rJ\u0017\u0010\u0010\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u0012\u0010\rJ\u000F\u0010\u0013\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0019\u001A\u00020\u00072\u0006\u0010\u0015\u001A\u00020\u00042\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\r\u0010\u001B\u001A\u00020\u0007\u00A2\u0006\u0004\b\u001B\u0010\u0003J\u0015\u0010\u001D\u001A\u00020\u00072\u0006\u0010\u001C\u001A\u00020\u0000\u00A2\u0006\u0004\b\u001D\u0010\u001EJ1\u0010\u001D\u001A\u00020\u00072\b\u0010\u001F\u001A\u0004\u0018\u00010\u00042\b\u0010\u0018\u001A\u0004\u0018\u00010\u00042\u000E\u0010\"\u001A\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u00A2\u0006\u0004\b\u001D\u0010#J\u0017\u0010$\u001A\u00020\u00072\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b$\u0010%J\r\u0010&\u001A\u00020\u0007\u00A2\u0006\u0004\b&\u0010\u0003J\r\u0010\'\u001A\u00020\u0007\u00A2\u0006\u0004\b\'\u0010\u0003J\r\u0010(\u001A\u00020\u0007\u00A2\u0006\u0004\b(\u0010\u0003J\'\u0010/\u001A\u00020\u00072\u0006\u0010*\u001A\u00020)2\u0006\u0010,\u001A\u00020+2\u0006\u0010.\u001A\u00020-H\u0016\u00A2\u0006\u0004\b/\u00100J/\u00104\u001A\u00020\u00072\u0006\u0010*\u001A\u00020)2\u0006\u00101\u001A\u00020-2\u0006\u00102\u001A\u00020\n2\u0006\u00103\u001A\u00020\nH\u0016\u00A2\u0006\u0004\b4\u00105J\'\u00108\u001A\u00020\u00072\u0006\u0010*\u001A\u00020)2\u0006\u00106\u001A\u00020-2\u0006\u00107\u001A\u00020\nH\u0016\u00A2\u0006\u0004\b8\u00109J\u001F\u0010<\u001A\u00020\u00072\u0006\u0010*\u001A\u00020)2\u0006\u0010;\u001A\u00020:H\u0016\u00A2\u0006\u0004\b<\u0010=R&\u0010@\u001A\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0?0>8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010E\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bE\u0010CR\u0018\u0010\u0018\u001A\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0018\u0010FR\u0018\u0010\u001F\u001A\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010FR\u0016\u0010G\u001A\u00020+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001A\u00020+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bI\u0010HR\u0016\u0010J\u001A\u00020-8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001A\u00020+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bL\u0010H\u00A8\u0006N"}, d2 = {"Lcom/kakao/tv/player/common/delegate/QoeTrackingDelegate;", "Ls3/e;", "<init>", "()V", "", "newResolution", "oldResolution", "Lkotlin/L;", "checkResolutionChange", "(Ljava/lang/String;Ljava/lang/String;)V", "", "endTimeMs", "checkSeek", "(J)V", "timeMs", "onBufferingStart", "onBufferingEnd", "checkInitialDelay", "checkReBufferingEnd", "getConnectionType", "()Ljava/lang/String;", "event", "numeric1", "literal1", "resolution", "track", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clear", "other", "setData", "(Lcom/kakao/tv/player/common/delegate/QoeTrackingDelegate;)V", "url", "", "Lcom/kakao/tv/common/model/qoe/QoeEvent;", "qoeEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "onChangeVideoProfileByUser", "(Ljava/lang/String;)V", "onStartSeekByUser", "onStartAdVideo", "onEndAdVideo", "Ls3/d;", "eventTime", "", "playWhenReady", "", "playbackState", "onPlayerStateChanged", "(Ls3/d;ZI)V", "totalLoadTimeMs", "totalBytesLoaded", "bitrateEstimate", "onBandwidthEstimate", "(Ls3/d;IJJ)V", "droppedFrames", "elapsedMs", "onDroppedVideoFrames", "(Ls3/d;IJ)V", "Lcom/google/android/exoplayer2/ExoPlaybackException;", "error", "onPlayerError", "(Ls3/d;Lcom/google/android/exoplayer2/ExoPlaybackException;)V", "", "", "events", "Ljava/util/Map;", "initialLoadStartTime", "J", "seekStartTime", "reBufferStartTime", "Ljava/lang/String;", "isPrepared", "Z", "isSeekByUser", "lastPlaybackState", "I", "isAdPlaying", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class QoeTrackingDelegate implements e {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/common/delegate/QoeTrackingDelegate$Companion;", "", "()V", "EVENT_BANDWIDTH", "", "EVENT_FRAME_DROP", "EVENT_INITIAL_DELAY", "EVENT_PLAYBACK_FAIL", "EVENT_REBUFFERING", "EVENT_RESOLUTION_CHANGE", "EVENT_SEEK", "TAG", "VALUE_INITIAL", "VALUE_MIDDLE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String EVENT_BANDWIDTH = "bandwidth";
    private static final String EVENT_FRAME_DROP = "frame_drop";
    private static final String EVENT_INITIAL_DELAY = "initial_delay";
    private static final String EVENT_PLAYBACK_FAIL = "playback_fail";
    private static final String EVENT_REBUFFERING = "rebuffering";
    private static final String EVENT_RESOLUTION_CHANGE = "resolution_change";
    private static final String EVENT_SEEK = "seek";
    private static final String TAG = "QOETrackingDelegate";
    private static final String VALUE_INITIAL = "initial";
    private static final String VALUE_MIDDLE = "middle";
    private final Map events;
    private long initialLoadStartTime;
    private boolean isAdPlaying;
    private boolean isPrepared;
    private boolean isSeekByUser;
    private int lastPlaybackState;
    private long reBufferStartTime;
    private String resolution;
    private long seekStartTime;
    private String url;

    static {
        QoeTrackingDelegate.Companion = new Companion(null);
    }

    public QoeTrackingDelegate() {
        super();
        this.events = new HashMap();
        this.lastPlaybackState = 1;
    }

    private final void checkInitialDelay(long v) {
        if(!this.isAdPlaying && this.events.containsKey("initial_delay")) {
            QoeTrackingDelegate.track$default(this, "initial_delay", String.valueOf(v - this.initialLoadStartTime), null, null, 12, null);
        }
    }

    private final void checkReBufferingEnd(long v) {
        if(!this.isAdPlaying && this.events.containsKey("rebuffering")) {
            QoeTrackingDelegate.track$default(this, "rebuffering", String.valueOf(v - this.reBufferStartTime), null, null, 12, null);
        }
    }

    private final void checkResolutionChange(String s, String s1) {
        if(!this.events.containsKey("resolution_change")) {
            return;
        }
        QoeTrackingDelegate.track$default(this, "resolution_change", null, s1, s, 2, null);
    }

    private final void checkSeek(long v) {
        if(!this.isAdPlaying && this.isSeekByUser && this.events.containsKey("seek")) {
            QoeTrackingDelegate.track$default(this, "seek", String.valueOf(v - this.seekStartTime), null, null, 12, null);
        }
    }

    public final void clear() {
        this.url = null;
        this.resolution = null;
        this.isPrepared = false;
        this.isSeekByUser = false;
        this.isAdPlaying = false;
        this.initialLoadStartTime = 0L;
        this.seekStartTime = 0L;
        this.reBufferStartTime = 0L;
        this.lastPlaybackState = 1;
        this.events.clear();
    }

    private final String getConnectionType() {
        Context context0 = KakaoTVSDK.getApplicationContext();
        switch(QoeTrackingDelegate.WhenMappings.$EnumSwitchMapping$0[NetworkUtils.Companion.getNetworkStatus(context0).ordinal()]) {
            case 1: {
                return "wifi";
            }
            case 2: {
                return "wwan";
            }
            default: {
                return "none";
            }
        }
    }

    @Override  // s3.e
    public void onAudioAttributesChanged(d d0, f f0) {
        e.super.onAudioAttributesChanged(d0, f0);
    }

    @Override  // s3.e
    public void onAudioSessionId(d d0, int v) {
        e.super.onAudioSessionId(d0, v);
    }

    @Override  // s3.e
    public void onAudioUnderrun(d d0, int v, long v1, long v2) {
        e.super.onAudioUnderrun(d0, v, v1, v2);
    }

    @Override  // s3.e
    public void onBandwidthEstimate(d d0, int v, long v1, long v2) {
        A.checkNotNullParameter(d0, "eventTime");
    }

    private final void onBufferingEnd(long v) {
        if(!this.isAdPlaying && !this.isSeekByUser) {
            if(this.isPrepared) {
                this.checkReBufferingEnd(v);
                this.reBufferStartTime = 0L;
                return;
            }
            this.isPrepared = true;
            this.checkInitialDelay(v);
            this.initialLoadStartTime = 0L;
        }
    }

    private final void onBufferingStart(long v) {
        if(!this.isAdPlaying && !this.isSeekByUser) {
            if(this.isPrepared) {
                this.reBufferStartTime = v;
                return;
            }
            this.initialLoadStartTime = v;
        }
    }

    public final void onChangeVideoProfileByUser(String s) {
        this.checkResolutionChange(s, this.resolution);
        this.resolution = s;
    }

    @Override  // s3.e
    public void onDecoderDisabled(d d0, int v, v3.d d1) {
        e.super.onDecoderDisabled(d0, v, d1);
    }

    @Override  // s3.e
    public void onDecoderEnabled(d d0, int v, v3.d d1) {
        e.super.onDecoderEnabled(d0, v, d1);
    }

    @Override  // s3.e
    public void onDecoderInitialized(d d0, int v, String s, long v1) {
        e.super.onDecoderInitialized(d0, v, s, v1);
    }

    @Override  // s3.e
    public void onDecoderInputFormatChanged(d d0, int v, Format format0) {
        e.super.onDecoderInputFormatChanged(d0, v, format0);
    }

    @Override  // s3.e
    public void onDownstreamFormatChanged(d d0, O o0) {
        e.super.onDownstreamFormatChanged(d0, o0);
    }

    @Override  // s3.e
    public void onDrmKeysLoaded(d d0) {
        e.super.onDrmKeysLoaded(d0);
    }

    @Override  // s3.e
    public void onDrmKeysRemoved(d d0) {
        e.super.onDrmKeysRemoved(d0);
    }

    @Override  // s3.e
    public void onDrmKeysRestored(d d0) {
        e.super.onDrmKeysRestored(d0);
    }

    @Override  // s3.e
    public void onDrmSessionAcquired(d d0) {
        e.super.onDrmSessionAcquired(d0);
    }

    @Override  // s3.e
    public void onDrmSessionManagerError(d d0, Exception exception0) {
        e.super.onDrmSessionManagerError(d0, exception0);
    }

    @Override  // s3.e
    public void onDrmSessionReleased(d d0) {
        e.super.onDrmSessionReleased(d0);
    }

    @Override  // s3.e
    public void onDroppedVideoFrames(d d0, int v, long v1) {
        A.checkNotNullParameter(d0, "eventTime");
        if(!this.isAdPlaying && this.events.containsKey("frame_drop") && v != 0) {
            QoeTrackingDelegate.track$default(this, "frame_drop", String.valueOf(v), null, null, 12, null);
        }
    }

    public final void onEndAdVideo() {
        this.isAdPlaying = false;
    }

    @Override  // s3.e
    public void onIsPlayingChanged(d d0, boolean z) {
        e.super.onIsPlayingChanged(d0, z);
    }

    @Override  // s3.e
    public void onLoadCanceled(d d0, N n0, O o0) {
        e.super.onLoadCanceled(d0, n0, o0);
    }

    @Override  // s3.e
    public void onLoadCompleted(d d0, N n0, O o0) {
        e.super.onLoadCompleted(d0, n0, o0);
    }

    @Override  // s3.e
    public void onLoadError(d d0, N n0, O o0, IOException iOException0, boolean z) {
        e.super.onLoadError(d0, n0, o0, iOException0, z);
    }

    @Override  // s3.e
    public void onLoadStarted(d d0, N n0, O o0) {
        e.super.onLoadStarted(d0, n0, o0);
    }

    @Override  // s3.e
    public void onLoadingChanged(d d0, boolean z) {
        e.super.onLoadingChanged(d0, z);
    }

    @Override  // s3.e
    public void onMediaPeriodCreated(d d0) {
        e.super.onMediaPeriodCreated(d0);
    }

    @Override  // s3.e
    public void onMediaPeriodReleased(d d0) {
        e.super.onMediaPeriodReleased(d0);
    }

    @Override  // s3.e
    public void onMetadata(d d0, com.google.android.exoplayer2.metadata.Metadata metadata0) {
        e.super.onMetadata(d0, metadata0);
    }

    @Override  // s3.e
    public void onPlaybackParametersChanged(d d0, L l0) {
        e.super.onPlaybackParametersChanged(d0, l0);
    }

    @Override  // s3.e
    public void onPlaybackSuppressionReasonChanged(d d0, int v) {
        e.super.onPlaybackSuppressionReasonChanged(d0, v);
    }

    @Override  // s3.e
    public void onPlayerError(d d0, ExoPlaybackException exoPlaybackException0) {
        A.checkNotNullParameter(d0, "eventTime");
        A.checkNotNullParameter(exoPlaybackException0, "error");
        if(!this.isAdPlaying && this.events.containsKey("playback_fail")) {
            QoeTrackingDelegate.track$default(this, "playback_fail", null, (this.isPrepared ? "middle" : "initial"), null, 10, null);
        }
    }

    @Override  // s3.e
    public void onPlayerStateChanged(d d0, boolean z, int v) {
        A.checkNotNullParameter(d0, "eventTime");
        if(this.lastPlaybackState == v) {
            return;
        }
        this.lastPlaybackState = v;
        switch(v) {
            case 2: {
                this.onBufferingStart(d0.realtimeMs);
                return;
            }
            case 3: {
                this.onBufferingEnd(d0.realtimeMs);
                if(this.isSeekByUser) {
                    this.checkSeek(System.currentTimeMillis());
                    this.isSeekByUser = false;
                    this.seekStartTime = 0L;
                }
            }
        }
    }

    @Override  // s3.e
    public void onPositionDiscontinuity(d d0, int v) {
        e.super.onPositionDiscontinuity(d0, v);
    }

    @Override  // s3.e
    public void onReadingStarted(d d0) {
        e.super.onReadingStarted(d0);
    }

    @Override  // s3.e
    public void onRenderedFirstFrame(d d0, Surface surface0) {
        e.super.onRenderedFirstFrame(d0, surface0);
    }

    @Override  // s3.e
    public void onRepeatModeChanged(d d0, int v) {
        e.super.onRepeatModeChanged(d0, v);
    }

    @Override  // s3.e
    public void onSeekProcessed(d d0) {
        e.super.onSeekProcessed(d0);
    }

    @Override  // s3.e
    public void onSeekStarted(d d0) {
        e.super.onSeekStarted(d0);
    }

    @Override  // s3.e
    public void onShuffleModeChanged(d d0, boolean z) {
        e.super.onShuffleModeChanged(d0, z);
    }

    public final void onStartAdVideo() {
        this.isAdPlaying = true;
        this.isSeekByUser = false;
    }

    public final void onStartSeekByUser() {
        this.isSeekByUser = true;
        this.seekStartTime = System.currentTimeMillis();
    }

    @Override  // s3.e
    public void onSurfaceSizeChanged(d d0, int v, int v1) {
        e.super.onSurfaceSizeChanged(d0, v, v1);
    }

    @Override  // s3.e
    public void onTimelineChanged(d d0, int v) {
        e.super.onTimelineChanged(d0, v);
    }

    @Override  // s3.e
    public void onTracksChanged(d d0, TrackGroupArray trackGroupArray0, t t0) {
        e.super.onTracksChanged(d0, trackGroupArray0, t0);
    }

    @Override  // s3.e
    public void onUpstreamDiscarded(d d0, O o0) {
        e.super.onUpstreamDiscarded(d0, o0);
    }

    @Override  // s3.e
    public void onVideoSizeChanged(d d0, int v, int v1, int v2, float f) {
        e.super.onVideoSizeChanged(d0, v, v1, v2, f);
    }

    @Override  // s3.e
    public void onVolumeChanged(d d0, float f) {
        e.super.onVolumeChanged(d0, f);
    }

    public final void setData(QoeTrackingDelegate qoeTrackingDelegate0) {
        A.checkNotNullParameter(qoeTrackingDelegate0, "other");
        this.clear();
        this.url = qoeTrackingDelegate0.url;
        this.resolution = qoeTrackingDelegate0.resolution;
        this.events.putAll(qoeTrackingDelegate0.events);
    }

    public final void setData(String s, String s1, List list0) {
        this.clear();
        this.url = s;
        this.resolution = s1;
        if(list0 != null) {
            for(Object object0: list0) {
                QoeEvent qoeEvent0 = (QoeEvent)object0;
                String s2 = qoeEvent0.getName();
                if(s2 != null && s2.length() != 0) {
                    String s3 = qoeEvent0.getName();
                    A.checkNotNull(s3);
                    List list1 = (List)this.events.get(s3);
                    if(list1 == null) {
                        list1 = new ArrayList();
                    }
                    list1.add(qoeEvent0);
                    String s4 = qoeEvent0.getName();
                    A.checkNotNull(s4);
                    this.events.put(s4, list1);
                }
            }
        }
    }

    private final void track(String s, String s1, String s2, String s3) {
        String s4 = this.url;
        if(s4 != null && s4.length() != 0) {
            QOE trackingEvent$QOE0 = new QOE(s4, s, s1, s2, s3);
            Tracker.INSTANCE.send(trackingEvent$QOE0);
        }
    }

    public static void track$default(QoeTrackingDelegate qoeTrackingDelegate0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        if((v & 8) != 0) {
            s3 = null;
        }
        qoeTrackingDelegate0.track(s, s1, s2, s3);
    }
}

