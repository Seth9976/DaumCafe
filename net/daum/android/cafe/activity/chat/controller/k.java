package net.daum.android.cafe.activity.chat.controller;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class k implements DialogInterface.OnClickListener {
    public final m b;

    public k(m m0) {
        super();
        this.b = m0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        this.b.a.reportUser();
    }
}

