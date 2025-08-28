package net.daum.android.cafe.activity.write.article;

import Ab.v;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import xd.m;

public final class w implements v {
    public final CafeWriteArticleActivity b;

    public w(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = cafeWriteArticleActivity0;
    }

    @Override  // Ab.v
    public void finishWrite() {
        this.b.finish();
    }

    @Override  // Ab.v
    public void setTempWriteArticleCount(int v) {
        this.b.l().setHasOldDraftArticles(v > 0);
    }

    @Override  // Ab.v
    public void tempWriteArticleInit(WriteArticleEntity writeArticleEntity0) {
        new m(this.b, 0, 2, null).setTitle(Z0.TempWriteManager_dialog_title_load_old_temp_article).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.write.article.m(writeArticleEntity0, this.b, 4)).setNegativeButton(Z0.cancel, new G(10)).show();
    }
}

