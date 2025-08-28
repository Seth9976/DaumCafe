package net.daum.android.cafe.v5.domain.usecase.upload;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;

public final class c implements h {
    public final h b;
    public final Video c;

    public c(h h0, Video uploadInfoModel$Video0) {
        this.b = h0;
        this.c = uploadInfoModel$Video0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        UploadFileFlows.asFileUploadResult..inlined.map.1.2 uploadFileFlows$asFileUploadResult$$inlined$map$1$20 = new UploadFileFlows.asFileUploadResult..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(uploadFileFlows$asFileUploadResult$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

