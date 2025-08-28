package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

public interface c extends IInterface {
    void onCaptioningEnabledChanged(boolean arg1);

    void onEvent(String arg1, Bundle arg2);

    void onExtrasChanged(Bundle arg1);

    void onMetadataChanged(MediaMetadataCompat arg1);

    void onPlaybackStateChanged(PlaybackStateCompat arg1);

    void onQueueChanged(List arg1);

    void onQueueTitleChanged(CharSequence arg1);

    void onRepeatModeChanged(int arg1);

    void onSessionDestroyed();

    void onSessionReady();

    void onShuffleModeChanged(int arg1);

    void onShuffleModeChangedRemoved(boolean arg1);

    void onVolumeInfoChanged(ParcelableVolumeInfo arg1);
}

