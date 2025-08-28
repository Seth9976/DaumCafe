package com.kakao.tv.player.player;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.c;
import com.google.android.exoplayer2.trackselection.d;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BJ/\u0010\u0015\u001A\u00020\u00142\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/player/CustomTrackSelection;", "Lcom/google/android/exoplayer2/trackselection/d;", "Lcom/google/android/exoplayer2/source/TrackGroup;", "group", "", "tracks", "Lh4/d;", "bandwidthMeter", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "delegate", "<init>", "(Lcom/google/android/exoplayer2/source/TrackGroup;[ILh4/d;Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;)V", "Lcom/google/android/exoplayer2/Format;", "format", "", "trackBitrate", "", "playbackSpeed", "", "effectiveBitrate", "", "canSelectFormat", "(Lcom/google/android/exoplayer2/Format;IFJ)Z", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "Delegate", "Factory", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class CustomTrackSelection extends d {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BH&¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "", "canSelectFormat", "", "format", "Lcom/google/android/exoplayer2/Format;", "trackBitrate", "", "playbackSpeed", "", "effectiveBitrate", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Delegate {
        boolean canSelectFormat(Format arg1, int arg2, float arg3, long arg4);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\fH\u0014¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/player/CustomTrackSelection$Factory;", "Lcom/google/android/exoplayer2/trackselection/c;", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "delegate", "<init>", "(Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;)V", "Lcom/google/android/exoplayer2/source/TrackGroup;", "group", "Lh4/d;", "bandwidthMeter", "", "tracks", "", "totalFixedTrackBandwidth", "Lcom/google/android/exoplayer2/trackselection/d;", "createAdaptiveTrackSelection", "(Lcom/google/android/exoplayer2/source/TrackGroup;Lh4/d;[II)Lcom/google/android/exoplayer2/trackselection/d;", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Factory extends c {
        private final Delegate delegate;

        public Factory(Delegate customTrackSelection$Delegate0) {
            A.checkNotNullParameter(customTrackSelection$Delegate0, "delegate");
            super();
            this.delegate = customTrackSelection$Delegate0;
        }

        @Override  // com.google.android.exoplayer2.trackselection.c
        public d createAdaptiveTrackSelection(TrackGroup trackGroup0, h4.d d0, int[] arr_v, int v) {
            A.checkNotNullParameter(trackGroup0, "group");
            A.checkNotNullParameter(d0, "bandwidthMeter");
            A.checkNotNullParameter(arr_v, "tracks");
            return new CustomTrackSelection(trackGroup0, arr_v, d0, this.delegate);
        }
    }

    private final Delegate delegate;

    public CustomTrackSelection(TrackGroup trackGroup0, int[] arr_v, h4.d d0, Delegate customTrackSelection$Delegate0) {
        A.checkNotNullParameter(trackGroup0, "group");
        A.checkNotNullParameter(arr_v, "tracks");
        A.checkNotNullParameter(d0, "bandwidthMeter");
        A.checkNotNullParameter(customTrackSelection$Delegate0, "delegate");
        super(trackGroup0, arr_v, d0, 0L, 10000L, 25000L, 25000L, 0.7f, 0.75f, 2000L, j4.d.DEFAULT);
        this.delegate = customTrackSelection$Delegate0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.d
    public boolean canSelectFormat(Format format0, int v, float f, long v1) {
        A.checkNotNullParameter(format0, "format");
        return super.canSelectFormat(format0, v, f, v1) && this.delegate.canSelectFormat(format0, v, f, v1);
    }

    @Override  // com.google.android.exoplayer2.trackselection.d
    public void onDiscontinuity() {
        super.onDiscontinuity();
    }
}

