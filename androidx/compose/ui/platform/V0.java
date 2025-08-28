package androidx.compose.ui.platform;

import android.content.ClipData;

public final class v0 {
    public static final int $stable = 8;
    public final ClipData a;

    public v0(ClipData clipData0) {
        super();
        this.a = clipData0;
    }

    public final ClipData getClipData() {
        return this.a;
    }

    public final w0 getClipMetadata() {
        return r.toClipMetadata(this.a.getDescription());
    }
}

