package net.daum.android.cafe.v5.presentation.screen.otable.home;

import android.view.MenuItem;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.OtableBlackType;
import r.j1;
import u5.j;
import u5.p;

public final class f implements c, j1, p {
    public final OtableHomeFragment b;

    public f(OtableHomeFragment otableHomeFragment0) {
        this.b = otableHomeFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            this.b.p().refreshLatestPostList();
        }
    }

    @Override  // u5.p
    public void onConfigureTab(j j0, int v) {
        A.checkNotNullParameter(j0, "tab");
        j0.setText((v == 0 ? this.b.getString(Z0.OtableHomeFragment_tab_latest) : this.b.getString(Z0.OtableHomeFragment_tab_popular)));
        j0.setCustomView(V0.tab_52);
    }

    @Override  // r.j1
    public boolean onMenuItemClick(MenuItem menuItem0) {
        int v = menuItem0.getItemId();
        OtableHomeFragment otableHomeFragment0 = this.b;
        if(v == T0.menu_delete_join) {
            otableHomeFragment0.p().cancelJoinTable();
            return true;
        }
        if(v == T0.menu_get_black_table_type) {
            otableHomeFragment0.p().getBlackTableType();
            return true;
        }
        if(v == T0.menu_set_black_table_type_normal) {
            otableHomeFragment0.p().setBlackTableType(OtableBlackType.NORMAL);
            return true;
        }
        if(v == T0.menu_set_black_table_type_black) {
            otableHomeFragment0.p().setBlackTableType(OtableBlackType.BLACK);
            return true;
        }
        if(v == T0.menu_set_black_table_type_except_exposure) {
            otableHomeFragment0.p().setBlackTableType(OtableBlackType.EXCEPT_EXPOSURE);
            return true;
        }
        if(v == T0.menu_agree_acc_terms_cancel) {
            otableHomeFragment0.p().cancelAgreeAccTerms();
        }
        return true;
    }
}

