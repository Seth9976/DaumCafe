package Wa;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.activity.setting.SettingActivity;

public final class g implements DialogInterface.OnClickListener {
    public final int b;
    public final SelectHotplaceActivity c;

    public g(SelectHotplaceActivity selectHotplaceActivity0, int v) {
        this.b = v;
        this.c = selectHotplaceActivity0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        SelectHotplaceActivity selectHotplaceActivity0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(dialogInterface0, "innerDialog");
            dialogInterface0.dismiss();
            selectHotplaceActivity0.finish();
            return;
        }
        A.checkNotNullParameter(dialogInterface0, "innerDialog");
        dialogInterface0.dismiss();
        SettingActivity.Companion.intent(selectHotplaceActivity0).fragmentType(CafeFragmentType.HOTPLACE_NOTI_SETTING).start();
        selectHotplaceActivity0.finish();
    }
}

