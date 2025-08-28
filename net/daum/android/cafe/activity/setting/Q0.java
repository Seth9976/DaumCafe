package net.daum.android.cafe.activity.setting;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class q0 implements DialogInterface.OnClickListener {
    public final t0 b;

    public q0(t0 t00) {
        this.b = t00;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        t0 t00 = this.b;
        GeneralSettingValueItemView generalSettingValueItemView0 = t0.access$getArticleImageSize$p(t00);
        if(generalSettingValueItemView0 != null) {
            String[] arr_s = t0.access$getImageSizeList$p(t00);
            if(arr_s == null) {
                A.throwUninitializedPropertyAccessException("imageSizeList");
                arr_s = null;
            }
            generalSettingValueItemView0.setValue(arr_s[v]);
        }
        SettingManager.setArticleImageSize(v);
        dialogInterface0.dismiss();
    }
}

