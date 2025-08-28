package s3;

import J3.f;
import Q3.D;
import Q3.P;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import j4.N;
import j4.a;
import j4.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import k4.q;
import k4.w;
import r3.L;
import r3.O;
import r3.T;
import r3.i0;
import r3.j0;
import t3.h;
import t3.n;
import w3.g;

public final class c implements f, P, h4.c, q, w, O, h, n, g {
    public final CopyOnWriteArraySet b;
    public final d c;
    public final i0 d;
    public final b e;
    public T f;

    public c(d d0) {
        super();
        this.c = (d)a.checkNotNull(d0);
        this.b = new CopyOnWriteArraySet();
        this.e = new b();
        this.d = new i0();
    }

    public final s3.d a(D d0, j0 j00, int v) {
        if(j00.isEmpty()) {
            d0 = null;
        }
        long v1 = ((N)this.c).elapsedRealtime();
        boolean z = j00 == this.f.getCurrentTimeline() && v == this.f.getCurrentWindowIndex();
        long v2 = 0L;
        if(d0 != null && d0.isAd()) {
            if(z && this.f.getCurrentAdGroupIndex() == d0.adGroupIndex && this.f.getCurrentAdIndexInAdGroup() == d0.adIndexInAdGroup) {
                v2 = this.f.getCurrentPosition();
            }
            return new s3.d(v1, j00, v, d0, v2, this.f.getCurrentPosition(), this.f.getTotalBufferedDuration());
        }
        if(z) {
            return new s3.d(v1, j00, v, d0, this.f.getContentPosition(), this.f.getCurrentPosition(), this.f.getTotalBufferedDuration());
        }
        return j00.isEmpty() ? new s3.d(v1, j00, v, d0, 0L, this.f.getCurrentPosition(), this.f.getTotalBufferedDuration()) : new s3.d(v1, j00, v, d0, j00.getWindow(v, this.d).getDefaultPositionMs(), this.f.getCurrentPosition(), this.f.getTotalBufferedDuration());
    }

    public void addListener(e e0) {
        this.b.add(e0);
    }

    public final s3.d b(s3.a a0) {
        a.checkNotNull(this.f);
        if(a0 == null) {
            int v = this.f.getCurrentWindowIndex();
            s3.a a1 = this.e.tryResolveWindowIndex(v);
            if(a1 == null) {
                j0 j00 = this.f.getCurrentTimeline();
                if(v >= j00.getWindowCount()) {
                    j00 = j0.EMPTY;
                }
                return this.a(null, j00, v);
            }
            a0 = a1;
        }
        return this.a(a0.mediaPeriodId, a0.timeline, a0.windowIndex);
    }

    public final s3.d c(int v, D d0) {
        a.checkNotNull(this.f);
        if(d0 != null) {
            s3.a a0 = this.e.getMediaPeriodInfo(d0);
            return a0 == null ? this.a(d0, j0.EMPTY, v) : this.b(a0);
        }
        j0 j00 = this.f.getCurrentTimeline();
        if(v >= j00.getWindowCount()) {
            j00 = j0.EMPTY;
        }
        return this.a(null, j00, v);
    }

    public final s3.d d() {
        return this.b(this.e.getPlayingMediaPeriod());
    }

    public final s3.d e() {
        return this.b(this.e.getReadingMediaPeriod());
    }

    public final void notifySeekStarted() {
        b b0 = this.e;
        if(!b0.isSeeking()) {
            s3.d d0 = this.d();
            b0.onSeekStarted();
            for(Object object0: this.b) {
                ((e)object0).onSeekStarted(d0);
            }
        }
    }

