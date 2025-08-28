package net.daum.android.cafe.activity.image;

import F9.r;
import Ib.B1;
import Qb.m;
import Qb.z;
import U7.l;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.image.ImageViewerItem;

public final class w extends z1 {
    public static final int $stable;
    public static final v Companion;
    public final B1 b;
    public final l c;

    static {
        w.Companion = new v(null);
        w.$stable = 8;
    }

    public w(B1 b10, l l0) {
        A.checkNotNullParameter(b10, "binding");
        A.checkNotNullParameter(l0, "onClick");
        super(b10.getRoot());
        this.b = b10;
        this.c = l0;
    }

    public final void bind(ImageViewerItem imageViewerItem0, int v, boolean z) {
        A.checkNotNullParameter(imageViewerItem0, "item");
        A.checkNotNullExpressionValue(this.b.vSelector, "vSelector");
        this.b.vSelector.setVisibility((z ? 0 : 8));
        this.b.vSelectorBackground.setAlpha((z ? 0.5f : 0.0f));
        A.checkNotNullExpressionValue(this.b.ivImage, "ivImage");
        z z1 = new z().thumbnail(imageViewerItem0.getStopThumbURL()).placeholder(S0.img_placeholder_viewer);
        m.loadImage$default(this.b.ivImage, imageViewerItem0.getThumbURL(), z1, null, null, null, 28, null);
        A.checkNotNullExpressionValue(this.b.ivImage, "ivImage");
        u u0 = new u(this, v, 0);
        ViewKt.onClick$default(this.b.ivImage, 0L, 0, false, false, false, u0, 0x1F, null);
        r r0 = new r(this, 3);
        this.b.ivImage.setOnTouchListener(r0);
    }
}

