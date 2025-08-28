package w3;

import com.google.android.exoplayer2.drm.DrmSession.DrmSessionException;
import java.util.Map;

public interface n {
    public static final int STATE_ERROR = 1;
    public static final int STATE_OPENED = 3;
    public static final int STATE_OPENED_WITH_KEYS = 4;
    public static final int STATE_OPENING = 2;
    public static final int STATE_RELEASED;

    void acquire();

    DrmSession.DrmSessionException getError();

    r getMediaCrypto();

    byte[] getOfflineLicenseKeySetId();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }

    Map queryKeyStatus();

    void release();

    static void replaceSession(n n0, n n1) {
        if(n0 == n1) {
            return;
        }
        if(n1 != null) {
            n1.acquire();
        }
        if(n0 != null) {
            n0.release();
        }
    }
}

