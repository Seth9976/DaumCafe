package va;

import Qb.m;
import Qb.z;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.j0;
import androidx.recyclerview.widget.z1;
import com.daimajia.swipe.SwipeLayout.DragEdge;
import com.daimajia.swipe.SwipeLayout.ShowMode;
import com.daimajia.swipe.SwipeLayout;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.l;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.FavoriteFolder;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.FavoriteMenu;
import r0.e;
import ua.b;

public final class d extends z1 {
    public static final int $stable = 8;
    public final b b;
    public SwipeLayout c;
    public FavoriteMenu d;
    public View e;
    public ImageView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public FavoriteButton j;

    public d(View view0, b b0) {
        A.checkNotNullParameter(view0, "itemView");
        super(view0);
        this.b = b0;
        View view1 = view0.findViewById(T0.item_my_board_swipe_layout);
        A.checkNotNull(view1, "null cannot be cast to non-null type com.daimajia.swipe.SwipeLayout");
        this.c = (SwipeLayout)view1;
        View view2 = view0.findViewById(T0.item_my_board_favorite_menu);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.d = (FavoriteMenu)view2;
        View view3 = view0.findViewById(T0.item_my_board_layout_content);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.view.View");
        this.e = view3;
        View view4 = view0.findViewById(T0.item_my_board_image);
        A.checkNotNull(view4, "null cannot be cast to non-null type android.widget.ImageView");
        this.f = (ImageView)view4;
        View view5 = view0.findViewById(T0.item_my_board_text_title);
        A.checkNotNull(view5, "null cannot be cast to non-null type android.widget.TextView");
        this.g = (TextView)view5;
        View view6 = view0.findViewById(T0.item_my_board_text_sub_title_lastest_article);
        A.checkNotNull(view6, "null cannot be cast to non-null type android.widget.TextView");
        this.h = (TextView)view6;
        View view7 = view0.findViewById(T0.item_my_board_text_sub_title_cafe_name);
        A.checkNotNull(view7, "null cannot be cast to non-null type android.widget.TextView");
        this.i = (TextView)view7;
        View view8 = view0.findViewById(T0.item_my_board_button_favorite);
        A.checkNotNull(view8, "null cannot be cast to non-null type net.daum.android.cafe.widget.FavoriteButton");
        this.j = (FavoriteButton)view8;
        this.c.setSwipeEnabled(false);
        this.c.setShowMode(ShowMode.PullOut);
        this.c.addDrag(DragEdge.Left, this.d);
    }

    public final void bind(FavoriteFolder favoriteFolder0) {
        String s5;
        A.checkNotNullParameter(favoriteFolder0, "item");
        String s = c.convertImageSize(favoriteFolder0.getIconImage(), new g(120, 120));
        m.loadBitmap$default(this.f, s, z.Companion.getProfileCircleIcon(), null, null, 12, null);
        TextView textView0 = this.g;
        String s1 = net.daum.android.cafe.util.z.replaceFullSpaceToHalfSpace(favoriteFolder0.getFldname());
        A.checkNotNullExpressionValue(s1, "replaceFullSpaceToHalfSpace(...)");
        textView0.setText(U.fromHtml$default(s1, null, 1, null));
        u0 u00 = new u0(this.itemView.getContext());
        String s2 = favoriteFolder0.getRegdttm();
        if(!net.daum.android.cafe.util.z.isNotEmpty(s2) || A.areEqual("19700101090000", s2) || A.areEqual("00000000000000", s2)) {
            u0.addText$default(u00, "-", false, null, 6, null);
        }
        else {
            try {
                String s3 = K.formatTimeline(this.itemView.getContext(), K.parseYYYYMMddHHmmss(s2));
                A.checkNotNullExpressionValue(s3, "formatTimeline(...)");
                u0.addText$default(u00, s3, false, null, 6, null);
            }
            catch(Exception unused_ex) {
                A.checkNotNull(s2);
                u0.addText$default(u00, s2, false, null, 6, null);
            }
        }
        u0.addNewBadge$default(u00, favoriteFolder0.isNewflag(), 0, 2, null);
        this.h.setText(u00.build());
        TextView textView1 = this.i;
        String s4 = favoriteFolder0.getGrpname();
        A.checkNotNullExpressionValue(s4, "getGrpname(...)");
        textView1.setText(U.fromHtml$default(s4, null, 1, null));
        FavoriteButton favoriteButton0 = this.j;
        FavoriteState favoriteState0 = favoriteFolder0.getFavoriteState();
        A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
        favoriteButton0.setState(favoriteState0);
        this.d.setSubscribeEnabled(favoriteFolder0.getFavoriteState().isSubscribed());
        this.f.setOnClickListener(new va.b(this, favoriteFolder0, 0));
        this.d.setOnClickListener(new va.c(this, favoriteFolder0));
        this.j.setOnClickListener(new va.b(this, favoriteFolder0, 1));
        this.e.setOnClickListener(new va.b(this, favoriteFolder0, 2));
        j.applyAccessibilityInfo$default(this.e, G.getOrCreateKotlinClass(Button.class), null, null, null, h0.listOf(new l[]{new l(e.accessibility_custom_action_0, Z0.acc_move_to_cafe, new a(this, 0)), new l(e.accessibility_custom_action_1, Z0.acc_move_to_board, new a(this, 1)), new l(e.accessibility_custom_action_2, Z0.acc_favorite_unfold, new a(this, 2))}), null, 46, null);
        View view0 = this.e;
        CharSequence charSequence0 = this.g.getText();
        CharSequence charSequence1 = this.h.getText();
        CharSequence charSequence2 = this.i.getText();
        Context context0 = this.e.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        if(favoriteFolder0.getFavoriteState().isSubscribed()) {
            s5 = j0.p(context0.getString(Z0.acc_is_favorite_on), ", ", context0.getString(Z0.acc_is_subscribe_on));
        }
        else {
            s5 = context0.getString(Z0.acc_is_favorite_on);
            A.checkNotNull(s5);
        }
        view0.setContentDescription(charSequence0 + ", " + charSequence1 + ", " + charSequence2 + ", " + s5);
    }

    public final View getContent() {
        return this.e;
    }

    public final FavoriteButton getFavorite() {
        return this.j;
    }

    public final FavoriteMenu getFavoriteMenu() {
        return this.d;
    }

    public final ImageView getImage() {
        return this.f;
    }

    public final b getListener() {
        return this.b;
    }

    public final TextView getSubTitleCafeName() {
        return this.i;
    }

    public final TextView getSubTitleTime() {
        return this.h;
    }

    public final SwipeLayout getSwipeLayout() {
        return this.c;
    }

    public final TextView getTitle() {
        return this.g;
    }

    public final void setContent(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.e = view0;
    }

    public final void setFavorite(FavoriteButton favoriteButton0) {
        A.checkNotNullParameter(favoriteButton0, "<set-?>");
        this.j = favoriteButton0;
    }

    public final void setFavoriteMenu(FavoriteMenu favoriteMenu0) {
        A.checkNotNullParameter(favoriteMenu0, "<set-?>");
        this.d = favoriteMenu0;
    }

    public final void setImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "<set-?>");
        this.f = imageView0;
    }

    public final void setSubTitleCafeName(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.i = textView0;
    }

    public final void setSubTitleTime(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.h = textView0;
    }

    public final void setSwipeLayout(SwipeLayout swipeLayout0) {
        A.checkNotNullParameter(swipeLayout0, "<set-?>");
        this.c = swipeLayout0;
    }

    public final void setTitle(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.g = textView0;
    }
}

