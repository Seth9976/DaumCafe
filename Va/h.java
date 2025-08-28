package va;

import Qb.m;
import Qb.z;
import android.content.Context;
import android.text.Spanned;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.l;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.g0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;
import net.daum.android.cafe.widget.FavoriteButton;
import r0.e;
import ua.f;

public final class h extends z1 {
    public static final int $stable = 8;
    public final f b;
    public View c;
    public ImageView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public View i;
    public View j;
    public View k;
    public View l;
    public FavoriteButton m;
    public final Context n;
    public g o;

    public h(View view0, f f0) {
        A.checkNotNullParameter(view0, "itemView");
        A.checkNotNullParameter(f0, "listener");
        super(view0);
        this.b = f0;
        View view1 = view0.findViewById(T0.item_my_cafe_layout_content);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.c = view1;
        View view2 = view0.findViewById(T0.item_my_cafe_image);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.ImageView");
        this.d = (ImageView)view2;
        View view3 = view0.findViewById(T0.item_my_cafe_text_title);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        this.e = (TextView)view3;
        View view4 = view0.findViewById(T0.item_my_cafe_text_sub_title);
        A.checkNotNull(view4, "null cannot be cast to non-null type android.widget.TextView");
        this.f = (TextView)view4;
        View view5 = view0.findViewById(T0.item_my_cafe_text_sub_title_user_role);
        A.checkNotNull(view5, "null cannot be cast to non-null type android.widget.TextView");
        this.h = (TextView)view5;
        View view6 = view0.findViewById(T0.item_my_cafe_text_sub_title_user_role_margin);
        A.checkNotNull(view6, "null cannot be cast to non-null type android.widget.TextView");
        this.g = (TextView)view6;
        View view7 = view0.findViewById(T0.item_my_cafe_text_sub_title_check_plan);
        A.checkNotNullExpressionValue(view7, "findViewById(...)");
        this.i = view7;
        View view8 = view0.findViewById(T0.item_my_cafe_text_sub_title_checking);
        A.checkNotNullExpressionValue(view8, "findViewById(...)");
        this.j = view8;
        View view9 = view0.findViewById(T0.item_my_cafe_text_sub_title_chat);
        A.checkNotNullExpressionValue(view9, "findViewById(...)");
        this.k = view9;
        View view10 = view0.findViewById(T0.item_my_cafe_text_sub_title_sleep);
        A.checkNotNullExpressionValue(view10, "findViewById(...)");
        this.l = view10;
        View view11 = view0.findViewById(T0.item_my_cafe_button_favorite);
        A.checkNotNull(view11, "null cannot be cast to non-null type net.daum.android.cafe.widget.FavoriteButton");
        this.m = (FavoriteButton)view11;
        this.n = this.itemView.getContext();
    }

