package coil.request;

import com.google.common.base.z;
import k2.a;

public abstract class f {
    public static final ImageRequest.Builder animatedTransformation(ImageRequest.Builder imageRequest$Builder0, a a0) {
        return ImageRequest.Builder.setParameter$default(imageRequest$Builder0, "coil#animated_transformation", a0, null, 4, null);
    }

    public static final a animatedTransformation(t t0) {
        z.y(t0.value("coil#animated_transformation"));
        return null;
    }

    public static final U7.a animationEndCallback(t t0) {
        return (U7.a)t0.value("coil#animation_end_callback");
    }

    public static final U7.a animationStartCallback(t t0) {
        return (U7.a)t0.value("coil#animation_start_callback");
    }

    public static final ImageRequest.Builder onAnimationEnd(ImageRequest.Builder imageRequest$Builder0, U7.a a0) {
        return ImageRequest.Builder.setParameter$default(imageRequest$Builder0, "coil#animation_end_callback", a0, null, 4, null);
    }

    public static final ImageRequest.Builder onAnimationStart(ImageRequest.Builder imageRequest$Builder0, U7.a a0) {
        return ImageRequest.Builder.setParameter$default(imageRequest$Builder0, "coil#animation_start_callback", a0, null, 4, null);
    }

    public static final ImageRequest.Builder repeatCount(ImageRequest.Builder imageRequest$Builder0, int v) {
        if(v < -1) {
            throw new IllegalArgumentException(("Invalid repeatCount: " + v).toString());
        }
        return ImageRequest.Builder.setParameter$default(imageRequest$Builder0, "coil#repeat_count", v, null, 4, null);
    }

    public static final Integer repeatCount(t t0) {
        return (Integer)t0.value("coil#repeat_count");
    }
}

