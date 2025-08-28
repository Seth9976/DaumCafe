package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.p;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class n implements p {
    public final int b;

    public n(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            A.checkNotNullParameter(((OtablePopularPost)object1), "item");
            return new c(null, null, null, null, null, null, ((OtablePopularPost)object1).getTitle(), null, null, String.valueOf(((OtablePopularPost)object1).getTableId()), ((OtablePopularPost)object1).getPostId(), null, null, null, String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
        }
        ((Integer)object0).intValue();
        A.checkNotNullParameter(((OtablePopularPost)object1), "item");
        return ((OtablePopularPost)object1).getPostId();
    }
}

