package net.daum.android.cafe.v5.domain.usecase.upload;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;

public final class UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2 implements i {
    public final i b;
    public final OcafeVideoUploadUrlInfoModel c;

    public UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2(i i0, OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0) {
        this.b = i0;
        this.c = ocafeVideoUploadUrlInfoModel0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.1 uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.1) {
            uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.1)d0;
            int v = uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.this = uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.this = uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                EmptyModel emptyModel0 = (EmptyModel)object0;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$0 = null;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$1 = null;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$2 = null;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$3 = null;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.I$0 = 0;
                uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.label = 1;
                return this.b.emit(this.c, uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.1 uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1.invokeSuspend..inlined.map.1.2.1)uploadFileFlows$uploadAndRequestEncoding$1$1$invokeSuspend$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

