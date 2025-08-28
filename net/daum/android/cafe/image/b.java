package net.daum.android.cafe.image;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final ImageType getType(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        ImageType[] arr_imageType = ImageType.values();
        for(int v = 0; v < arr_imageType.length; ++v) {
            ImageType imageType0 = arr_imageType[v];
            if(imageType0.hasMatchesPattern(s)) {
                return imageType0;
            }
        }
        return ImageType.NO_IMAGE;
    }
}

