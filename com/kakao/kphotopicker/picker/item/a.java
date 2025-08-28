package com.kakao.kphotopicker.picker.item;

import android.view.View.OnClickListener;
import android.view.View;

public final class a implements View.OnClickListener {
    public final int b;
    public final PhotoItemView c;
    public final int d;

    public a(PhotoItemView photoItemView0, int v, int v1) {
        this.b = v1;
        this.c = photoItemView0;
        this.d = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            PhotoItemView.bind$lambda$1(this.c, this.d, view0);
            return;
        }
        PhotoItemView.bind$lambda$0(this.c, this.d, view0);
    }
}

