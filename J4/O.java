package j4;

import Q3.N;
import Q3.O;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import r3.L;
import r3.h0;
import r3.i0;
import s3.d;
import s3.e;
import t3.f;

public final class o implements e {
    public final p b;
    public final String c;
    public final i0 d;
    public final h0 e;
    public final long f;
    public static final NumberFormat g;

    static {
        NumberFormat numberFormat0 = NumberFormat.getInstance(Locale.US);
        o.g = numberFormat0;
        numberFormat0.setMinimumFractionDigits(2);
        numberFormat0.setMaximumFractionDigits(2);
        numberFormat0.setGroupingUsed(false);
    }

    public o(p p0) {
        this(p0, "EventLogger");
    }

    public o(p p0, String s) {
        super();
        this.b = p0;
        this.c = s;
        this.d = new i0();
        this.e = new h0();
        this.f = SystemClock.elapsedRealtime();
    }

    public final String a(d d0, String s, String s1, Exception exception0) {
        StringBuilder stringBuilder0 = B.e.x(s, " [");
        stringBuilder0.append(this.b(d0));
        String s2 = s1 == null ? stringBuilder0.toString() : stringBuilder0.toString() + ", " + s1;
        String s3 = v.getThrowableString(exception0);
        if(!TextUtils.isEmpty(s3)) {
            StringBuilder stringBuilder1 = B.e.x(s2, "\n  ");
            stringBuilder1.append(s3.replace("\n", "\n  "));
            stringBuilder1.append('\n');
            s2 = stringBuilder1.toString();
        }
        return s2 + "]";
    }

    public final String b(d d0) {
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
        return "eventTime=" + o.c(d0.realtimeMs - this.f) + ", mediaPos=" + o.c(d0.currentPlaybackPositionMs) + ", " + s;
    }

    public static String c(long v) {
        return v == 0x8000000000000001L ? "?" : o.g.format(((double)(((float)v) / 1000.0f)));
    }

    public final void d(String s) {
        v.d(this.c, s);
    }

    public final void e(d d0, String s) {
        this.d(this.a(d0, s, null, null));
    }

    public final void f(d d0, String s, String s1) {
        this.d(this.a(d0, s, s1, null));
    }

    public final void g(Metadata metadata0, String s) {
        for(int v = 0; v < metadata0.length(); ++v) {
            StringBuilder stringBuilder0 = j0.s(s);
            stringBuilder0.append(metadata0.get(v));
            this.d(stringBuilder0.toString());
        }
    }

    @Override  // s3.e
    public void onAudioAttributesChanged(d d0, f f0) {
        this.f(d0, "audioAttributes", f0.contentType + "," + f0.flags + "," + f0.usage + "," + f0.allowedCapturePolicy);
    }

    @Override  // s3.e
    public void onAudioSessionId(d d0, int v) {
        this.f(d0, "audioSessionId", Integer.toString(v));
    }

