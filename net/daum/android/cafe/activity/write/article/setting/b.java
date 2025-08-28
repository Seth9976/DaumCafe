package net.daum.android.cafe.activity.write.article.setting;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ArrayAdapter;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.d0;
import xd.m;

public final class b implements View.OnClickListener {
    public final int b;
    public final SettingWriteActivity c;

    public b(SettingWriteActivity settingWriteActivity0, int v) {
        this.b = v;
        this.c = settingWriteActivity0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        SettingWriteActivity settingWriteActivity0 = this.c;
        switch(this.b) {
            case 0: {
                if(view0.isEnabled()) {
                    String[] arr_s1 = settingWriteActivity0.getResources().getStringArray(P0.notice_type);
                    A.checkNotNullExpressionValue(arr_s1, "getStringArray(...)");
                    List list0 = b0.toMutableList(arr_s1);
                    if(settingWriteActivity0.h().getMember().isAdmin()) {
                        Member member0 = settingWriteActivity0.h().getMember();
                        if(d0.INSTANCE.hasModifyPerm(member0)) {
                            list0.remove(h0.getLastIndex(list0));
                        }
                    }
                    else {
                        list0.remove(h0.getLastIndex(list0));
                    }
                    ArrayAdapter arrayAdapter1 = new ArrayAdapter(settingWriteActivity0, V0.item_cafe_flatdialog_list, 0x1020014, list0);
                    new m(settingWriteActivity0, 0, 2, null).setTitle(Z0.setting_item_notice_title).setAdapter(arrayAdapter1, new a(settingWriteActivity0, 2)).setCancelable(true).show();
                }
                return;
            }
            case 1: {
                if(view0.isEnabled()) {
                    String[] arr_s2 = settingWriteActivity0.getResources().getStringArray(P0.open_setting);
                    A.checkNotNullExpressionValue(arr_s2, "getStringArray(...)");
                    ArrayAdapter arrayAdapter2 = new ArrayAdapter(settingWriteActivity0, V0.item_cafe_flatdialog_list, 0x1020014, arr_s2);
                    new m(settingWriteActivity0, 0, 2, null).setTitle(Z0.WriteFragment_article_info_open_setting).setAdapter(arrayAdapter2, new a(settingWriteActivity0, 1)).setCancelable(true).show();
                }
                return;
            }
            default: {
                if(view0.isEnabled()) {
                    String[] arr_s = settingWriteActivity0.getResources().getStringArray(P0.photo_size);
                    A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                    ArrayAdapter arrayAdapter0 = new ArrayAdapter(settingWriteActivity0, V0.item_cafe_flatdialog_list, 0x1020014, arr_s);
                    new m(settingWriteActivity0, 0, 2, null).setTitle(Z0.WriteFragment_article_info_photo_size).setAdapter(arrayAdapter0, new a(settingWriteActivity0, 0)).setCancelable(true).show();
                }
            }
        }
    }
}

