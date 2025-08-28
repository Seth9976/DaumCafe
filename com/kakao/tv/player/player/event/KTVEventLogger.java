package com.kakao.tv.player.player.event;

import Q3.N;
import Q3.O;
import android.os.SystemClock;
import android.view.Surface;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.o;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import com.kakao.tv.player.develop.ExternalAdaptiveManager;
import j4.Y;
import j4.v;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import r3.L;
import r3.h0;
import r3.i0;
import s3.d;
import s3.e;
import t3.f;

public class KTVEventLogger implements e {
    private static final String DEFAULT_TAG = "KTVEventLogger";
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final NumberFormat TIME_FORMAT;
    private final h0 period;
    private final long startTimeMs;
    private final String tag;
    private final p trackSelector;
    private final i0 window;

    static {
        NumberFormat numberFormat0 = NumberFormat.getInstance(Locale.US);
        KTVEventLogger.TIME_FORMAT = numberFormat0;
        numberFormat0.setMinimumFractionDigits(2);
        numberFormat0.setMaximumFractionDigits(2);
        numberFormat0.setGroupingUsed(false);
    }

    public KTVEventLogger(p p0) {
        this(p0, "KTVEventLogger");
    }

    public KTVEventLogger(p p0, String s) {
        super();
        this.trackSelector = p0;
        this.tag = s;
        this.window = new i0();
        this.period = new h0();
        this.startTimeMs = SystemClock.elapsedRealtime();
    }

    private static String getAdaptiveSupportString(int v, int v1) {
        if(v < 2) {
            return "N/A";
        }
        switch(v1) {
            case 0: {
                return "NO";
            }
            case 8: {
                return "YES_NOT_SEAMLESS";
            }
            case 16: {
                return "YES";
            }
            default: {
                return "?";
            }
        }
    }

    private static String getDiscontinuityReasonString(int v) {
        switch(v) {
            case 0: {
                return "PERIOD_TRANSITION";
            }
            case 1: {
                return "SEEK";
            }
            case 2: {
                return "SEEK_ADJUSTMENT";
            }
            case 3: {
                return "AD_INSERTION";
            }
            case 4: {
                return "INTERNAL";
            }
            default: {
                return "?";
            }
        }
    }

    private String getEventString(d d0, String s) {
        return j0.r(B.e.x(s, " ["), this.getEventTimeString(d0), "]");
    }

    private String getEventString(d d0, String s, String s1) {
        return a.t(B.e.x(s, " ["), this.getEventTimeString(d0), ", ", s1, "]");
    }

