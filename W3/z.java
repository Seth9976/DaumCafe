package w3;

import j4.Y;
import java.util.UUID;

public final class z implements r {
    public static final boolean WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC;
    public final boolean forceAllowInsecureDecoderComponents;
    public final byte[] sessionId;
    public final UUID uuid;

    static {
        z.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC = "Amazon".equals(Y.MANUFACTURER) && ("AFTM".equals(Y.MODEL) || "AFTB".equals(Y.MODEL));
    }

    public z(UUID uUID0, byte[] arr_b, boolean z) {
        super();
        this.uuid = uUID0;
        this.sessionId = arr_b;
        this.forceAllowInsecureDecoderComponents = z;
    }
}

