package net.daum.android.cafe.activity.myfeed.bookmark;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.Z0;

public final class e implements a {
    public final int b;
    public final Object c;

    public e(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((BookmarkFragment)object0).m().loadMore();
                return L.INSTANCE;
            }
            case 1: {
                ((BookmarkFragment)object0).m().loadMore();
                return L.INSTANCE;
            }
            case 2: {
                ((BookmarkFragment)object0).m().changeListMode();
                return L.INSTANCE;
            }
            case 3: {
                return ((BookmarkFragment)object0).getViewModelStoreOwner();
            }
            case 4: {
                ((BookmarkFragment)object0).n(Z0.bookmark_confirm_title_remove_all_invalid_bookmarks, Z0.AlertDialog_select_button_remove, new k(((BookmarkFragment)object0), 0));
                return L.INSTANCE;
            }
            case 5: {
                ((BookmarkFragment)object0).n(Z0.bookmark_confirm_title_release_selected_bookmarks, Z0.AlertDialog_select_button_release, new k(((BookmarkFragment)object0), 1));
                return L.INSTANCE;
            }
            default: {
                return net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel.1.invokeSuspend$lambda$0(((BookmarkViewModel)object0));
            }
        }
    }
}

