package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.view.View.OnClickListener;
import android.view.View;

public final class a implements View.OnClickListener {
    public final int b;
    public final ImageGridCell c;
    public final int d;

    public a(ImageGridCell imageGridAdapter$ImageGridCell0, int v, int v1) {
        this.b = v1;
        this.c = imageGridAdapter$ImageGridCell0;
        this.d = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ImageGridCell.bind$lambda$3$lambda$2(this.c, this.d, view0);
            return;
        }
        ImageGridCell.bind$lambda$3$lambda$1(this.c, this.d, view0);
    }
}

