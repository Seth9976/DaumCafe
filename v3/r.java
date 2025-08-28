package V3;

import Q3.M;
import android.net.Uri;

public interface r {
    void addListener(p arg1);

    long getInitialStartTimeUs();

    h getMasterPlaylist();

    j getPlaylistSnapshot(Uri arg1, boolean arg2);

    boolean isLive();

    boolean isSnapshotValid(Uri arg1);

    void maybeThrowPlaylistRefreshError(Uri arg1);

    void maybeThrowPrimaryPlaylistRefreshError();

    void refreshPlaylist(Uri arg1);

    void removeListener(p arg1);

    void start(Uri arg1, M arg2, q arg3);

    void stop();
}

