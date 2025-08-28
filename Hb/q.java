package Hb;

import net.daum.android.cafe.model.write.WriteArticleEntity;
import re.a;
import re.k;
import re.o;
import v7.N;

public interface q {
    @k({"Connection: Keep-Alive", "Referer: /internal_write"})
    @o("v1/article/insert")
    N createArticle(@a WriteArticleEntity arg1);

    @k({"Connection: Keep-Alive", "Referer: /internal_write"})
    @o("v1/article/modify")
    N updateArticle(@a WriteArticleEntity arg1);
}

