package Jd;

import Ib.j3;
import U7.p;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.favorite.FavoriteState;

public final class d extends a {
    public static final int $stable;
    public static final c Companion;
    public final FavoriteState b;
    public p c;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(j3 j30, View view0, FavoriteState favoriteState0, s s0) {
        LinearLayout linearLayout0 = j30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        this.b = favoriteState0;
        j30.favoriteIcon.setSelected(favoriteState0.isFavorite());
        boolean z = favoriteState0.isSubscribed();
        j30.notificationIcon.setSelected(z);
        Context context0 = this.getContentView().getContext();
        int v = j30.favoriteIcon.isSelected() ? Z0.FavoritePopupWindow_on_content_description : Z0.FavoritePopupWindow_off_content_description;
        j30.favoriteButton.setContentDescription(context0.getString(v));
        Context context1 = this.getContentView().getContext();
        int v1 = j30.notificationIcon.isSelected() ? Z0.FavoritePopupWindow_subscribe_on_content_description : Z0.FavoritePopupWindow_subscribe_off_content_description;
        j30.notificationButton.setContentDescription(context1.getString(v1));
        b b0 = new b(this, 0);
        j30.favoriteButton.setOnClickListener(b0);
        b b1 = new b(this, 1);
        j30.notificationButton.setOnClickListener(b1);
        Context context2 = j30.getRoot().getContext();
        A.checkNotNullExpressionValue(context2, "getContext(...)");
        this.setElevation(((float)D.getDimenToPixel(context2, R0.favorite_popup_elevation)));
    }

    public final d setOnStateChangeListener(p p0) {
        A.checkNotNullParameter(p0, "onStateChange");
        this.c = p0;
        return this;
    }
}

