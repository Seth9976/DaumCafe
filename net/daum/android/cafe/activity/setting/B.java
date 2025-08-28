package net.daum.android.cafe.activity.setting;

import G7.j;
import Kd.c;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;
import v7.N;

public final class b implements DialogInterface.OnClickListener {
    public final int b;
    public final CafeBaseFragment c;

    public b(CafeBaseFragment cafeBaseFragment0, int v) {
        this.b = v;
        this.c = cafeBaseFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        CafeBaseFragment cafeBaseFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(dialogInterface0, "dialog");
            dialogInterface0.dismiss();
            c c0 = ((H)cafeBaseFragment0).j;
            if(c0 != null) {
                c0.show();
            }
            N.fromCallable(new D(((H)cafeBaseFragment0))).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new F(new E(((H)cafeBaseFragment0), 0), 0), new F(new E(((H)cafeBaseFragment0), 1), 1));
            return;
        }
        A.checkNotNullParameter(dialogInterface0, "dialog");
        GeneralSettingValueItemView generalSettingValueItemView0 = ((f)cafeBaseFragment0).m;
        if(generalSettingValueItemView0 != null) {
            String[] arr_s = ((f)cafeBaseFragment0).o;
            if(arr_s == null) {
                A.throwUninitializedPropertyAccessException("fontSizeList");
                arr_s = null;
            }
            generalSettingValueItemView0.setValue(arr_s[v]);
        }
        SettingManager.setArticleTitleFontSizeSetting(v);
        dialogInterface0.dismiss();
    }
}

