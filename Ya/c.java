package ya;

import java.util.ArrayList;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.bookmark.AddTagRequest;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.util.x0;

public final class c implements j {
    public final d a;

    public c(d d0) {
        super();
        this.a = d0;
    }

    @Override  // ya.j
    public void addBookmarkTag(TagBookmark tagBookmark0) {
        d d0 = this.a;
        if(d0.i.isExistTag(tagBookmark0)) {
            x0.showToast(d0.getContext(), Z0.bookmark_toast_is_exist_tag);
            d0.h.clearInputEditTag();
            d0.h.clearFocusInEditText();
            return;
        }
        d0.i.addTagBookmark(tagBookmark0);
        d0.h.addBookmarkTags(d0.i.getTags());
    }

    @Override  // ya.j
    public void closeTagEditFragment() {
        d.l(this.a, false);
    }

    @Override  // ya.j
    public void removeBookmarkTag(TagBookmark tagBookmark0) {
        this.a.i.removeTagBookmark(tagBookmark0);
        this.a.h.addBookmarkTags(this.a.i.getTags());
        this.a.h.renderTagBookmark();
    }

    @Override  // ya.j
    public void requestSetTag() {
        ArrayList arrayList0 = new ArrayList();
        d d0 = this.a;
        for(Object object0: d0.i.getTags()) {
            arrayList0.add(((TagBookmark)object0).getTagString());
        }
        new RetrofitManager().subscribe(v.getBookmarkApi().addTagToBookmark(new AddTagRequest(d0.i.getId(), arrayList0)), new b(this, 0), new b(this, 1));
    }
}

