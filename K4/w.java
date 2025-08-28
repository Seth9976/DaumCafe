package k4;

import android.view.Surface;
import com.google.android.exoplayer2.Format;
import v3.d;

public interface w {
    default void onDroppedFrames(int v, long v1) {
    }

    default void onRenderedFirstFrame(Surface surface0) {
    }

    default void onVideoDecoderInitialized(String s, long v, long v1) {
    }

    default void onVideoDisabled(d d0) {
    }

    default void onVideoEnabled(d d0) {
    }

    default void onVideoInputFormatChanged(Format format0) {
    }

    default void onVideoSizeChanged(int v, int v1, int v2, float f) {
    }
}

