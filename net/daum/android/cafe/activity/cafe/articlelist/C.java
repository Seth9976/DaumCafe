package net.daum.android.cafe.activity.cafe.articlelist;

import U7.p;
import android.os.Bundle;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements p {
    public final ArticleListFragment b;

    public c(ArticleListFragment articleListFragment0) {
        super();
        this.b = articleListFragment0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((String)object0), "<unused var>");
        A.checkNotNullParameter(((Bundle)object1), "bundle");
        Serializable serializable0 = ((Bundle)object1).getSerializable("BLOCK_MAP");
        if(serializable0 != null) {
            this.b.n().updateBlockMap(((HashMap)serializable0));
        }
        return L.INSTANCE;
    }
}

