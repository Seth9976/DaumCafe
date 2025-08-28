package net.daum.android.cafe.util.setting;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class q implements a {
    public q(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((PostImageSizeConfigModel)a0));
    }

    public PhotoSize from(PostImageSizeConfigModel postImageSizeConfigModel0) {
        A.checkNotNullParameter(postImageSizeConfigModel0, "model");
        switch(p.$EnumSwitchMapping$0[postImageSizeConfigModel0.ordinal()]) {
            case 1: {
                return PhotoSize.STANDARD;
            }
            case 2: {
                return PhotoSize.ORIGIN;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final PhotoSize get(int v) {
        return PhotoSize.values()[v];
    }

    public final PhotoSize valueOfOrDefault(String s, PhotoSize photoSize0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(photoSize0, "default");
        try {
            return PhotoSize.valueOf(s);
        }
        catch(Exception unused_ex) {
            return photoSize0;
        }
    }
}

