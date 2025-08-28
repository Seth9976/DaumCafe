package ya;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import net.daum.android.cafe.model.bookmark.TagBookmark;

public final class h implements View.OnClickListener {
    public final k b;

    public h(k k0) {
        super();
        this.b = k0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        TagBookmark tagBookmark0 = null;
        view0.getId();
        String s = ((TextView)view0).getText().toString();
        k k0 = this.b;
        for(Object object0: k0.j) {
            TagBookmark tagBookmark1 = (TagBookmark)object0;
            if(tagBookmark1.getTagString().equals(s)) {
                tagBookmark0 = tagBookmark1;
                break;
            }
        }
        if(tagBookmark0.isAdded()) {
            ((c)k0.h).removeBookmarkTag(tagBookmark0);
        }
        else {
            ((c)k0.h).addBookmarkTag(tagBookmark0);
        }
        k0.b();
    }
}

