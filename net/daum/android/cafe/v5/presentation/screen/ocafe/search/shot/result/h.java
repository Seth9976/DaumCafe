package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.a;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;

public final class h implements DialogInterface.OnCancelListener {
    public final a b;

    public h(a a0) {
        super();
        this.b = a0;
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        this.b.invoke();
    }
}

