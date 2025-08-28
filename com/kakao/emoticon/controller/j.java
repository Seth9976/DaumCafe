package com.kakao.emoticon.controller;

import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;

public final class j implements View.OnClickListener {
    public final l b;

    public j(l l0) {
        super();
        this.b = l0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        c c0 = c.getInstance();
        A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
        c0.c.edit().putBoolean("normal_cp_guide_displayed", true).apply();
        l.access$hideGuideView(this.b, true);
    }
}

