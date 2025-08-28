package net.daum.android.cafe.activity.cafe.home;

import Ib.Y;
import android.content.Intent;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;

public final class f implements View.OnClickListener {
    public final int b;
    public final CafeProfileFragment c;

    public f(CafeProfileFragment cafeProfileFragment0, int v) {
        this.b = v;
        this.c = cafeProfileFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            this.c.getClass();
            Intent intent0 = new Intent(this.c.getActivity(), CafeCompanyInfoActivity.class);
            CafeDataModel cafeDataModel0 = this.c.l();
            intent0.putExtra("CAFEBIZINFO", (cafeDataModel0 == null ? null : cafeDataModel0.getCafeBizInfo()));
            this.c.startActivity(intent0);
            O o0 = this.c.getActivity();
            if(o0 != null) {
                o0.overridePendingTransition(N0.slide_in_from_right, N0.hold);
            }
            return;
        }
        t.click$default(Section.cafe, Page.cafe_profile, Layer.cafe_favorite_btn_2, null, null, null, 56, null);
        CafeProfileFragment cafeProfileFragment0 = this.c;
        Y y0 = cafeProfileFragment0.o;
        boolean z = true;
        if(y0 != null) {
            ProgressableView progressableView0 = y0.favoriteWrapper;
            if(progressableView0 != null) {
                progressableView0.setProgressing(true);
            }
        }
        k k0 = cafeProfileFragment0.n;
        if(k0 != null) {
            CafeDataModel cafeDataModel1 = cafeProfileFragment0.l();
            if(cafeDataModel1 == null || cafeDataModel1.isFavorite()) {
                z = false;
            }
            k0.setCafeFavorite(z);
        }
    }
}

