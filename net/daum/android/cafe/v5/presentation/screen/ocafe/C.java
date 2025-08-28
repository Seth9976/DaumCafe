package net.daum.android.cafe.v5.presentation.screen.ocafe;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.widget.EditText;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import td.a;

public final class c implements DialogInterface.OnClickListener {
    public final EditText b;
    public final OcafeMainFragment c;

    public c(EditText editText0, OcafeMainFragment ocafeMainFragment0) {
        super();
        this.b = editText0;
        this.c = ocafeMainFragment0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        Long long0 = M.toLongOrNull(this.b.getText().toString());
        if(long0 != null) {
            Context context0 = this.c.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            a.INSTANCE.startTableHome(context0, long0.longValue());
        }
        dialogInterface0.dismiss();
    }
}

