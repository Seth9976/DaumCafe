package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.g;
import androidx.lifecycle.X;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class z implements g {
    public final boolean b;
    public final BookmarkViewModel c;
    public final long d;
    public final g e;

    public z(boolean z, BookmarkViewModel bookmarkViewModel0, long v, g g0) {
        super();
        this.b = z;
        this.c = bookmarkViewModel0;
        this.d = v;
        this.e = g0;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ArrayList arrayList1;
        ArrayList arrayList0;
        BookmarkViewModel bookmarkViewModel0 = this.c;
        Integer integer0 = null;
        if(this.b) {
            BookmarkViewModel.loadTags$default(bookmarkViewModel0, null, 1, null);
        }
        List list0 = (List)bookmarkViewModel0.D.getValue();
        long v = this.d;
        if(list0 == null) {
            arrayList0 = null;
        }
        else {
            arrayList0 = new ArrayList();
            for(Object object1: list0) {
                Long long0 = ((Bookmark)object1).getId();
                if(long0 == null || ((long)long0) != v) {
                    arrayList0.add(object1);
                }
            }
        }
        if(arrayList0 == null || arrayList0.isEmpty()) {
            BookmarkViewModel.loadInit$default(bookmarkViewModel0, null, 1, null);
        }
        else {
            X x0 = bookmarkViewModel0.C;
            List list1 = (List)x0.getValue();
            if(list1 == null) {
                arrayList1 = null;
            }
            else {
                arrayList1 = new ArrayList();
                for(Object object2: list1) {
                    Long long1 = ((Bookmark)object2).getId();
                    if(long1 == null || ((long)long1) != v) {
                        arrayList1.add(object2);
                    }
                }
            }
            x0.postValue(arrayList1);
            bookmarkViewModel0.D.postValue(arrayList0);
            X x1 = bookmarkViewModel0.E;
            Integer integer1 = (Integer)x1.getValue();
            if(integer1 != null) {
                integer0 = (int)(((int)integer1) - 1);
            }
            x1.postValue(integer0);
        }
        g g0 = this.e;
        if(g0 != null) {
            g0.accept(((RequestResult)object0));
        }
    }
}

