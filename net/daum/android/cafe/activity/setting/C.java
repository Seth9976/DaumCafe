package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import db.o;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import xd.m;

public final class c implements View.OnClickListener {
    public final int b;
    public final f c;

    public c(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        f f0 = this.c;
        switch(this.b) {
            case 0: {
                b b0 = new b(f0, 0);
                String[] arr_s = f0.o;
                if(arr_s == null) {
                    A.throwUninitializedPropertyAccessException("fontSizeList");
                    arr_s = null;
                }
                int v = SettingManager.getArticleTitleFontSizeSetting();
                String s = f0.getString(Z0.BoardSettingFragment_article_title_font_size);
                A.checkNotNullExpressionValue(s, "getString(...)");
                Context context0 = f0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                m m0 = new m(context0, 0, 2, null).setTitle(s);
                db.m m1 = new db.m();
                m1.initialize(f0.getActivity(), o.getBuilder());
                m1.setItem(arr_s);
                m1.setSelectedPosition(v);
                m0.setAdapter(m1, b0).show();
                return;
            }
            case 1: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = f0.k;
                if(generalSettingCheckBoxItemView1 != null) {
                    generalSettingCheckBoxItemView1.performClick();
                }
                return;
            }
            case 2: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = f0.j;
                if(generalSettingCheckBoxItemView2 != null) {
                    generalSettingCheckBoxItemView2.performClick();
                }
                return;
            }
            case 3: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3 = f0.l;
                if(generalSettingCheckBoxItemView3 != null) {
                    generalSettingCheckBoxItemView3.performClick();
                }
                return;
            }
            default: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = f0.i;
                if(generalSettingCheckBoxItemView0 != null) {
                    generalSettingCheckBoxItemView0.performClick();
                }
            }
        }
    }
}

