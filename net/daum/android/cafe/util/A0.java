package net.daum.android.cafe.util;

import android.widget.TextView;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.model.Article.SalesItemSummary;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.setting.SettingManager;

public final class a0 {
    public static final int $stable;
    public static final a0 INSTANCE;

    static {
        a0.INSTANCE = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setAttachInfoText(TextView textView0, Article article0) {
        A.checkNotNullParameter(textView0, "attachInfoText");
        A.checkNotNullParameter(article0, "item");
        Addfiles addfiles0 = article0.getAddfiles();
        boolean z = addfiles0 != null && addfiles0.isHasImage();
        boolean z1 = addfiles0 != null && addfiles0.isHasMovie();
        boolean z2 = addfiles0 != null && addfiles0.isHasPoll();
        boolean z3 = addfiles0 != null && addfiles0.isHasFile();
        SalesItemSummary article$SalesItemSummary0 = article0.getSalesItemSummary();
        boolean z4 = article$SalesItemSummary0 != null && (article$SalesItemSummary0.isSafety() || article$SalesItemSummary0.isSoldout() || article$SalesItemSummary0.isStop());
        boolean z5 = SettingManager.isAllowPreviewSetting();
        int v = Q0.type_3;
        if(z && !z5 || z1 || z2 || z3 || z4) {
            e e0 = new e(textView0.getContext());
            if(z && !z5) {
                e0.addTextIcon(Z0.ArticleListFragment_attach_photo, S0.shape_rectangle_solid_white_stroke_line2, v);
                e0.addSpace();
            }
            if(z1) {
                e0.addTextIcon(Z0.ArticleListFragment_attach_movie, S0.shape_rectangle_solid_white_stroke_line2, v);
                e0.addSpace();
            }
            if(z2) {
                e0.addTextIcon(Z0.ArticleListFragment_attach_poll, S0.shape_rectangle_solid_white_stroke_line2, v);
                e0.addSpace();
            }
            if(z3) {
                e0.addTextIcon(Z0.ArticleListFragment_attach_file, S0.shape_rectangle_solid_white_stroke_line2, v);
                e0.addSpace();
            }
            if(z4) {
                if(article$SalesItemSummary0 != null && article$SalesItemSummary0.isSafety()) {
                    e0.addTextIcon(Z0.ArticleView_sell_with_shield, S0.shape_rectangle_solid_white_stroke_line2, v);
                    e0.addSpace();
                }
                if(article$SalesItemSummary0 != null && article$SalesItemSummary0.isSoldout()) {
                    e0.addTextIcon(Z0.ArticleView_sell_complete, S0.shape_rectangle_solid_white_stroke_line2, v);
                    e0.addSpace();
                }
                else if(article$SalesItemSummary0 != null && article$SalesItemSummary0.isStop()) {
                    e0.addTextIcon(Z0.ArticleView_sell_abort, S0.shape_rectangle_solid_white_stroke_line2, v);
                    e0.addSpace();
                }
            }
            Pair pair0 = e0.buildWithContentDescription();
            textView0.setText(((CharSequence)pair0.getFirst()));
            textView0.setContentDescription(((CharSequence)pair0.getSecond()));
            textView0.setVisibility(0);
            return;
        }
        textView0.setVisibility(8);
    }
}