    @Override  // t3.h
    public void onAudioAttributesChanged(t3.f f0) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onAudioAttributesChanged(d0, f0);
        }
    }

    @Override  // t3.n
    public final void onAudioDecoderInitialized(String s, long v, long v1) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDecoderInitialized(d0, 1, s, v1);
        }
    }

    @Override  // t3.n
    public final void onAudioDisabled(v3.d d0) {
        s3.d d1 = this.b(this.e.getLastReportedPlayingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onDecoderDisabled(d1, 1, d0);
        }
    }

    @Override  // t3.n
    public final void onAudioEnabled(v3.d d0) {
        s3.d d1 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onDecoderEnabled(d1, 1, d0);
        }
    }

    @Override  // t3.n
    public final void onAudioInputFormatChanged(Format format0) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDecoderInputFormatChanged(d0, 1, format0);
        }
    }

    @Override  // t3.n, t3.h
    public final void onAudioSessionId(int v) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onAudioSessionId(d0, v);
        }
    }

    @Override  // t3.n
    public final void onAudioSinkUnderrun(int v, long v1, long v2) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onAudioUnderrun(d0, v, v1, v2);
        }
    }

    @Override  // h4.c
    public final void onBandwidthSample(int v, long v1, long v2) {
        s3.d d0 = this.b(this.e.getLoadingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onBandwidthEstimate(d0, v, v1, v2);
        }
    }

    @Override  // Q3.P
    public final void onDownstreamFormatChanged(int v, D d0, Q3.O o0) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onDownstreamFormatChanged(d1, o0);
        }
    }

    @Override  // w3.g
    public final void onDrmKeysLoaded() {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDrmKeysLoaded(d0);
        }
    }

    @Override  // w3.g
    public final void onDrmKeysRemoved() {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDrmKeysRemoved(d0);
        }
    }

    @Override  // w3.g
    public final void onDrmKeysRestored() {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDrmKeysRestored(d0);
        }
    }

    @Override  // w3.g
    public final void onDrmSessionAcquired() {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDrmSessionAcquired(d0);
        }
    }

    @Override  // w3.g
    public final void onDrmSessionManagerError(Exception exception0) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDrmSessionManagerError(d0, exception0);
        }
    }

    @Override  // w3.g
    public final void onDrmSessionReleased() {
        s3.d d0 = this.b(this.e.getLastReportedPlayingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onDrmSessionReleased(d0);
        }
    }

    @Override  // k4.w
    public final void onDroppedFrames(int v, long v1) {
        s3.d d0 = this.b(this.e.getLastReportedPlayingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onDroppedVideoFrames(d0, v, v1);
        }
    }

    @Override  // r3.O
    public void onIsPlayingChanged(boolean z) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onIsPlayingChanged(d0, z);
        }
    }

    @Override  // Q3.P
    public final void onLoadCanceled(int v, D d0, Q3.N n0, Q3.O o0) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onLoadCanceled(d1, n0, o0);
        }
    }

    @Override  // Q3.P
    public final void onLoadCompleted(int v, D d0, Q3.N n0, Q3.O o0) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onLoadCompleted(d1, n0, o0);
        }
    }

    @Override  // Q3.P
    public final void onLoadError(int v, D d0, Q3.N n0, Q3.O o0, IOException iOException0, boolean z) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onLoadError(d1, n0, o0, iOException0, z);
        }
    }

    @Override  // Q3.P
    public final void onLoadStarted(int v, D d0, Q3.N n0, Q3.O o0) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onLoadStarted(d1, n0, o0);
        }
    }

    @Override  // r3.O
    public final void onLoadingChanged(boolean z) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onLoadingChanged(d0, z);
        }
    }

    @Override  // Q3.P
    public final void onMediaPeriodCreated(int v, D d0) {
        this.e.onMediaPeriodCreated(v, d0);
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onMediaPeriodCreated(d1);
        }
    }

    @Override  // Q3.P
    public final void onMediaPeriodReleased(int v, D d0) {
        s3.d d1 = this.c(v, d0);
        if(this.e.onMediaPeriodReleased(d0)) {
            for(Object object0: this.b) {
                ((e)object0).onMediaPeriodReleased(d1);
            }
        }
    }

    @Override  // J3.f
    public final void onMetadata(Metadata metadata0) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onMetadata(d0, metadata0);
        }
    }

    @Override  // r3.O
    public final void onPlaybackParametersChanged(L l0) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onPlaybackParametersChanged(d0, l0);
        }
    }

    @Override  // r3.O
    public void onPlaybackSuppressionReasonChanged(int v) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onPlaybackSuppressionReasonChanged(d0, v);
        }
    }

    @Override  // r3.O
    public final void onPlayerError(ExoPlaybackException exoPlaybackException0) {
        s3.d d0 = this.b(this.e.getLastReportedPlayingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onPlayerError(d0, exoPlaybackException0);
        }
    }

    @Override  // r3.O
    public final void onPlayerStateChanged(boolean z, int v) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onPlayerStateChanged(d0, z, v);
        }
    }

    @Override  // r3.O
    public final void onPositionDiscontinuity(int v) {
        this.e.onPositionDiscontinuity(v);
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onPositionDiscontinuity(d0, v);
        }
    }

    @Override  // Q3.P
    public final void onReadingStarted(int v, D d0) {
        this.e.onReadingStarted(d0);
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onReadingStarted(d1);
        }
    }

    @Override  // k4.q
    public final void onRenderedFirstFrame() {
    }

    @Override  // k4.w
    public final void onRenderedFirstFrame(Surface surface0) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onRenderedFirstFrame(d0, surface0);
        }
    }

    @Override  // r3.O
    public final void onRepeatModeChanged(int v) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onRepeatModeChanged(d0, v);
        }
    }

    @Override  // r3.O
    public final void onSeekProcessed() {
        b b0 = this.e;
        if(b0.isSeeking()) {
            b0.onSeekProcessed();
            s3.d d0 = this.d();
            for(Object object0: this.b) {
                ((e)object0).onSeekProcessed(d0);
            }
        }
    }

    @Override  // r3.O
    public final void onShuffleModeEnabledChanged(boolean z) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onShuffleModeChanged(d0, z);
        }
    }

    @Override  // k4.q
    public void onSurfaceSizeChanged(int v, int v1) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onSurfaceSizeChanged(d0, v, v1);
        }
    }

    @Override  // r3.O
    public final void onTimelineChanged(j0 j00, int v) {
        this.e.onTimelineChanged(j00);
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onTimelineChanged(d0, v);
        }
    }

    @Override  // r3.O
    @Deprecated
    public void onTimelineChanged(j0 j00, Object object0, int v) {
        O.super.onTimelineChanged(j00, object0, v);
    }

    @Override  // r3.O
    public final void onTracksChanged(TrackGroupArray trackGroupArray0, t t0) {
        s3.d d0 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onTracksChanged(d0, trackGroupArray0, t0);
        }
    }

    @Override  // Q3.P
    public final void onUpstreamDiscarded(int v, D d0, Q3.O o0) {
        s3.d d1 = this.c(v, d0);
        for(Object object0: this.b) {
            ((e)object0).onUpstreamDiscarded(d1, o0);
        }
    }

    @Override  // k4.w
    public final void onVideoDecoderInitialized(String s, long v, long v1) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDecoderInitialized(d0, 2, s, v1);
        }
    }

    @Override  // k4.w
    public final void onVideoDisabled(v3.d d0) {
        s3.d d1 = this.b(this.e.getLastReportedPlayingMediaPeriod());
        for(Object object0: this.b) {
            ((e)object0).onDecoderDisabled(d1, 2, d0);
        }
    }

    @Override  // k4.w
    public final void onVideoEnabled(v3.d d0) {
        s3.d d1 = this.d();
        for(Object object0: this.b) {
            ((e)object0).onDecoderEnabled(d1, 2, d0);
        }
    }

    @Override  // k4.w
    public final void onVideoInputFormatChanged(Format format0) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onDecoderInputFormatChanged(d0, 2, format0);
        }
    }

    @Override  // k4.w, k4.q
    public final void onVideoSizeChanged(int v, int v1, int v2, float f) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onVideoSizeChanged(d0, v, v1, v2, f);
        }
    }

    @Override  // t3.h
    public void onVolumeChanged(float f) {
        s3.d d0 = this.e();
        for(Object object0: this.b) {
            ((e)object0).onVolumeChanged(d0, f);
        }
    }

    public void removeListener(e e0) {
        this.b.remove(e0);
    }

    public final void resetForNewMediaSource() {
        for(Object object0: new ArrayList(this.e.a)) {
            this.onMediaPeriodReleased(((s3.a)object0).windowIndex, ((s3.a)object0).mediaPeriodId);
        }
    }

    public void setPlayer(T t0) {
        a.checkState(this.f == null || this.e.a.isEmpty());
        this.f = (T)a.checkNotNull(t0);
    }
}

