package e9;

import net.daum.android.cafe.model.Article;
import y9.d;

public final class e implements d {
    public final g a;

    public e(g g0) {
        super();
        this.a = g0;
    }

    @Override  // y9.d
    public void onRemove(Article article0) {
        this.a.j.removeItem(article0);
    }

    @Override  // y9.d
    public void onUpdate(Article article0, Article article1) {
        this.a.j.updateItem(article0, article1);
    }
}

