package net.daum.android.cafe.activity.photo.di;

import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;
import net.daum.android.cafe.activity.photo.PickPhotoProcessor.FailPickPhotoException;
import net.daum.android.cafe.activity.photo.PickerError;
import net.daum.android.cafe.activity.photo.UploadedPhotoExtra;
import pc.i;
import pc.j;

public final class b implements i {
    public final s a;

    public b(s s0) {
        super();
        this.a = s0;
    }

    @Override  // pc.i
    public void onError(int v) {
        Object object0 = Result.constructor-impl(r.createFailure(new PickPhotoProcessor.FailPickPhotoException(PickerError.PICKER_UPLOAD_ERROR.getCode())));
        this.a.resumeWith(object0);
    }

    @Override  // pc.i
    public void onProgressUpdate(int v) {
    }

    @Override  // pc.i
    public void onSuccess(j j0) {
        A.checkNotNullParameter(j0, "result");
        Object object0 = Result.constructor-impl(UploadedPhotoExtra.Companion.create(j0));
        this.a.resumeWith(object0);
    }
}

