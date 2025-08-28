package net.daum.android.cafe.activity.profile.view;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class s implements DialogInterface.OnClickListener {
    public final ProfileSettingViewInfoOpen b;

    public s(ProfileSettingViewInfoOpen profileSettingViewInfoOpen0) {
        super();
        this.b = profileSettingViewInfoOpen0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        this.b.e.setText(this.b.k[v]);
        this.b.m.setLdtopenlvl(((String)this.b.l.get(this.b.k[v])));
        this.b.b.getMediator().onRequestChangeUserInfoOpen(this.b.m);
        dialogInterface0.dismiss();
    }
}

