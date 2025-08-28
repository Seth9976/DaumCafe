package net.daum.android.cafe.v5.presentation.screen.otable.details;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.v5.presentation.model.TableType;

public final class d implements DialogInterface.OnClickListener {
    public final int b;
    public final OtableDetailsFragment c;

    public d(OtableDetailsFragment otableDetailsFragment0, int v) {
        this.b = v;
        this.c = otableDetailsFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        OtableDetailsFragment otableDetailsFragment0 = this.c;
        if(this.b != 0) {
            if(v == 0) {
                otableDetailsFragment0.n().changeTableType(TableType.Personal);
            }
            else {
                otableDetailsFragment0.n().changeTableType(TableType.Public);
            }
            dialogInterface0.dismiss();
            return;
        }
        otableDetailsFragment0.n().close();
        dialogInterface0.dismiss();
    }
}

