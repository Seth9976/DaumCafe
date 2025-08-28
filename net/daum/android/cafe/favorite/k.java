package net.daum.android.cafe.favorite;

import U7.a;
import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import xd.m;

public final class k {
    public static final int $stable;
    public static final i Companion;
    public final f a;

    static {
        k.Companion = new i(null);
        k.$stable = 8;
    }

    public k(f f0) {
        A.checkNotNullParameter(f0, "info");
        super();
        this.a = f0;
    }

    public final void checkThenAction(Context context0, a a0) {
        Integer integer1;
        Integer integer0;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onAction");
        f f0 = this.a;
        if(!(f0 instanceof FavoriteActionInfo.Cafe) && A.areEqual(f0.getAfterState(), None.INSTANCE)) {
            if(f0 instanceof net.daum.android.cafe.favorite.a) {
                integer0 = Z0.FavoriteActionTemplateForBoard_confirm_off_follow;
            }
            else if(f0 instanceof d) {
                integer0 = Z0.FavoriteActionTemplateForFriend_confirm_off_follow;
            }
            else {
                integer0 = f0 instanceof e ? Z0.FavoriteActionTemplateForOtable_confirm_off_follow : null;
            }
            if(f0 instanceof net.daum.android.cafe.favorite.a) {
                integer1 = Z0.FavoriteActionTemplateForBoard_confirm_off_follow_description;
            }
            else if(f0 instanceof d) {
                integer1 = Z0.FavoriteActionTemplateForFriend_confirm_off_follow_description;
            }
            else {
                integer1 = f0 instanceof e ? Z0.FavoriteActionTemplateForOtable_confirm_off_follow_description : null;
            }
            if(integer0 != null && integer1 != null) {
                new m(context0, 0, 2, null).setTitle(((int)integer0)).setMessage(((int)integer1)).setPositiveButton(Z0.AlertDialog_select_button_off, new g(a0)).setNegativeButton(Z0.cancel, new G(19)).show();
                return;
            }
            a0.invoke();
            return;
        }
        a0.invoke();
    }

    public final int getErrorMessageResId(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        return k.Companion.getErrorMessageResId(this.a, throwable0);
    }

    public final int getSuccessMessageResId() {
        return k.Companion.getSuccessMessageResId(this.a);
    }

    public final void sendTiara() {
        f f0 = this.a;
        if(f0 instanceof net.daum.android.cafe.favorite.a) {
            switch(j.$EnumSwitchMapping$0[((net.daum.android.cafe.favorite.a)f0).getToggleType().ordinal()]) {
                case 1: {
                    t.click$default(Section.cafe, Page.slide_menu, Layer.board_favorite_btn, null, null, null, 56, null);
                    return;
                }
                case 2: {
                    t.click$default(Section.cafe, Page.slide_menu, Layer.board_noti_btn, null, null, null, 56, null);
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(f0 instanceof e) {
            switch(j.$EnumSwitchMapping$0[((e)f0).getToggleType().ordinal()]) {
                case 1: {
                    t.click$default(Section.table, Page.slide_menu, Layer.table_favorite_btn, null, null, null, 56, null);
                    break;
                }
                case 2: {
                    t.click$default(Section.table, Page.slide_menu, Layer.table_noti_btn, null, null, null, 56, null);
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }
}

