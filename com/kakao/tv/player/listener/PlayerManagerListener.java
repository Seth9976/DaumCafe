package com.kakao.tv.player.listener;

import com.google.android.exoplayer2.ExoPlaybackException;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000B\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00052\u0006\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J!\u0010\u0011\u001A\u00020\u00022\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\u0006\u0010\u0010\u001A\u00020\u0005H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0004J\u000F\u0010\u0014\u001A\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u000F\u0010\u0015\u001A\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004J\'\u0010\u001A\u001A\u00020\u00022\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u00162\u0006\u0010\u0019\u001A\u00020\u0016H&¢\u0006\u0004\b\u001A\u0010\u001BJ\u001F\u0010\u001C\u001A\u00020\u00022\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0019\u001A\u00020\u0016H&¢\u0006\u0004\b\u001C\u0010\u001DJ\u001D\u0010!\u001A\u00020\u00022\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EH&¢\u0006\u0004\b!\u0010\"J\u001D\u0010%\u001A\u00020\u00022\f\u0010$\u001A\b\u0012\u0004\u0012\u00020#0\u001EH&¢\u0006\u0004\b%\u0010\"¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/listener/PlayerManagerListener;", "", "Lkotlin/L;", "onRenderedFirstFrame", "()V", "", "width", "height", "unappliedRotationDegrees", "", "pixelWidthHeightRatio", "onVideoSizeChanged", "(IIIF)V", "onPrepared", "Lcom/google/android/exoplayer2/ExoPlaybackException;", "error", "extra", "onPlayerError", "(Lcom/google/android/exoplayer2/ExoPlaybackException;I)V", "onCompletion", "onStartBuffering", "onStopBuffering", "", "currentPosition", "bufferedPosition", "duration", "onMediaTime", "(JJJ)V", "onUpdateDebugText", "(JJ)V", "", "", "subtitleList", "onChangedSubtitleList", "(Ljava/util/List;)V", "Lcom/kakao/tv/player/player/video/VideoTrack;", "videoTrackList", "onChangedVideoTrackList", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface PlayerManagerListener {
    void onChangedSubtitleList(List arg1);

    void onChangedVideoTrackList(List arg1);

    void onCompletion();

    void onMediaTime(long arg1, long arg2, long arg3);

    void onPlayerError(ExoPlaybackException arg1, int arg2);

    void onPrepared();

    void onRenderedFirstFrame();

    void onStartBuffering();

    void onStopBuffering();

    void onUpdateDebugText(long arg1, long arg2);

    void onVideoSizeChanged(int arg1, int arg2, int arg3, float arg4);
}

