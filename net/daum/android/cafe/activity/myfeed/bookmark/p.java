package net.daum.android.cafe.activity.myfeed.bookmark;

import ka.d;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class p implements d {
    public final BookmarkFragment a;

    public p(BookmarkFragment bookmarkFragment0) {
        super();
        this.a = bookmarkFragment0;
    }

    @Override  // ka.d
    public void onClickBtnChangeModeEdit() {
        this.a.m().changeEditMode();
    }

    @Override  // ka.d
    public void onClickBtnTag() {
        t.click$default(Section.top, Page.my_feed, Layer.tag_filtering_btn, null, null, null, 56, null);
        BookmarkFragment bookmarkFragment0 = this.a;
        if(bookmarkFragment0.m().isTagsEmpty()) {
            BookmarkFragment.access$showGuideTagFilterLayout(bookmarkFragment0);
            return;
        }
        bookmarkFragment0.m().loadTags(new i(bookmarkFragment0, 4));
    }

    @Override  // ka.d
    public void onClickBtnTagClear() {
        BookmarkViewModel.loadInit$default(this.a.m(), null, 1, null);
    }
}

