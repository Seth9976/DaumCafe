package net.daum.android.cafe.v5.domain.usecase.upload;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.File;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Image;
import net.daum.android.cafe.v5.domain.model.Tenth2UploadResultModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;

public final class UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2 implements i {
    public final i b;
    public final UploadInfoModel c;

    public UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2(i i0, UploadInfoModel uploadInfoModel0) {
        this.b = i0;
        this.c = uploadInfoModel0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.1 uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.1) {
            uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.1)d0;
            int v = uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.this = uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.this = uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                UploadInfoModel uploadInfoModel0 = this.c;
                Image fileUploadStatusModel$Success$Image0 = uploadInfoModel0 instanceof net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image ? new Image(((net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image)uploadInfoModel0).getItemIndex(), ((Tenth2UploadResultModel)object0)) : new File(uploadInfoModel0.getItemIndex(), ((Tenth2UploadResultModel)object0));
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$0 = null;
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$1 = null;
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$2 = null;
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$3 = null;
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.I$0 = 0;
                uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.label = 1;
                return this.b.emit(fileUploadStatusModel$Success$Image0, uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.1 uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.asFileTenth2UploadResult..inlined.map.1.2.1)uploadFileFlows$asFileTenth2UploadResult$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

