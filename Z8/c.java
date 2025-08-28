package Z8;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.cafe.admin.ManagementArticleFragment;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;

public final class c implements b {
    public final e b;

    public c(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new c(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ManagementArticleFragment)object0));
    }

    public void injectMembers(ManagementArticleFragment managementArticleFragment0) {
        c.injectReadStateManager(managementArticleFragment0, ((ReadStateManager)this.b.get()));
    }

    public static void injectReadStateManager(ManagementArticleFragment managementArticleFragment0, ReadStateManager readStateManager0) {
        managementArticleFragment0.u = readStateManager0;
    }
}

