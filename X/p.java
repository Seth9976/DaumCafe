package x;

import android.net.Uri;
import android.os.Bundle;
import g.c;
import g.e;
import java.util.List;

public final class p extends e {
    @Override  // g.e
    public Bundle extraCommand(String s, Bundle bundle0) {
        return null;
    }

    @Override  // g.e
    public boolean mayLaunchUrl(c c0, Uri uri0, Bundle bundle0, List list0) {
        return false;
    }

    @Override  // g.e
    public boolean newSession(c c0) {
        return false;
    }

    @Override  // g.e
    public boolean newSessionWithExtras(c c0, Bundle bundle0) {
        return false;
    }

    @Override  // g.e
    public int postMessage(c c0, String s, Bundle bundle0) {
        return 0;
    }

    @Override  // g.e
    public boolean receiveFile(c c0, Uri uri0, int v, Bundle bundle0) {
        return false;
    }

    @Override  // g.e
    public boolean requestPostMessageChannel(c c0, Uri uri0) {
        return false;
    }

    @Override  // g.e
    public boolean requestPostMessageChannelWithExtras(c c0, Uri uri0, Bundle bundle0) {
        return false;
    }

    @Override  // g.e
    public boolean updateVisuals(c c0, Bundle bundle0) {
        return false;
    }

    @Override  // g.e
    public boolean validateRelationship(c c0, int v, Uri uri0, Bundle bundle0) {
        return false;
    }

    @Override  // g.e
    public boolean warmup(long v) {
        return false;
    }
}

