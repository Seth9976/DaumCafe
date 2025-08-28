package net.daum.android.cafe.activity.setting;

import Ib.e0;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.dao.base.TableServerType;
import net.daum.android.cafe.dao.base.a;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.external.retrofit.k;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.setting.DevMode;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class v implements DialogInterface.OnClickListener {
    public final int b;
    public final z c;

    public v(int v, z z0) {
        this.b = v;
        this.c = z0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        String[] arr_s = null;
        z z0 = this.c;
        switch(this.b) {
            case 0: {
                e0 e02 = z0.m;
                A.checkNotNull(e02);
                GeneralSettingValueItemView generalSettingValueItemView0 = e02.viewSettingDevMode;
                String[] arr_s1 = z0.t;
                if(arr_s1 == null) {
                    A.throwUninitializedPropertyAccessException("devModeArray");
                }
                else {
                    arr_s = arr_s1;
                }
                generalSettingValueItemView0.setValue(arr_s[v]);
                DevMode devMode0 = DevMode.Companion.get(v);
                SettingManager.INSTANCE.setDevMode(devMode0);
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                e0 e03 = z0.m;
                A.checkNotNull(e03);
                GeneralSettingValueItemView generalSettingValueItemView1 = e03.viewSettingTableApiUrl;
                String[] arr_s2 = z0.s;
                if(arr_s2 == null) {
                    A.throwUninitializedPropertyAccessException("tableApiUrlList");
                }
                else {
                    arr_s = arr_s2;
                }
                generalSettingValueItemView1.setValue(arr_s[v]);
                TableServerType tableServerType0 = TableServerType.Companion.get(v);
                b.INSTANCE.setTableServer(tableServerType0);
                k.INSTANCE.setBaseServerChanged(true);
                x0.showToast(z0.getActivity(), z0.getString(Z0.LabSettingFragment_table_api_url_toast, new Object[]{a.INSTANCE.getOcafeUrl()}));
                dialogInterface0.dismiss();
                return;
            }
            default: {
                try {
                    V.forceDelete(new File(SettingManager.getCustomiseFontPath()));
                }
                catch(IOException unused_ex) {
                }
                SettingManager.setCustomiseFontPath("");
                e0 e00 = z0.m;
                A.checkNotNull(e00);
                e00.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_default);
                e0 e01 = z0.m;
                A.checkNotNull(e01);
                e01.viewSettingCustomFont.setDescription(Z0.LabSettingFragment_use_customize_font_desc);
                dialogInterface0.dismiss();
            }
        }
    }
}

