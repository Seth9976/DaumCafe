package jb;

import java.util.List;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public interface a {
    void onDeleteInterestArticle(InterestArticleResult arg1);

    void onFailed(ErrorLayoutType arg1);

    void onGetCafeList(List arg1);

    void onGetInterestArticleList(InterestArticleList arg1);

    void onGetMoreInterestArticleList(InterestArticleList arg1);
}

