package com.kakao.tv.player.player.video;

import Q3.N;
import Q3.O;
import U7.l;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.m;
import com.google.android.exoplayer2.trackselection.o;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import com.google.common.base.z;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.common.Size;
import com.kakao.tv.player.player.CustomTrackSelection.Delegate;
import com.kakao.tv.player.utils.ExoPlayerUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import r3.L;
import s3.d;
import s3.e;
import t3.f;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002CDB)\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0018\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005\u00A2\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\f\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\u000E\u0010\rJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u001D\u0010\u0017\u001A\u00020\b2\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0019\u001A\u00020\u00142\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\'\u0010%\u001A\u00020\b2\u0006\u0010\"\u001A\u00020!2\u0006\u0010#\u001A\u00020\u001E2\u0006\u0010$\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0015\u0010(\u001A\u00020\b2\u0006\u0010\'\u001A\u00020\u0011\u00A2\u0006\u0004\b(\u0010)J\'\u0010.\u001A\u00020\b2\u0006\u0010\"\u001A\u00020!2\u0006\u0010+\u001A\u00020*2\u0006\u0010-\u001A\u00020,H\u0016\u00A2\u0006\u0004\b.\u0010/J\u001F\u00102\u001A\u00020\b2\u0006\u0010\"\u001A\u00020!2\u0006\u00101\u001A\u000200H\u0016\u00A2\u0006\u0004\b2\u00103R$\u00107\u001A\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`68\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b7\u00108R\u001D\u00109\u001A\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00A2\u0006\f\n\u0004\b9\u0010:\u001A\u0004\b;\u0010<R\u0016\u0010\'\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\'\u0010=R\u0016\u0010?\u001A\u00020>8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0004\u001A\u00020\u00038\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010AR&\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\t\u0010B\u00A8\u0006E"}, d2 = {"Lcom/kakao/tv/player/player/video/VideoTrackManager;", "Ls3/e;", "Lcom/kakao/tv/player/player/CustomTrackSelection$Delegate;", "Lcom/google/android/exoplayer2/trackselection/m;", "trackSelector", "Lkotlin/Function1;", "", "Lcom/kakao/tv/player/player/video/VideoTrack;", "Lkotlin/L;", "onChangedVideoTrackList", "<init>", "(Lcom/google/android/exoplayer2/trackselection/m;LU7/l;)V", "clear", "()V", "dispatchOnChangedVideoTrackList", "Lcom/google/android/exoplayer2/Format;", "format", "Lcom/kakao/tv/common/model/VideoProfile;", "getVideoProfile", "(Lcom/google/android/exoplayer2/Format;)Lcom/kakao/tv/common/model/VideoProfile;", "", "width", "height", "setPlayerViewSize", "(II)V", "trackBitrate", "", "playbackSpeed", "", "effectiveBitrate", "", "canSelectFormat", "(Lcom/google/android/exoplayer2/Format;IFJ)Z", "Ls3/d;", "eventTime", "playWhenReady", "playbackState", "onPlayerStateChanged", "(Ls3/d;ZI)V", "targetVideoProfile", "setTargetVideoProfile", "(Lcom/kakao/tv/common/model/VideoProfile;)V", "Lcom/google/android/exoplayer2/source/TrackGroupArray;", "trackGroups", "Lcom/google/android/exoplayer2/trackselection/t;", "trackSelections", "onTracksChanged", "(Ls3/d;Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/t;)V", "LQ3/O;", "mediaLoadData", "onDownstreamFormatChanged", "(Ls3/d;LQ3/O;)V", "Ljava/util/ArrayList;", "Lcom/kakao/tv/player/player/video/VideoTrackManager$AdaptiveVideoTrack;", "Lkotlin/collections/ArrayList;", "_videoTrackList", "Ljava/util/ArrayList;", "videoTrackList", "Ljava/util/List;", "getVideoTrackList", "()Ljava/util/List;", "Lcom/kakao/tv/common/model/VideoProfile;", "Lcom/kakao/tv/player/common/Size;", "playerViewSize", "Lcom/kakao/tv/player/common/Size;", "Lcom/google/android/exoplayer2/trackselection/m;", "LU7/l;", "AdaptiveVideoTrack", "Track", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoTrackManager implements Delegate, e {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001A\u00020\u00052\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u0007R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/player/player/video/VideoTrackManager$AdaptiveVideoTrack;", "Lcom/kakao/tv/player/player/video/VideoTrack;", "videoProfile", "Lcom/kakao/tv/common/model/VideoProfile;", "isSelected", "", "(Lcom/kakao/tv/common/model/VideoProfile;Z)V", "()Z", "getVideoProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    static final class AdaptiveVideoTrack implements VideoTrack {
        private final boolean isSelected;
        private final VideoProfile videoProfile;

        public AdaptiveVideoTrack(VideoProfile videoProfile0, boolean z) {
            A.checkNotNullParameter(videoProfile0, "videoProfile");
            super();
            this.videoProfile = videoProfile0;
            this.isSelected = z;
        }

        public final VideoProfile component1() {
            return this.getVideoProfile();
        }

        public final boolean component2() {
            return this.isSelected();
        }

        public final AdaptiveVideoTrack copy(VideoProfile videoProfile0, boolean z) {
            A.checkNotNullParameter(videoProfile0, "videoProfile");
            return new AdaptiveVideoTrack(videoProfile0, z);
        }

        public static AdaptiveVideoTrack copy$default(AdaptiveVideoTrack videoTrackManager$AdaptiveVideoTrack0, VideoProfile videoProfile0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                videoProfile0 = videoTrackManager$AdaptiveVideoTrack0.getVideoProfile();
            }
            if((v & 2) != 0) {
                z = videoTrackManager$AdaptiveVideoTrack0.isSelected();
            }
            return videoTrackManager$AdaptiveVideoTrack0.copy(videoProfile0, z);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof AdaptiveVideoTrack && A.areEqual(this.getVideoProfile(), ((AdaptiveVideoTrack)object0).getVideoProfile()) && this.isSelected() == ((AdaptiveVideoTrack)object0).isSelected();
        }

        @Override  // com.kakao.tv.player.player.video.VideoTrack
        public VideoProfile getVideoProfile() {
            return this.videoProfile;
        }

        @Override
        public int hashCode() {
            VideoProfile videoProfile0 = this.getVideoProfile();
            int v = videoProfile0 == null ? 0 : videoProfile0.hashCode();
            int v1 = this.isSelected();
            if(v1) {
                v1 = 1;
            }
            return v * 0x1F + v1;
        }

        @Override  // com.kakao.tv.player.player.video.VideoTrack
        public boolean isSelected() {
            return this.isSelected;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("AdaptiveVideoTrack(videoProfile=");
            stringBuilder0.append(this.getVideoProfile());
            stringBuilder0.append(", isSelected=");
            return z.l(stringBuilder0, this.isSelected(), ")");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/player/video/VideoTrackManager$Track;", "", "format", "Lcom/google/android/exoplayer2/Format;", "isSelected", "", "(Lcom/google/android/exoplayer2/Format;Z)V", "getFormat", "()Lcom/google/android/exoplayer2/Format;", "()Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    static final class Track {
        private final Format format;
        private final boolean isSelected;

        public Track(Format format0, boolean z) {
            A.checkNotNullParameter(format0, "format");
            super();
            this.format = format0;
            this.isSelected = z;
        }

        public final Format getFormat() {
            return this.format;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }
    }

    private final ArrayList _videoTrackList;
    private final l onChangedVideoTrackList;
    private Size playerViewSize;
    private VideoProfile targetVideoProfile;
    private final m trackSelector;
    private final List videoTrackList;

    public VideoTrackManager(m m0, l l0) {
        A.checkNotNullParameter(m0, "trackSelector");
        A.checkNotNullParameter(l0, "onChangedVideoTrackList");
        super();
        this.trackSelector = m0;
        this.onChangedVideoTrackList = l0;
        ArrayList arrayList0 = new ArrayList();
        this._videoTrackList = arrayList0;
        this.videoTrackList = arrayList0;
        this.targetVideoProfile = VideoProfile.AUTO;
        this.playerViewSize = new Size(0x7FFFFFFF, 0x7FFFFFFF);
    }

    @Override  // com.kakao.tv.player.player.CustomTrackSelection$Delegate
    public boolean canSelectFormat(Format format0, int v, float f, long v1) {
        A.checkNotNullParameter(format0, "format");
        return this.targetVideoProfile == VideoProfile.AUTO ? format0.width <= this.playerViewSize.getWidth() || format0.height <= this.playerViewSize.getHeight() : this.getVideoProfile(format0).compareTo(this.targetVideoProfile) <= 0;
    }

    private final void clear() {
        this._videoTrackList.clear();
    }

    private final void dispatchOnChangedVideoTrackList() {
        this.onChangedVideoTrackList.invoke(this.videoTrackList);
    }

    private final VideoProfile getVideoProfile(Format format0) {
        Object object0;
        try {
            String s = format0.id == null ? "" : format0.id;
            A.checkNotNullExpressionValue(s, "format.id ?: \"\"");
            object0 = Result.constructor-impl(VideoProfile.valueOf(s));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.exceptionOrNull-impl(object0) != null) {
            VideoProfile[] arr_videoProfile = VideoProfile.values();
            if(arr_videoProfile.length == 0) {
                object0 = null;
            }
            else {
                VideoProfile videoProfile0 = arr_videoProfile[0];
                int v = b0.getLastIndex(arr_videoProfile);
                if(v != 0) {
                    int v1 = Math.abs(videoProfile0.getStandardResolution() - format0.width * format0.height);
                    if(1 <= v) {
                        for(int v2 = 1; true; ++v2) {
                            VideoProfile videoProfile1 = arr_videoProfile[v2];
                            int v3 = Math.abs(videoProfile1.getStandardResolution() - format0.width * format0.height);
                            if(v1 > v3) {
                                videoProfile0 = videoProfile1;
                                v1 = v3;
                            }
                            if(v2 == v) {
                                break;
                            }
                        }
                    }
                }
                object0 = videoProfile0;
            }
            if(object0 == null) {
                object0 = VideoProfile.MAIN;
            }
        }
        return (VideoProfile)object0;
    }

    public final List getVideoTrackList() {
        return this.videoTrackList;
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
        e.super.onBandwidthEstimate(d0, v, v1, v2);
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
        A.checkNotNullParameter(d0, "eventTime");
        A.checkNotNullParameter(o0, "mediaLoadData");
        Format format0 = o0.trackFormat;
        if(format0 != null) {
            A.checkNotNullExpressionValue(format0, "mediaLoadData.trackFormat ?: return");
            if(o0.trackType != 0 && o0.trackType != 2) {
                return;
            }
            if(this._videoTrackList.size() <= 1) {
                return;
            }
            VideoProfile videoProfile0 = this.getVideoProfile(format0);
            List list0 = s0.toList(this._videoTrackList);
            this._videoTrackList.clear();
            ArrayList arrayList0 = this._videoTrackList;
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList1.add(AdaptiveVideoTrack.copy$default(((AdaptiveVideoTrack)object0), null, ((AdaptiveVideoTrack)object0).getVideoProfile() == videoProfile0, 1, null));
            }
            arrayList0.addAll(arrayList1);
            this.dispatchOnChangedVideoTrackList();
        }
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
        e.super.onDroppedVideoFrames(d0, v, v1);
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
        e.super.onPlayerError(d0, exoPlaybackException0);
    }

    @Override  // s3.e
    public void onPlayerStateChanged(d d0, boolean z, int v) {
        A.checkNotNullParameter(d0, "eventTime");
        if(v == 1 || v == 4) {
            this.clear();
            this.dispatchOnChangedVideoTrackList();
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
        A.checkNotNullParameter(d0, "eventTime");
        A.checkNotNullParameter(trackGroupArray0, "trackGroups");
        A.checkNotNullParameter(t0, "trackSelections");
        this.clear();
        o o0 = this.trackSelector.getCurrentMappedTrackInfo();
        if(o0 != null) {
            int v = ExoPlayerUtils.getVideoRendererIndex(this.trackSelector);
            if(v == -1) {
                return;
            }
            ArrayList arrayList0 = new ArrayList();
            TrackGroupArray trackGroupArray1 = o0.getTrackGroups(v);
            A.checkNotNullExpressionValue(trackGroupArray1, "mappedTrackInfo.getTrackGroups(videoRendererIndex)");
            s s0 = t0.get(v);
            int v1 = trackGroupArray1.length;
            if(v1 > 0) {
                for(int v2 = 0; v2 < v1; ++v2) {
                    TrackGroup trackGroup0 = trackGroupArray1.get(v2);
                    int v3 = trackGroup0.length;
                    for(int v4 = 0; v4 < v3; ++v4) {
                        Format format0 = trackGroup0.getFormat(v4);
                        boolean z = s0 != null && A.areEqual(s0.getSelectedFormat(), format0);
                        A.checkNotNullExpressionValue(format0, "format");
                        arrayList0.add(new Track(format0, z));
                    }
                }
            }
            if(arrayList0.size() > 1) {
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object0: arrayList0) {
                    arrayList1.add(new AdaptiveVideoTrack(this.getVideoProfile(((Track)object0).getFormat()), ((Track)object0).isSelected()));
                }
                List list0 = s0.toMutableList(s0.sortedWith(arrayList1, new com.kakao.tv.player.player.video.VideoTrackManager.onTracksChanged..inlined.sortedBy.1()));
                list0.add(0, new AdaptiveVideoTrack(VideoProfile.AUTO, false));
                this._videoTrackList.addAll(list0);
                this.dispatchOnChangedVideoTrackList();
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000E\u0010\u0003\u001A\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "M7/c", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        public final class com.kakao.tv.player.player.video.VideoTrackManager.onTracksChanged..inlined.sortedBy.1 implements Comparator {
            public com.kakao.tv.player.player.video.VideoTrackManager.onTracksChanged..inlined.sortedBy.1() {
                super();
            }

            @Override
            public final int compare(Object object0, Object object1) {
                return M7.e.compareValues(((AdaptiveVideoTrack)object0).getVideoProfile(), ((AdaptiveVideoTrack)object1).getVideoProfile());
            }
        }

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

    public final void setPlayerViewSize(int v, int v1) {
        this.playerViewSize.setWidth(v);
        this.playerViewSize.setHeight(v1);
    }

    public final void setTargetVideoProfile(VideoProfile videoProfile0) {
        A.checkNotNullParameter(videoProfile0, "targetVideoProfile");
        this.targetVideoProfile = videoProfile0;
    }
}

