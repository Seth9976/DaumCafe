package net.daum.android.cafe.v5.presentation.screen.ocafe;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.v5.data.repository.I;

public final class x implements DialogInterface.OnClickListener {
    public final int b;
    public final I c;

    public x(I i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            OcafeUserStatusEventCollector.connectUserStatusEvent.5.invokeSuspend$lambda$1(this.c, dialogInterface0, v);
            return;
        }
        OcafeUserStatusEventCollector.connectUserStatusEvent.5.invokeSuspend$lambda$0(this.c, dialogInterface0, v);
    }
}

