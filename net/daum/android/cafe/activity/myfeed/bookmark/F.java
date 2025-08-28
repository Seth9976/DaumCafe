package net.daum.android.cafe.activity.myfeed.bookmark;

import U7.l;
import android.content.Context;
import android.text.Spanned;
import android.widget.LinearLayout;
import java.util.List;
import ka.c;
import kotlin.L;
import kotlin.Triple;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class f implements l {
    public final int b;
    public final Object c;

    public f(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z = false;
        int v = -1;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                if(((ConfirmType)object0) != null) {
                    v = o.$EnumSwitchMapping$4[((ConfirmType)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        ((BookmarkFragment)object1).n(Z0.AlertDialog_confirm_title_release_invalid_item, Z0.AlertDialog_select_button_release, new j(((BookmarkFragment)object1), ((ConfirmType)object0), 0));
                        return L.INSTANCE;
                    }
                    case 2: {
                        ((BookmarkFragment)object1).n(Z0.bookmark_confirm_title_release_bookmark, Z0.AlertDialog_select_button_release, new j(((BookmarkFragment)object1), ((ConfirmType)object0), 1));
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 1: {
                LinearLayout linearLayout0 = ((BookmarkFragment)object1).getBinding().bookmarksEmpty;
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == 0) {
                    z = true;
                }
                ViewKt.setVisibleOrGone(linearLayout0, z);
                ((BookmarkFragment)object1).o(((BookmarkFragment)object1).getBinding());
                return L.INSTANCE;
            }
            case 2: {
                if(((ActionFailure)object0) != null) {
                    v = o.$EnumSwitchMapping$1[((ActionFailure)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_select_max100_items);
                        return L.INSTANCE;
                    }
                    case 2: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_add_fail_maxcount);
                        return L.INSTANCE;
                    }
                    case 3: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_add_pin_fail);
                        return L.INSTANCE;
                    }
                    case 4: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_remove_pin_fail);
                        return L.INSTANCE;
                    }
                    case 5: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.ArticleBookmark_toast_remove_fail);
                        return L.INSTANCE;
                    }
                    case 6: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.ArticleBookmark_toast_release_fail);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 3: {
                if(((PinApiSuccess)object0) != null) {
                    v = o.$EnumSwitchMapping$2[((PinApiSuccess)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_add_pin_success);
                        return L.INSTANCE;
                    }
                    case 2: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_remove_pin_success);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 4: {
                if(((DeleteApiSuccess)object0) != null) {
                    v = o.$EnumSwitchMapping$3[((DeleteApiSuccess)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        Spanned spanned0 = z.getTemplateMessage(((BookmarkFragment)object1).getContext(), Z0.bookmark_toast_deleted_article_removed, new String[]{String.valueOf(((DeleteApiSuccess)object0).getDeletedCount())});
                        x0.showToast(((BookmarkFragment)object1).getContext(), spanned0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        x0.showToast(((BookmarkFragment)object1).getContext(), Z0.ArticleBookmark_toast_released);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 5: {
                String s = (String)((Triple)object0).getFirst();
                String s1 = (String)((Triple)object0).getSecond();
                String s2 = (String)((Triple)object0).getThird();
                Context context0 = ((BookmarkFragment)object1).getContext();
                if(context0 != null) {
                    CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.ARTICLE).grpCode(s).fldId(s1).dataId(s2).resultLaunch(((BookmarkFragment)object1).s);
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((List)object0));
                ((c)object1).submitHasTags(!((List)object0).isEmpty());
                return L.INSTANCE;
            }
        }
    }
}

