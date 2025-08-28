package Dc;

import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;

public interface g {
    h cancelAgreeAccTerms();

    h getBlackTableType(long arg1);

    h hideUserProfile(String arg1);

    h restoreHideUserProfile(String arg1);

    h setBlackTableType(long arg1, OtableBlackRequestModel arg2);
}

