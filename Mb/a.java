package mb;

import java.util.List;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.Keywords;
import net.daum.android.cafe.model.SuggestedKeywords;

public interface a {
    void onException(ExceptionCode arg1);

    void onGetBoardList(CafeInfo arg1, List arg2);

    void onGetCafeList(Cafes arg1);

    void onGetKeywords(Keywords arg1);

    void onGetSuggestKeywords(SuggestedKeywords arg1);

    void onKeywordDeleted();
}

