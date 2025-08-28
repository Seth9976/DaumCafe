package net.daum.android.cafe.activity.myhome;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Cafe;
import ua.f;

public final class t implements f {
    public final u a;

    public t(u u0) {
        super();
        this.a = u0;
    }

    @Override  // ua.f
    public void onClickCafeImage(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "item");
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).grpCode(cafe0.getGrpcode()).navigationTitle(cafe0.getGrpname()).start();
    }

    @Override  // ua.f
    public void onClickCafeLayout(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "item");
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).grpCode(cafe0.getGrpcode()).navigationTitle(cafe0.getGrpname()).start();
    }

    @Override  // ua.f
    public void onClickErrorSearchButton() {
        Context context0 = this.a.getContext();
        Intent intent0 = SearchActivity.Companion.newIntent(context0);
        this.a.startActivity(intent0);
    }

    @Override  // ua.f
    public void onEditClick(int v) {
        net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_cafe, Layer.order_edit_btn, null, null, null, 56, null);
        u.access$getEditMyCafeResult$p(this.a).launch(new Intent(this.a.getContext(), EditMyCafeActivity.class));
    }

    @Override  // ua.f
    public void onToggleFavorite(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        this.a.onRequestCafeFavoriteAction(cafe0);
    }
}

