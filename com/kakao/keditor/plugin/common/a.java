package com.kakao.keditor.plugin.common;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.EditText;

public final class a implements View.OnClickListener {
    public final EditText b;
    public final EditText c;
    public final LinkFormDialog d;
    public final boolean e;
    public final boolean f;

    public a(EditText editText0, EditText editText1, LinkFormDialog linkFormDialog0, boolean z, boolean z1) {
        super();
        this.b = editText0;
        this.c = editText1;
        this.d = linkFormDialog0;
        this.e = z;
        this.f = z1;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        LinkFormDialog.onViewCreated$lambda$4(this.b, this.c, this.d, this.e, this.f, view0);
    }
}

