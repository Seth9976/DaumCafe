package net.daum.android.cafe.v5.presentation.screen.otable;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.setting.SettingActivity;

public final class d implements DialogInterface.OnClickListener {
    public final OcafeFavoriteEventHandler b;

    public d(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        super();
        this.b = ocafeFavoriteEventHandler0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        SettingActivity.Companion.intent(this.b.b).fragmentType(CafeFragmentType.NOTI_SETTING).start();
        dialogInterface0.dismiss();
    }
}