    public final void bind(Cafe cafe0, boolean z) {
        A.checkNotNullParameter(cafe0, "item");
        String s = c.convertImageSize(cafe0.getIconImage(), new net.daum.android.cafe.image.g(150, 150));
        m.loadBitmap$default(this.d, s, z.Companion.getProfileCircleIcon(), null, null, 12, null);
        this.d.setOnClickListener(new s(this, cafe0, z));
        FavoriteButton favoriteButton0 = this.m;
        UnSubscribed favoriteState$Favorite$UnSubscribed0 = cafe0.isFavorite() ? UnSubscribed.INSTANCE : None.INSTANCE;
        favoriteButton0.setState(favoriteState$Favorite$UnSubscribed0);
        ViewKt.onClick$default(this.m, 0L, 0, false, false, false, new j(6, this, cafe0), 0x1F, null);
        this.setContent(cafe0, z);
        this.e.setText(cafe0.getEscapedGrpname());
        g0 g00 = new g0(this.n);
        if(net.daum.android.cafe.util.z.isNotEmpty(cafe0.getRegdttm())) {
            try {
                g00.addText(K.formatTimeline(this.itemView.getContext(), K.parseYYYYMMddHHmmss(cafe0.getRegdttm())));
            }
            catch(Exception exception0) {
                g00.addText("-");
                exception0.printStackTrace();
            }
        }
        else {
            g00.addText("-");
        }
        String s1 = g00.build().toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        this.o = new g(s1, cafe0.isNewflag());
        g00.addNewBadge(Boolean.valueOf(cafe0.isNewflag()));
        this.f.setText(g00.build());
        String s2 = "";
        if(A.areEqual("MANAGER", cafe0.getMemberRole())) {
            this.h.setText(Z0.MyCafeItemView_manager);
            this.g.setText(Z0.center_dot);
            this.g.setVisibility(0);
        }
        else if(A.areEqual("OWNER", cafe0.getMemberRole())) {
            this.h.setText(Z0.MyCafeItemView_owner);
            this.g.setText(Z0.center_dot);
            this.g.setVisibility(0);
        }
        else {
            this.h.setText("");
            this.g.setVisibility(8);
        }
        this.setSubTitleCafeState(cafe0);
        Spanned spanned0 = cafe0.getEscapedGrpname();
        String s3 = null;
        if(cafe0.isFavorite()) {
            s2 = (this.n == null ? null : this.n.getString(Z0.acc_is_favorite_on)) + ",";
        }
        g g0 = this.o;
        if(g0 != null) {
            s3 = g0.toContentDescription(this.n);
        }
        CharSequence charSequence0 = this.h.getText();
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(this.c, G.getOrCreateKotlinClass(Button.class), null, null, null, h0.listOf(new l[]{new l(e.accessibility_custom_action_0, Z0.acc_move_to_detail, new va.f(this, 0)), new l(e.accessibility_custom_action_1, (cafe0.isFavorite() ? Z0.acc_toggle_favorite_unset : Z0.acc_toggle_favorite_set), new va.f(this, 1))}), null, 46, null);
        this.c.setContentDescription(spanned0 + "," + " " + s2 + " " + s3 + " " + charSequence0);
    }

    public final View getBadgeChat() {
        return this.k;
    }

    public final View getBadgeCheck() {
        return this.j;
    }

    public final View getBadgeCheckPlan() {
        return this.i;
    }

    public final View getBadgeSleep() {
        return this.l;
    }

    public final View getContent() {
        return this.c;
    }

    public final FavoriteButton getFavorite() {
        return this.m;
    }

    public final ImageView getImage() {
        return this.d;
    }

    public final f getListener() {
        return this.b;
    }

    public final TextView getSubTitle() {
        return this.f;
    }

    public final TextView getTitle() {
        return this.e;
    }

    public final TextView getUserRole() {
        return this.h;
    }

    public final TextView getUserRoleMargin() {
        return this.g;
    }

    public final void setBadgeChat(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.k = view0;
    }

    public final void setBadgeCheck(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.j = view0;
    }

    public final void setBadgeCheckPlan(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.i = view0;
    }

    public final void setBadgeSleep(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.l = view0;
    }

    public final void setContent(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.c = view0;
    }

    public final void setContent(Cafe cafe0, boolean z) {
        A.checkNotNullParameter(cafe0, "item");
        ViewKt.onClick$default(this.c, 0L, 0, false, false, false, new Tc.e(this, cafe0, z, 4), 0x1F, null);
    }

    public final void setFavorite(FavoriteButton favoriteButton0) {
        A.checkNotNullParameter(favoriteButton0, "<set-?>");
        this.m = favoriteButton0;
    }

    public final void setImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "<set-?>");
        this.d = imageView0;
    }

    public final void setSubTitle(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.f = textView0;
    }

    public final void setSubTitleCafeState(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "item");
        int v = 8;
        this.k.setVisibility((cafe0.isChatting() ? 0 : 8));
        this.j.setVisibility((cafe0.isChecking() ? 0 : 8));
        this.i.setVisibility((cafe0.hasCheckPlan() ? 0 : 8));
        View view0 = this.l;
        if(cafe0.isSleeping()) {
            v = 0;
        }
        view0.setVisibility(v);
    }

    public final void setTitle(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.e = textView0;
    }

    public final void setUserRole(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.h = textView0;
    }

    public final void setUserRoleMargin(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.g = textView0;
    }
}

