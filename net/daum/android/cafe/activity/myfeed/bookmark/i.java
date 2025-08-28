package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.b;
import G1.o;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import androidx.fragment.app.I0;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import ya.l;
import ya.m;

public final class i implements b, o, c, I0 {
    public final int b;
    public final BookmarkFragment c;

    public i(BookmarkFragment bookmarkFragment0, int v) {
        this.b = v;
        this.c = bookmarkFragment0;
        super();
    }

    @Override  // A7.b
    public void accept(Object object0, Object object1) {
        l l0 = m.builder();
        A.checkNotNull(((List)object0));
        l l1 = l0.tagBookmarkArray(((TagBookmark[])((List)object0).toArray(new TagBookmark[0])));
        A.checkNotNull(((Boolean)object1));
        l1.isNeedToTag(((Boolean)object1).booleanValue()).build().show(this.c.getParentFragmentManager(), m.TAG);
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        BookmarkFragment bookmarkFragment0 = this.c;
        if(this.b != 1) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null && intent0.getBooleanExtra("RELOAD_ARTICLE_LIST", false)) {
                BookmarkViewModel.loadInit$default(bookmarkFragment0.m(), null, 1, null);
            }
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent1 = ((ActivityResult)object0).getData();
            if(intent1 != null) {
                Bookmark bookmark0 = (Bookmark)y.getSerializableExtraCompat(intent1, "bookmark", Bookmark.class);
                if(bookmark0 != null) {
                    bookmarkFragment0.m().updateBookmark(bookmark0);
                    BookmarkViewModel.loadTags$default(bookmarkFragment0.m(), null, 1, null);
                }
            }
        }
    }

    @Override  // androidx.fragment.app.I0
    public void onFragmentResult(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "<unused var>");
        A.checkNotNullParameter(bundle0, "result");
        TagBookmark tagBookmark0 = (TagBookmark)y.getParcelableCompat(bundle0, "TAG_BOOKMARK", TagBookmark.class);
        if(tagBookmark0 != null) {
            this.c.m().onClickTag(tagBookmark0);
        }
    }

    @Override  // G1.o
    public void onRefresh() {
        this.c.m().reloadFirstPage();
    }
}

