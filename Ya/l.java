package ya;

import android.os.Bundle;
import java.io.Serializable;
import net.daum.android.cafe.model.bookmark.TagBookmark;

public final class l {
    public final Bundle a;

    public l() {
        super();
        this.a = new Bundle();
    }

    public m build() {
        m m0 = new m();
        m0.setArguments(this.a);
        return m0;
    }

    public l isNeedToTag(boolean z) {
        this.a.putSerializable("IS_NEED_TO_TAG", Boolean.valueOf(z));
        return this;
    }

    public l tagBookmarkArray(TagBookmark[] arr_tagBookmark) {
        this.a.putSerializable("TAG_BOOKMARK_ARRAY", ((Serializable)arr_tagBookmark));
        return this;
    }
}

