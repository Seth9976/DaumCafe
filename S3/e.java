package s3;

import Q3.N;
import Q3.O;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import java.io.IOException;
import r3.L;
import t3.f;

public interface e {
    default void onAudioAttributesChanged(d d0, f f0) {
    }

    default void onAudioSessionId(d d0, int v) {
    }

    default void onAudioUnderrun(d d0, int v, long v1, long v2) {
    }

    default void onBandwidthEstimate(d d0, int v, long v1, long v2) {
    }

    default void onDecoderDisabled(d d0, int v, v3.d d1) {
    }

    default void onDecoderEnabled(d d0, int v, v3.d d1) {
    }

    default void onDecoderInitialized(d d0, int v, String s, long v1) {
    }

    default void onDecoderInputFormatChanged(d d0, int v, Format format0) {
    }

    default void onDownstreamFormatChanged(d d0, O o0) {
    }

    default void onDrmKeysLoaded(d d0) {
    }

    default void onDrmKeysRemoved(d d0) {
    }

    default void onDrmKeysRestored(d d0) {
    }

    default void onDrmSessionAcquired(d d0) {
    }

    default void onDrmSessionManagerError(d d0, Exception exception0) {
    }

    default void onDrmSessionReleased(d d0) {
    }

    default void onDroppedVideoFrames(d d0, int v, long v1) {
    }

    default void onIsPlayingChanged(d d0, boolean z) {
    }

    default void onLoadCanceled(d d0, N n0, O o0) {
    }

    default void onLoadCompleted(d d0, N n0, O o0) {
    }

    default void onLoadError(d d0, N n0, O o0, IOException iOException0, boolean z) {
    }

    default void onLoadStarted(d d0, N n0, O o0) {
    }

    default void onLoadingChanged(d d0, boolean z) {
    }

    default void onMediaPeriodCreated(d d0) {
    }

    default void onMediaPeriodReleased(d d0) {
    }

    default void onMetadata(d d0, Metadata metadata0) {
    }

    default void onPlaybackParametersChanged(d d0, L l0) {
    }

    default void onPlaybackSuppressionReasonChanged(d d0, int v) {
    }

    default void onPlayerError(d d0, ExoPlaybackException exoPlaybackException0) {
    }

    default void onPlayerStateChanged(d d0, boolean z, int v) {
    }

    default void onPositionDiscontinuity(d d0, int v) {
    }

    default void onReadingStarted(d d0) {
    }

    default void onRenderedFirstFrame(d d0, Surface surface0) {
    }

    default void onRepeatModeChanged(d d0, int v) {
    }

    default void onSeekProcessed(d d0) {
    }

    default void onSeekStarted(d d0) {
    }

    default void onShuffleModeChanged(d d0, boolean z) {
    }

    default void onSurfaceSizeChanged(d d0, int v, int v1) {
    }

    default void onTimelineChanged(d d0, int v) {
    }

    default void onTracksChanged(d d0, TrackGroupArray trackGroupArray0, t t0) {
    }

    default void onUpstreamDiscarded(d d0, O o0) {
    }

    default void onVideoSizeChanged(d d0, int v, int v1, int v2, float f) {
    }

    default void onVolumeChanged(d d0, float f) {
    }
}

