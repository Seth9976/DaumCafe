package net.daum.android.cafe.v5.domain.usecase.upload;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Error;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;

public final class UploadFileFlows.asFileUploadResult..inlined.map.1.2 implements i {
    public final i b;
    public final Video c;

    public UploadFileFlows.asFileUploadResult..inlined.map.1.2(i i0, Video uploadInfoModel$Video0) {
        this.b = i0;
        this.c = uploadInfoModel$Video0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileUploadResult..inlined.map.1.2.1 uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileUploadResult..inlined.map.1.2.1) {
            uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileUploadResult..inlined.map.1.2.1)d0;
            int v = uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        UploadFileFlows.asFileUploadResult..inlined.map.1.2.this = uploadFileFlows$asFileUploadResult$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UploadFileFlows.asFileUploadResult..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    UploadFileFlows.asFileUploadResult..inlined.map.1.2.this = uploadFileFlows$asFileUploadResult$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UploadFileFlows.asFileUploadResult..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                boolean z = CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0));
                Video uploadInfoModel$Video0 = this.c;
                net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Video fileUploadStatusModel$Success$Video0 = z ? new net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Video(uploadInfoModel$Video0.getItemIndex(), ((Success)(((CafeAsyncState)object0)))) : new Error(uploadInfoModel$Video0.getItemIndex(), uploadInfoModel$Video0, ((net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error)(((CafeAsyncState)object0))));
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$0 = null;
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$1 = null;
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$2 = null;
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$3 = null;
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.I$0 = 0;
                uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.label = 1;
                return this.b.emit(fileUploadStatusModel$Success$Video0, uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileUploadResult..inlined.map.1.2.1 uploadFileFlows$asFileUploadResult$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileUploadResult..inlined.map.1.2.1)uploadFileFlows$asFileUploadResult$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

