package net.daum.android.cafe.activity.setting;

import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;

public final class n0 implements View.OnClickListener {
    public final int b;
    public final t0 c;

    public n0(t0 t00, int v) {
        this.b = v;
        this.c = t00;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.c.l;
                if(generalSettingCheckBoxItemView1 != null) {
                    generalSettingCheckBoxItemView1.performClick();
                }
                return;
            }
            case 1: {
                t0 t00 = this.c;
                r0 r00 = t00.r;
                String[] arr_s = t00.t;
                if(arr_s == null) {
                    A.throwUninitializedPropertyAccessException("fontSizeList");
                    arr_s = null;
                }
                int v = SettingManager.getCommentFontSizeSetting();
                String s = t00.getResources().getString(Z0.ReadSettingFragment_comment_font_size);
                A.checkNotNullExpressionValue(s, "getString(...)");
                t00.l(r00, arr_s, v, s);
                return;
            }
            case 2: {
                t0 t01 = this.c;
                p0 p00 = t01.q;
                String[] arr_s1 = t01.t;
                if(arr_s1 == null) {
                    A.throwUninitializedPropertyAccessException("fontSizeList");
                    arr_s1 = null;
                }
                int v1 = SettingManager.getArticleFontSizeSetting();
                String s1 = t01.getResources().getString(Z0.ReadSettingFragment_article_font_size);
                A.checkNotNullExpressionValue(s1, "getString(...)");
                t01.l(p00, arr_s1, v1, s1);
                return;
            }
            case 3: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.c.i;
                if(generalSettingCheckBoxItemView2 != null) {
                    generalSettingCheckBoxItemView2.performClick();
                }
                return;
            }
            case 4: {
                t0 t02 = this.c;
                q0 q00 = t02.s;
                String[] arr_s2 = t02.u;
                if(arr_s2 == null) {
                    A.throwUninitializedPropertyAccessException("imageSizeList");
                    arr_s2 = null;
                }
                int v2 = SettingManager.getArticleImageSize();
                String s2 = t02.getResources().getString(Z0.ReadSettingFragment_article_image_size);
                A.checkNotNullExpressionValue(s2, "getString(...)");
                t02.l(q00, arr_s2, v2, s2);
                return;
            }
            case 5: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3 = this.c.o;
                if(generalSettingCheckBoxItemView3 != null) {
                    generalSettingCheckBoxItemView3.performClick();
                }
                return;
            }
            case 6: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView4 = this.c.j;
                if(generalSettingCheckBoxItemView4 != null) {
                    generalSettingCheckBoxItemView4.performClick();
                }
                return;
            }
            default: {
                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = this.c.k;
                if(generalSettingCheckBoxItemView0 != null) {
                    generalSettingCheckBoxItemView0.performClick();
                }
            }
        }
    }
}

