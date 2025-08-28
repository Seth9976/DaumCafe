package zb;

import net.daum.android.cafe.activity.write.article.data.dto.BoardInfoWithTemplate;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleForUpdate;
import net.daum.android.cafe.model.write.WritableBoardListResult;

public interface c {
    void failedWriteWithSpam(String arg1);

    void finishWrite();

    void finishWriteActivityWithSuccess(Article arg1);

    void initCafeBoardList(WritableBoardListResult arg1);

    void initFormsFromArticleForUpdate(ArticleForUpdate arg1);

    void resultArticleTemplateBoard(BoardInfoWithTemplate arg1);

    void retryWriteArticle();
}

