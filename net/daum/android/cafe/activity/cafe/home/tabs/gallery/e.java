package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import java.util.List;
import net.daum.android.cafe.model.Article;

public final class e implements b {
    public final f a;

    public e(f f0) {
        super();
        this.a = f0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.tabs.gallery.b
    public void itemClick(int v, int v1) {
        Article article0 = (Article)((List)f.access$getData$p(this.a).get(v)).get(v1);
        article0.setCafeInfo(f.access$getCafeInfo$p(this.a));
        f.access$getClickListener$p(this.a).onClick(null, article0);
    }
}

