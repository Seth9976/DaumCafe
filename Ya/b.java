package ya;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.bookmark.TagBookmarkResult;
import net.daum.android.cafe.util.x0;

public final class b implements g {
    public final int b;
    public final c c;

    public b(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            Throwable throwable0 = (Throwable)object0;
            x0.showToast(this.c.a.getContext(), Z0.bookmark_toast_edit_tag_fail);
            return;
        }
        TagBookmarkResult tagBookmarkResult0 = (TagBookmarkResult)object0;
        x0.showToast(this.c.a.getContext(), Z0.bookmark_toast_edit_tag_finish);
        d.l(this.c.a, true);
    }
}

