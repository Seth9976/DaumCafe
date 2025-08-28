package Qb;

import kotlin.jvm.internal.s;

public final class x {
    public x(s s0) {
        super();
    }

    public final z getArticleThumbnail() {
        return this.getBorderCrop().placeholder112();
    }

    public final z getBorderCircle() {
        return z.border$default(new z().circleCrop(), 0.0f, 0, false, 7, null);
    }

    public final z getBorderCrop() {
        return z.border$default(new z().centerCrop(), 0.0f, 0, false, 7, null);
    }

    public final z getBorderCropKeepRatio() {
        return z.border$default(new z().centerCrop(), 0.0f, 0, false, 3, null);
    }

    public final z getProfileCircleIcon() {
        return this.getBorderCircle().placeholderCircle98();
    }

    public final z getProfileRoundedIcon() {
        return z.rounded$default(this.getBorderCrop().placeholder98(), 0.0f, 0, false, 7, null);
    }
}

