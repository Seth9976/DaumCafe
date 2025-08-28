package net.daum.android.cafe.activity.setting;

import Hb.g;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.model.chat.BlockUser;
import v7.N;

public final class o implements DialogInterface.OnClickListener {
    public final p b;

    public o(p p0) {
        super();
        this.b = p0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        g g0 = this.b.p;
        N n0 = this.b.h ? g0.unblockUser(this.b.r.getGrpid(), ((BlockUser)this.b.r).getTargetUserid()) : g0.setCafeBlock(this.b.r.getGrpid(), "N");
        j j0 = new j(this.b, 4);
        j j1 = new j(this.b, 5);
        this.b.o.subscribe(n0, j0, j1);
        dialogInterface0.dismiss();
    }
}

