package b9;

import Gd.c;
import net.daum.android.cafe.model.Articles;

public final class d implements c {
    public final e b;

    public d(e e0) {
        super();
        this.b = e0;
    }

    @Override  // Gd.c
    public String getMoreDefaultMessage() {
        return "";
    }

    @Override  // Gd.c
    public boolean hasMoreList(int v) {
        e e0 = this.b;
        Articles articles0 = e0.f;
        if(articles0 == null) {
            return false;
        }
        return e0.g ? articles0.getArticle().size() < e0.f.getTotalSize() : false;
    }

    @Override  // Gd.c
    public void more() {
        this.b.loadMoreManagementArticles();
    }
}

