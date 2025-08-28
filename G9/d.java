package g9;

import android.view.View;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.w0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.c;
import xd.m;

public final class d implements j, c {
    public final ApplyDetailFragment b;

    public d(ApplyDetailFragment applyDetailFragment0) {
        this.b = applyDetailFragment0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.c
    public void onClickButton(TabBarButton.Type tabBarButton$Type0, View view0) {
        ApplyDetailFragment applyDetailFragment0 = this.b;
        applyDetailFragment0.getClass();
        switch(g.b[tabBarButton$Type0.ordinal()]) {
            case 1: {
                t.click((applyDetailFragment0.w ? Section.level : Section.apply), Page.article_view, Layer.modify_btn);
                new m(applyDetailFragment0.getContext()).setTitle(Z0.ApplyBoard_dialog_modify_title).setNegativeButton(Z0.cancel, new e(0)).setPositiveButton(Z0.ApplyBoard_dialog_btn_modify, new b(applyDetailFragment0, 1)).setCancelable(true).show();
                return;
            }
            case 2: {
                t.click((applyDetailFragment0.w ? Section.level : Section.apply), Page.article_view, Layer.delete_btn_4);
                new m(applyDetailFragment0.getContext()).setTitle(Z0.ApplyBoard_dialog_delete_title).setNegativeButton(Z0.cancel, new e(1)).setPositiveButton(Z0.delete, new b(applyDetailFragment0, 0)).setCancelable(true).show();
            }
        }
    }

    @Override  // g9.j
    public void onClickProfileImageView(String s) {
        this.b.q.cafeGoAction(new w0(s));
    }
}

