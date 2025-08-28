package net.daum.android.cafe.v5.domain.usecase.upload;

import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;

public final class d implements h {
    public final h b;
    public final OcafeVideoUploadUrlInfoModel c;

    public d(h h0, OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0) {
        this.b = h0;
        this.c = ocafeVideoUploadUrlInfoModel0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, kotlin.coroutines.d d0) {
        UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2 uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$20 = new UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

