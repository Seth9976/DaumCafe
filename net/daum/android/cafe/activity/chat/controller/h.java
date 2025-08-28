package net.daum.android.cafe.activity.chat.controller;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class h implements DialogInterface.OnClickListener {
    public final int b;
    public final m c;

    public h(m m0, int v) {
        this.b = v;
        this.c = m0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.getClass();
            dialogInterface0.dismiss();
            this.c.a.blockChat();
            return;
        }
        this.c.getClass();
        dialogInterface0.dismiss();
        this.c.a.deleteChatRoom();
    }
}

