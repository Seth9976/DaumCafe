package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.external.tiara.Layer;

public final class i implements DialogInterface.OnClickListener {
    public final int b;
    public final Object c;

    public i(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity.observeViewModel.1.invokeSuspend$lambda$0(((OcafeCreateOtableActivity)object0), dialogInterface0, v);
                return;
            }
            case 1: {
                dialogInterface0.dismiss();
                ((OcafeCreateOtableActivity)object0).finish();
                return;
            }
            default: {
                switch(v) {
                    case 0: {
                        w.startPickPhoto$default(((w)((OcafeCreateOtableStep2InputInfoFragment)object0).x.getValue()), 0, 0, KeditorServiceDomain.TABLE, true, 0.0f, null, 35, null);
                        CafeBaseFragment.clickCode$default(((OcafeCreateOtableStep2InputInfoFragment)object0), Layer.camera_picker_btn, null, null, null, 14, null);
                        break;
                    }
                    case 1: {
                        ((OcafeCreateOtableStep2InputInfoFragment)object0).p().fetchTableRandomProfileImage();
                        CafeBaseFragment.clickCode$default(((OcafeCreateOtableStep2InputInfoFragment)object0), Layer.camera_random_btn, null, null, null, 14, null);
                    }
                }
                dialogInterface0.dismiss();
            }
        }
    }
}

