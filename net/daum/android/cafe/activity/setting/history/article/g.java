package net.daum.android.cafe.activity.setting.history.article;

import D9.b;
import Ib.v1;
import Qb.m;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import l9.f;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.util.z;

public final class g extends z1 {
    public static final int $stable = 8;
    public final v1 b;
    public final l c;

    public g(v1 v10, l l0) {
        A.checkNotNullParameter(v10, "binding");
        A.checkNotNullParameter(l0, "itemClickListener");
        super(v10.getRoot());
        this.b = v10;
        this.c = l0;
    }

    public final void bind(ArticleHistoryItem articleHistoryItem0) {
        A.checkNotNullParameter(articleHistoryItem0, "item");
        v1 v10 = this.b;
        String s = U.fromHtml$default(articleHistoryItem0.getTitle(), null, 1, null).toString();
        v10.itemHistoryArticleTitle.setText(s);
        String s1 = z.cutString(articleHistoryItem0.getCafeName(), 15);
        v10.itemHistoryArticleSubInfo.setText(s1 + " ・ " + z.replaceFullSpaceToHalfSpace(articleHistoryItem0.getBoardName()));
        String s2 = articleHistoryItem0.getThumbnail();
        boolean z = z.isNotEmpty(s2);
        ViewKt.setVisibleOrGone(v10.itemHistoryArticleImageThumbnail, z);
        if(z) {
            A.checkNotNullExpressionValue(v10.itemHistoryArticleImageThumbnail, "itemHistoryArticleImageThumbnail");
            String s3 = c.convertImageSize(s2, new net.daum.android.cafe.image.g(150, 150));
            Qb.z z1 = Qb.z.Companion.getArticleThumbnail();
            m.loadBitmap$default(v10.itemHistoryArticleImageThumbnail, s3, z1, null, null, 12, null);
        }
        v10.getRoot().setOnClickListener(new f(this, 25));
        v10.getRoot().setOnLongClickListener(new b(this, 5));
    }

    public final v1 getBinding() {
        return this.b;
    }
}

