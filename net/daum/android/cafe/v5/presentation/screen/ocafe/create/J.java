package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class j implements DialogInterface.OnClickListener {
    public final int b;

    public j(int v) {
        this.b = v;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            dialogInterface0.dismiss();
            return;
        }
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity.observeViewModel.1.invokeSuspend$lambda$1(dialogInterface0, v);
    }
}