    private String getEventTimeString(d d0) {
        String s = "window=" + d0.windowIndex;
        if(d0.mediaPeriodId != null) {
            StringBuilder stringBuilder0 = B.e.x(s, ", period=");
            stringBuilder0.append(d0.timeline.getIndexOfPeriod(d0.mediaPeriodId.periodUid));
            s = stringBuilder0.toString();
            if(d0.mediaPeriodId.isAd()) {
                StringBuilder stringBuilder1 = B.e.x(s, ", adGroup=");
                stringBuilder1.append(d0.mediaPeriodId.adGroupIndex);
                StringBuilder stringBuilder2 = B.e.x(stringBuilder1.toString(), ", ad=");
                stringBuilder2.append(d0.mediaPeriodId.adIndexInAdGroup);
                s = stringBuilder2.toString();
            }
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(KTVEventLogger.getTimeString(d0.realtimeMs - this.startTimeMs));
        stringBuilder3.append(", ");
        return a.s(stringBuilder3, KTVEventLogger.getTimeString(d0.currentPlaybackPositionMs), ", ", s);
    }

    private static String getFormatSupportString(int v) [...] // Inlined contents

    private static String getRepeatModeString(int v) {
        switch(v) {
            case 0: {
                return "OFF";
            }
            case 1: {
                return "ONE";
            }
            case 2: {
                return "ALL";
            }
            default: {
                return "?";
            }
        }
    }

    private static String getStateString(int v) {
        switch(v) {
            case 1: {
                return "IDLE";
            }
            case 2: {
                return "BUFFERING";
            }
            case 3: {
                return "READY";
            }
            case 4: {
                return "ENDED";
            }
            default: {
                return "?";
            }
        }
    }

    private static String getTimeString(long v) {
        return v == 0x8000000000000001L ? "?" : KTVEventLogger.TIME_FORMAT.format(((double)(((float)v) / 1000.0f)));
    }

    private static String getTimelineChangeReasonString(int v) {
        switch(v) {
            case 0: {
                return "PREPARED";
            }
            case 1: {
                return "RESET";
            }
            case 2: {
                return "DYNAMIC";
            }
            default: {
                return "?";
            }
        }
    }

    private static String getTrackStatusString(s s0, TrackGroup trackGroup0, int v) {
        return s0 == null || s0.getTrackGroup() != trackGroup0 || s0.indexOf(v) == -1 ? KTVEventLogger.getTrackStatusString(false) : KTVEventLogger.getTrackStatusString(true);
    }

    // 去混淆评级： 低(20)
    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private static String getTrackTypeString(int v) {
        switch(v) {
            case 0: {
                return "default";
            }
            case 1: {
                return "audio";
            }
            case 2: {
                return "video";
            }
            case 3: {
                return "text";
            }
            case 4: {
                return "metadata";
            }
            case 5: {
                return "camera motion";
            }
            case 6: {
                return "none";
            }
            default: {
                return v < 10000 ? "?" : "custom (" + v + ")";
            }
        }
    }

    private void logd(d d0, String s) {
        this.logd(this.getEventString(d0, s));
    }

    private void logd(d d0, String s, String s1) {
        this.logd(this.getEventString(d0, s, s1));
    }

    public void logd(String s) {
        v.d(this.tag, s);
    }

    private void loge(d d0, String s, String s1, Throwable throwable0) {
        this.loge(this.getEventString(d0, s, s1), throwable0);
    }

    private void loge(d d0, String s, Throwable throwable0) {
        this.loge(this.getEventString(d0, s), throwable0);
    }

    public void loge(String s, Throwable throwable0) {
        v.e(this.tag, s, throwable0);
    }

    @Override  // s3.e
    public void onAudioAttributesChanged(d d0, f f0) {
        e.super.onAudioAttributesChanged(d0, f0);
    }

    @Override  // s3.e
    public void onAudioSessionId(d d0, int v) {
        this.logd(d0, "audioSessionId", Integer.toString(v));
    }

    @Override  // s3.e
    public void onAudioUnderrun(d d0, int v, long v1, long v2) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(v);
        stringBuilder0.append(", ");
        stringBuilder0.append(v1);
        stringBuilder0.append(", ");
        this.loge(d0, "audioTrackUnderrun", B.e.n(v2, "]", stringBuilder0), null);
    }

    @Override  // s3.e
    public void onBandwidthEstimate(d d0, int v, long v1, long v2) {
    }

    @Override  // s3.e
    public void onDecoderDisabled(d d0, int v, v3.d d1) {
        this.logd(d0, "decoderDisabled", KTVEventLogger.getTrackTypeString(v));
    }

    @Override  // s3.e
    public void onDecoderEnabled(d d0, int v, v3.d d1) {
        this.logd(d0, "decoderEnabled", KTVEventLogger.getTrackTypeString(v));
    }

    @Override  // s3.e
    public void onDecoderInitialized(d d0, int v, String s, long v1) {
        this.logd(d0, "decoderInitialized", a.s(new StringBuilder(), KTVEventLogger.getTrackTypeString(v), ", ", s));
    }

    @Override  // s3.e
    public void onDecoderInputFormatChanged(d d0, int v, Format format0) {
        switch(v) {
            case 1: {
                ExternalAdaptiveManager.send(1, format0);
                break;
            }
            case 2: {
                ExternalAdaptiveManager.send(0, format0);
            }
        }
        this.logd(d0, "decoderInputFormatChanged", KTVEventLogger.getTrackTypeString(v) + ", " + Format.toLogString(format0));
    }

    @Override  // s3.e
    public void onDownstreamFormatChanged(d d0, O o0) {
        this.logd(d0, "downstreamFormatChanged", Format.toLogString(o0.trackFormat));
    }

    @Override  // s3.e
    public void onDrmKeysLoaded(d d0) {
        this.logd(d0, "drmKeysLoaded");
    }

    @Override  // s3.e
    public void onDrmKeysRemoved(d d0) {
        this.logd(d0, "drmKeysRemoved");
    }

    @Override  // s3.e
    public void onDrmKeysRestored(d d0) {
        this.logd(d0, "drmKeysRestored");
    }

    @Override  // s3.e
    public void onDrmSessionAcquired(d d0) {
        this.logd(d0, "drmSessionAcquired");
    }

    @Override  // s3.e
    public void onDrmSessionManagerError(d d0, Exception exception0) {
        this.printInternalError(d0, "drmSessionManagerError", exception0);
    }

