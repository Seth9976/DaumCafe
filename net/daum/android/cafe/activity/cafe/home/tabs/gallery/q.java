package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import A7.g;
import U7.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.photogallery.PhotoGallery;

public final class q implements g {
    public final int b;
    public final l c;
    public final r d;

    public q(l l0, r r0) {
        this.b = 1;
        super();
        this.c = l0;
        this.d = r0;
    }

    public q(r r0, l l0) {
        this.b = 0;
        super();
        this.d = r0;
        this.c = l0;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            A.checkNotNull(((Throwable)object0));
            this.c.invoke(((Throwable)object0));
            this.d.e = false;
            return;
        }
        A.checkNotNull(((Articles)object0));
        r r0 = this.d;
        r0.getClass();
        List list0 = ((Articles)object0).getArticle();
        int v = list0.size();
        ArrayList arrayList0 = new ArrayList();
        int v1 = 1;
        for(int v2 = 0; v2 < v; v2 = v4) {
            int v3 = v1 == 0 ? 3 : 2;
            int v4 = v3 + v2 <= v ? v3 + v2 : v;
            arrayList0.add(list0.subList(v2, v4));
            v1 ^= 1;
        }
        PhotoGallery photoGallery0 = new PhotoGallery(((Articles)object0).getCafeInfo(), arrayList0);
        this.c.invoke(photoGallery0);
        r0.e = false;
        ++r0.b;
    }
}

