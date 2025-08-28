package net.daum.android.cafe.activity.image;

import android.content.Context;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.image.ImageItem;

public final class f {
    public f(s s0) {
        super();
    }

    public final g intent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new g(context0);
    }

    public final void start(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "imageUrl");
        this.start(context0, new ImageItem(s));
    }

    public final void start(Context context0, ImageItem imageItem0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(imageItem0, "imageItem");
        this.intent(context0).imageItems(h0.arrayListOf(new ImageItem[]{imageItem0})).start();
    }
}

