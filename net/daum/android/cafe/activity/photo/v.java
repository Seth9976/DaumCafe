package net.daum.android.cafe.activity.photo;

import U7.l;
import kotlin.L;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class v implements l {
    public final s b;

    public v(s s0) {
        super();
        this.b = s0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "it");
        Object object0 = Result.constructor-impl(r.createFailure(new PickPhotoProcessor.FailPickPhotoException(PickerError.PICKER_ATTACH_ERROR.getCode())));
        this.b.resumeWith(object0);
    }
}

