package net.daum.android.cafe.util;

import net.daum.android.cafe.model.Article;

public final class f {
    public f() {
        super();
    }

    // 去混淆评级： 低(40)
    public static boolean equals(Article article0, Article article1) {
        return article0 != null && article1 != null && (z.equals(article0.getGrpid(), article1.getGrpid()) || z.equals(article0.getGrpcode(), article1.getGrpcode())) ? article0.getDataid() == article1.getDataid() && z.equals(article0.getFldid(), article1.getFldid()) : false;
    }
}

