package S9;

import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.SearchedComment;

public interface g {
    int findCommentFromLocalData(SearchedComment arg1, int arg2, boolean arg3);

    void highlight(String arg1, boolean arg2);

    void onSearchResult(Comments arg1, boolean arg2);

    void showOrHideRefreshIndicator(boolean arg1);
}

