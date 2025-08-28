package net.daum.android.cafe.activity.write.article.draftlist;

import A7.g;
import java.util.List;
import net.daum.android.cafe.activity.write.article.data.dto.LoadDraftListResult;

public final class l implements g {
    public final int b;
    public final m c;

    public l(m m0, int v) {
        this.b = v;
        this.c = m0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            ((Throwable)object0).printStackTrace();
            this.c.k.postValue(((Throwable)object0));
            return;
        }
        List list0 = ((LoadDraftListResult)object0).getDrafts();
        this.c.f.setValue(list0);
    }
}