    @Override  // s3.e
    public void onAudioUnderrun(d d0, int v, long v1, long v2) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(v);
        stringBuilder0.append(", ");
        stringBuilder0.append(v1);
        stringBuilder0.append(", ");
        String s = this.a(d0, "audioTrackUnderrun", B.e.n(v2, "]", stringBuilder0), null);
        v.e(this.c, s);
    }

    @Override  // s3.e
    public void onBandwidthEstimate(d d0, int v, long v1, long v2) {
    }

    @Override  // s3.e
    public void onDecoderDisabled(d d0, int v, v3.d d1) {
        this.f(d0, "decoderDisabled", Y.getTrackTypeString(v));
    }

    @Override  // s3.e
    public void onDecoderEnabled(d d0, int v, v3.d d1) {
        this.f(d0, "decoderEnabled", Y.getTrackTypeString(v));
    }

    @Override  // s3.e
    public void onDecoderInitialized(d d0, int v, String s, long v1) {
        this.f(d0, "decoderInitialized", Y.getTrackTypeString(v) + ", " + s);
    }

    @Override  // s3.e
    public void onDecoderInputFormatChanged(d d0, int v, Format format0) {
        this.f(d0, "decoderInputFormat", Y.getTrackTypeString(v) + ", " + Format.toLogString(format0));
    }

    @Override  // s3.e
    public void onDownstreamFormatChanged(d d0, O o0) {
        this.f(d0, "downstreamFormat", Format.toLogString(o0.trackFormat));
    }

    @Override  // s3.e
    public void onDrmKeysLoaded(d d0) {
        this.e(d0, "drmKeysLoaded");
    }

    @Override  // s3.e
    public void onDrmKeysRemoved(d d0) {
        this.e(d0, "drmKeysRemoved");
    }

    @Override  // s3.e
    public void onDrmKeysRestored(d d0) {
        this.e(d0, "drmKeysRestored");
    }

    @Override  // s3.e
    public void onDrmSessionAcquired(d d0) {
        this.e(d0, "drmSessionAcquired");
    }

    @Override  // s3.e
    public void onDrmSessionManagerError(d d0, Exception exception0) {
        String s = this.a(d0, "internalError", "drmSessionManagerError", exception0);
        v.e(this.c, s);
    }

    @Override  // s3.e
    public void onDrmSessionReleased(d d0) {
        this.e(d0, "drmSessionReleased");
    }

    @Override  // s3.e
    public void onDroppedVideoFrames(d d0, int v, long v1) {
        this.f(d0, "droppedFrames", Integer.toString(v));
    }

    @Override  // s3.e
    public void onIsPlayingChanged(d d0, boolean z) {
        this.f(d0, "isPlaying", Boolean.toString(z));
    }

    @Override  // s3.e
    public void onLoadCanceled(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadCompleted(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadError(d d0, N n0, O o0, IOException iOException0, boolean z) {
        String s = this.a(d0, "internalError", "loadError", iOException0);
        v.e(this.c, s);
    }

    @Override  // s3.e
    public void onLoadStarted(d d0, N n0, O o0) {
    }

    @Override  // s3.e
    public void onLoadingChanged(d d0, boolean z) {
        this.f(d0, "loading", Boolean.toString(z));
    }

    @Override  // s3.e
    public void onMediaPeriodCreated(d d0) {
        this.e(d0, "mediaPeriodCreated");
    }

    @Override  // s3.e
    public void onMediaPeriodReleased(d d0) {
        this.e(d0, "mediaPeriodReleased");
    }

    @Override  // s3.e
    public void onMetadata(d d0, Metadata metadata0) {
        this.d("metadata [" + this.b(d0));
        this.g(metadata0, "  ");
        this.d("]");
    }

    @Override  // s3.e
    public void onPlaybackParametersChanged(d d0, L l0) {
        this.f(d0, "playbackParameters", Y.formatInvariant("speed=%.2f, pitch=%.2f, skipSilence=%s", new Object[]{l0.speed, l0.pitch, Boolean.valueOf(l0.skipSilence)}));
    }

    @Override  // s3.e
    public void onPlaybackSuppressionReasonChanged(d d0, int v) {
        String s;
        switch(v) {
            case 0: {
                s = "NONE";
                break;
            }
            case 1: {
                s = "TRANSIENT_AUDIO_FOCUS_LOSS";
                break;
            }
            default: {
                s = "?";
            }
        }
        this.f(d0, "playbackSuppressionReason", s);
    }

    @Override  // s3.e
    public void onPlayerError(d d0, ExoPlaybackException exoPlaybackException0) {
        String s = this.a(d0, "playerFailed", null, exoPlaybackException0);
        v.e(this.c, s);
    }

    @Override  // s3.e
    public void onPlayerStateChanged(d d0, boolean z, int v) {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(z);
        stringBuilder0.append(", ");
        switch(v) {
            case 1: {
                s = "IDLE";
                break;
            }
            case 2: {
                s = "BUFFERING";
                break;
            }
            case 3: {
                s = "READY";
                break;
            }
            case 4: {
                s = "ENDED";
                break;
            }
            default: {
                s = "?";
            }
        }
        stringBuilder0.append(s);
        this.f(d0, "state", stringBuilder0.toString());
    }

    @Override  // s3.e
    public void onPositionDiscontinuity(d d0, int v) {
        String s;
        switch(v) {
            case 0: {
                s = "PERIOD_TRANSITION";
                break;
            }
            case 1: {
                s = "SEEK";
                break;
            }
            case 2: {
                s = "SEEK_ADJUSTMENT";
                break;
            }
            case 3: {
                s = "AD_INSERTION";
                break;
            }
            case 4: {
                s = "INTERNAL";
                break;
            }
            default: {
                s = "?";
            }
        }
        this.f(d0, "positionDiscontinuity", s);
    }

    @Override  // s3.e
    public void onReadingStarted(d d0) {
        this.e(d0, "mediaPeriodReadingStarted");
    }

    @Override  // s3.e
    public void onRenderedFirstFrame(d d0, Surface surface0) {
        this.f(d0, "renderedFirstFrame", String.valueOf(surface0));
    }

    @Override  // s3.e
    public void onRepeatModeChanged(d d0, int v) {
        String s;
        switch(v) {
            case 0: {
                s = "OFF";
                break;
            }
            case 1: {
                s = "ONE";
                break;
            }
            case 2: {
                s = "ALL";
                break;
            }
            default: {
                s = "?";
            }
        }
        this.f(d0, "repeatMode", s);
    }

    @Override  // s3.e
    public void onSeekProcessed(d d0) {
        this.e(d0, "seekProcessed");
    }

    @Override  // s3.e
    public void onSeekStarted(d d0) {
        this.e(d0, "seekStarted");
    }

    @Override  // s3.e
    public void onShuffleModeChanged(d d0, boolean z) {
        this.f(d0, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override  // s3.e
    public void onSurfaceSizeChanged(d d0, int v, int v1) {
        this.f(d0, "surfaceSize", v + ", " + v1);
    }

    @Override  // s3.e
    public void onTimelineChanged(d d0, int v) {
        String s;
        int v1 = d0.timeline.getPeriodCount();
        int v2 = d0.timeline.getWindowCount();
        StringBuilder stringBuilder0 = new StringBuilder("timeline [");
        stringBuilder0.append(this.b(d0));
        stringBuilder0.append(", periodCount=");
        stringBuilder0.append(v1);
        stringBuilder0.append(", windowCount=");
        stringBuilder0.append(v2);
        stringBuilder0.append(", reason=");
        switch(v) {
            case 0: {
                s = "PREPARED";
                break;
            }
            case 1: {
                s = "RESET";
                break;
            }
            case 2: {
                s = "DYNAMIC";
                break;
            }
            default: {
                s = "?";
            }
        }
        stringBuilder0.append(s);
        this.d(stringBuilder0.toString());
        for(int v4 = 0; v4 < Math.min(v1, 3); ++v4) {
            d0.timeline.getPeriod(v4, this.e);
            this.d("  period [" + o.c(this.e.getDurationMs()) + "]");
        }
        if(v1 > 3) {
            this.d("  ...");
        }
        for(int v3 = 0; v3 < Math.min(v2, 3); ++v3) {
            d0.timeline.getWindow(v3, this.d);
            this.d("  window [" + o.c(this.d.getDurationMs()) + ", " + this.d.isSeekable + ", " + this.d.isDynamic + "]");
        }
        if(v2 > 3) {
            this.d("  ...");
        }
        this.d("]");
    }

    @Override  // s3.e
    public void onTracksChanged(d d0, TrackGroupArray trackGroupArray0, t t0) {
        int v5;
        String s1;
        com.google.android.exoplayer2.trackselection.o o0 = this.b == null ? null : this.b.getCurrentMappedTrackInfo();
        if(o0 == null) {
            this.f(d0, "tracks", "[]");
            return;
        }
        this.d("tracks [" + this.b(d0));
        int v = o0.getRendererCount();
        int v1 = 0;
        while(v1 < v) {
            TrackGroupArray trackGroupArray1 = o0.getTrackGroups(v1);
            s s0 = t0.get(v1);
            if(trackGroupArray1.length > 0) {
                this.d("  Renderer:" + v1 + " [");
                for(int v2 = 0; v2 < trackGroupArray1.length; ++v2) {
                    TrackGroup trackGroup0 = trackGroupArray1.get(v2);
                    int v3 = o0.getAdaptiveSupport(v1, v2, false);
                    if(trackGroup0.length < 2) {
                        s1 = "N/A";
                    }
                    else {
                        switch(v3) {
                            case 0: {
                                s1 = "NO";
                                break;
                            }
                            case 8: {
                                s1 = "YES_NOT_SEAMLESS";
                                break;
                            }
                            case 16: {
                                s1 = "YES";
                                break;
                            }
                            default: {
                                throw new IllegalStateException();
                            }
                        }
                    }
                    this.d("    Group:" + v2 + ", adaptive_supported=" + s1 + " [");
                    for(int v4 = 0; v4 < trackGroup0.length; ++v4) {
                        String s2 = s0 == null || s0.getTrackGroup() != trackGroup0 || s0.indexOf(v4) == -1 ? "[ ]" : "[X]";
                        String s3 = r3.Y.getFormatSupportString(o0.getTrackSupport(v1, v2, v4));
                        StringBuilder stringBuilder0 = a.v("      ", v4, s2, " Track:", ", ");
                        stringBuilder0.append(Format.toLogString(trackGroup0.getFormat(v4)));
                        stringBuilder0.append(", supported=");
                        stringBuilder0.append(s3);
                        this.d(stringBuilder0.toString());
                    }
                    this.d("    ]");
                }
                v5 = v;
                if(s0 != null) {
                    for(int v6 = 0; v6 < s0.length(); ++v6) {
                        Metadata metadata0 = s0.getFormat(v6).metadata;
                        if(metadata0 != null) {
                            this.d("    Metadata [");
                            this.g(metadata0, "      ");
                            this.d("    ]");
                            break;
                        }
                    }
                }
                this.d("  ]");
            }
            else {
                v5 = v;
            }
            ++v1;
            v = v5;
        }
        TrackGroupArray trackGroupArray2 = o0.getUnmappedTrackGroups();
        if(trackGroupArray2.length > 0) {
            this.d("  Renderer:None [");
            for(int v7 = 0; v7 < trackGroupArray2.length; ++v7) {
                this.d("    Group:" + v7 + " [");
                TrackGroup trackGroup1 = trackGroupArray2.get(v7);
                for(int v8 = 0; v8 < trackGroup1.length; ++v8) {
                    StringBuilder stringBuilder1 = net.daum.android.cafe.widget.errorlayout.d.f(v8, "      [ ] Track:", ", ");
                    stringBuilder1.append(Format.toLogString(trackGroup1.getFormat(v8)));
                    stringBuilder1.append(", supported=");
                    stringBuilder1.append("NO");
                    this.d(stringBuilder1.toString());
                }
                this.d("    ]");
            }
            this.d("  ]");
        }
        this.d("]");
    }

    @Override  // s3.e
    public void onUpstreamDiscarded(d d0, O o0) {
        this.f(d0, "upstreamDiscarded", Format.toLogString(o0.trackFormat));
    }

    @Override  // s3.e
    public void onVideoSizeChanged(d d0, int v, int v1, int v2, float f) {
        this.f(d0, "videoSize", v + ", " + v1);
    }

    @Override  // s3.e
    public void onVolumeChanged(d d0, float f) {
        this.f(d0, "volume", Float.toString(f));
    }
}

