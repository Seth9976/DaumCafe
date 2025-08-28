package Dc;

import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;

public interface j {
    Object deleteRecentShotQuery(String arg1, d arg2);

    h getRecentShotQueries(int arg1);

    h getShotSearchResult(ShotSearchRequestModel arg1);

    Object getShotSuggestResult(String arg1, d arg2);

    Object insertOrReplaceRecentShotQuery(String arg1, d arg2);
}

