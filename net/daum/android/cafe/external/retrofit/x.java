package net.daum.android.cafe.external.retrofit;

import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.BasicInfoRequestResult;
import net.daum.android.cafe.model.RequestResult;

public final class x {
    public x() {
        super();
    }

    public static Object validate(Object object0) {
        if(object0 instanceof BasicInfoRequestResult) {
            if(((BasicInfoRequestResult)object0).hasExceptionCode()) {
                throw new NestedCafeException(((BasicInfoRequestResult)object0));
            }
            if(!((BasicInfoRequestResult)object0).isResultOk()) {
                throw ((BasicInfoRequestResult)object0).getException();
            }
        }
        if(object0 instanceof RequestResult) {
            if(((RequestResult)object0).hasExceptionCode()) {
                throw new NestedCafeException(((RequestResult)object0));
            }
            if(!((RequestResult)object0).isResultOk()) {
                throw ((RequestResult)object0).getException();
            }
        }
        return object0;
    }
}

