package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;

public final class d implements DialogInterface.OnClickListener {
    public final int b;
    public final OtableModifyFragment c;

    public d(OtableModifyFragment otableModifyFragment0, int v) {
        this.b = v;
        this.c = otableModifyFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        OtableModifyFragment otableModifyFragment0 = this.c;
        if(this.b != 0) {
            otableModifyFragment0.k();
            dialogInterface0.dismiss();
            return;
        }
        switch(v) {
            case 0: {
                w.startPickPhoto$default(((w)otableModifyFragment0.t.getValue()), 0, 0, KeditorServiceDomain.TABLE, true, 0.0f, null, 35, null);
                break;
            }
            case 1: {
                otableModifyFragment0.n().requestRandomTableImage();
            }
        }
        dialogInterface0.dismiss();
    }
}