    @Override  // s3.e
    public void onDrmSessionReleased(d d0) {
        this.logd(d0, "drmSessionReleased");
    }

    @Override  // s3.e
    public void onDroppedVideoFrames(d d0, int v, long v1) {
        this.logd(d0, "droppedFrames", Integer.toString(v));
    }

    @Override  // s3.e
    public void onIsPlayingChanged(d d0, boolean z) {
        e.super.onIsPlayingChanged(d0, z);
    }

    @Override  // s3.e
    public void onLoadCanceled(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadCompleted(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadError(d d0, N n0, O o0, IOException iOException0, boolean z) {
        this.printInternalError(d0, "loadError", iOException0);
    }

    @Override  // s3.e
    public void onLoadStarted(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadingChanged(d d0, boolean z) {
        this.logd(d0, "loading", Boolean.toString(z));
    }

    @Override  // s3.e
    public void onMediaPeriodCreated(d d0) {
        this.logd(d0, "mediaPeriodCreated");
    }

    @Override  // s3.e
    public void onMediaPeriodReleased(d d0) {
        this.logd(d0, "mediaPeriodReleased");
    }

    @Override  // s3.e
    public void onMetadata(d d0, Metadata metadata0) {
        this.logd("metadata [" + this.getEventTimeString(d0) + ", ");
        this.printMetadata(metadata0, "  ");
        this.logd("]");
    }

    @Override  // s3.e
    public void onPlaybackParametersChanged(d d0, L l0) {
        this.logd(d0, "playbackParameters", Y.formatInvariant("speed=%.2f, pitch=%.2f, skipSilence=%s", new Object[]{l0.speed, l0.pitch, Boolean.valueOf(l0.skipSilence)}));
    }

    @Override  // s3.e
    public void onPlaybackSuppressionReasonChanged(d d0, int v) {
        e.super.onPlaybackSuppressionReasonChanged(d0, v);
    }

    @Override  // s3.e
    public void onPlayerError(d d0, ExoPlaybackException exoPlaybackException0) {
        this.loge(d0, "playerFailed", exoPlaybackException0);
    }

    @Override  // s3.e
    public void onPlayerStateChanged(d d0, boolean z, int v) {
        this.logd(d0, "state", z + ", " + KTVEventLogger.getStateString(v));
    }

    @Override  // s3.e
    public void onPositionDiscontinuity(d d0, int v) {
        this.logd(d0, "positionDiscontinuity", KTVEventLogger.getDiscontinuityReasonString(v));
    }

    @Override  // s3.e
    public void onReadingStarted(d d0) {
        this.logd(d0, "mediaPeriodReadingStarted");
    }

    @Override  // s3.e
    public void onRenderedFirstFrame(d d0, Surface surface0) {
        this.logd(d0, "renderedFirstFrame", String.valueOf(surface0));
    }

    @Override  // s3.e
    public void onRepeatModeChanged(d d0, int v) {
        this.logd(d0, "repeatMode", KTVEventLogger.getRepeatModeString(v));
    }

    @Override  // s3.e
    public void onSeekProcessed(d d0) {
        this.logd(d0, "seekProcessed");
    }

    @Override  // s3.e
    public void onSeekStarted(d d0) {
        this.logd(d0, "seekStarted");
    }

    @Override  // s3.e
    public void onShuffleModeChanged(d d0, boolean z) {
        this.logd(d0, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override  // s3.e
    public void onSurfaceSizeChanged(d d0, int v, int v1) {
        this.logd(d0, "surfaceSizeChanged", v + ", " + v1);
    }

    @Override  // s3.e
    public void onTimelineChanged(d d0, int v) {
        int v1 = d0.timeline.getPeriodCount();
        int v2 = d0.timeline.getWindowCount();
        StringBuilder stringBuilder0 = new StringBuilder("timelineChanged [");
        a.A(v1, this.getEventTimeString(d0), ", periodCount=", ", windowCount=", stringBuilder0);
        stringBuilder0.append(v2);
        stringBuilder0.append(", reason=");
        stringBuilder0.append(KTVEventLogger.getTimelineChangeReasonString(v));
        this.logd(stringBuilder0.toString());
        for(int v4 = 0; v4 < Math.min(v1, 3); ++v4) {
            d0.timeline.getPeriod(v4, this.period);
            this.logd("  period [" + KTVEventLogger.getTimeString(this.period.getDurationMs()) + "]");
        }
        if(v1 > 3) {
            this.logd("  ...");
        }
        for(int v3 = 0; v3 < Math.min(v2, 3); ++v3) {
            d0.timeline.getWindow(v3, this.window);
            this.logd("  window [" + KTVEventLogger.getTimeString(this.window.getDurationMs()) + ", " + this.window.isSeekable + ", " + this.window.isDynamic + "]");
        }
        if(v2 > 3) {
            this.logd("  ...");
        }
        this.logd("]");
    }

    @Override  // s3.e
    public void onTracksChanged(d d0, TrackGroupArray trackGroupArray0, t t0) {
        int v2;
        o o0 = this.trackSelector == null ? null : this.trackSelector.getCurrentMappedTrackInfo();
        if(o0 == null) {
            this.logd(d0, "tracksChanged", "[]");
            return;
        }
        this.logd("tracksChanged [" + this.getEventTimeString(d0) + ", ");
        int v = o0.getRendererCount();
        int v1 = 0;
        while(v1 < v) {
            TrackGroupArray trackGroupArray1 = o0.getTrackGroups(v1);
            s s0 = t0.get(v1);
            if(trackGroupArray1.length > 0) {
                v2 = v;
                this.logd("  Renderer:" + v1 + " [");
                for(int v3 = 0; v3 < trackGroupArray1.length; ++v3) {
                    TrackGroup trackGroup0 = trackGroupArray1.get(v3);
                    int v4 = o0.getAdaptiveSupport(v1, v3, false);
                    this.logd("    Group:" + v3 + ", adaptive_supported=" + KTVEventLogger.getAdaptiveSupportString(trackGroup0.length, v4) + " [");
                    for(int v5 = 0; v5 < trackGroup0.length; ++v5) {
                        String s1 = KTVEventLogger.getTrackStatusString(s0, trackGroup0, v5);
                        String s2 = KTVEventLogger.getFormatSupportString(o0.getTrackSupport(v1, v3, v5));
                        StringBuilder stringBuilder0 = a.v("      ", v5, s1, " Track:", ", ");
                        stringBuilder0.append(Format.toLogString(trackGroup0.getFormat(v5)));
                        stringBuilder0.append(", supported=");
                        stringBuilder0.append(s2);
                        this.logd(stringBuilder0.toString());
                    }
                    this.logd("    ]");
                }
                if(s0 != null) {
                    for(int v6 = 0; v6 < s0.length(); ++v6) {
                        Metadata metadata0 = s0.getFormat(v6).metadata;
                        if(metadata0 != null) {
                            this.logd("    Metadata [");
                            this.printMetadata(metadata0, "      ");
                            this.logd("    ]");
                            break;
                        }
                    }
                }
                this.logd("  ]");
            }
            else {
                v2 = v;
            }
            ++v1;
            v = v2;
        }
        TrackGroupArray trackGroupArray2 = o0.getUnmappedTrackGroups();
        if(trackGroupArray2.length > 0) {
            this.logd("  Renderer:None [");
            for(int v7 = 0; v7 < trackGroupArray2.length; ++v7) {
                this.logd("    Group:" + v7 + " [");
                TrackGroup trackGroup1 = trackGroupArray2.get(v7);
                for(int v8 = 0; v8 < trackGroup1.length; ++v8) {
                    StringBuilder stringBuilder1 = a.v("      ", v8, KTVEventLogger.getTrackStatusString(false), " Track:", ", ");
                    stringBuilder1.append(Format.toLogString(trackGroup1.getFormat(v8)));
                    stringBuilder1.append(", supported=");
                    stringBuilder1.append("NO");
                    this.logd(stringBuilder1.toString());
                }
                this.logd("    ]");
            }
            this.logd("  ]");
        }
        this.logd("]");
    }

    @Override  // s3.e
    public void onUpstreamDiscarded(d d0, O o0) {
        this.logd(d0, "upstreamDiscarded", Format.toLogString(o0.trackFormat));
    }

    @Override  // s3.e
    public void onVideoSizeChanged(d d0, int v, int v1, int v2, float f) {
        this.logd(d0, "videoSizeChanged", v + ", " + v1);
    }

    @Override  // s3.e
    public void onVolumeChanged(d d0, float f) {
        e.super.onVolumeChanged(d0, f);
    }

    private void printInternalError(d d0, String s, Exception exception0) {
        this.loge(d0, "internalError", s, exception0);
    }

    private void printMetadata(Metadata metadata0, String s) {
        for(int v = 0; v < metadata0.length(); ++v) {
            StringBuilder stringBuilder0 = j0.s(s);
            stringBuilder0.append(metadata0.get(v));
            this.logd(stringBuilder0.toString());
        }
    }
}

