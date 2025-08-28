package net.daum.android.cafe.activity.photo.di;

import Lc.a;
import Lc.b;
import Lc.c;
import U7.l;
import U7.p;
import android.content.Context;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.photo.UploadedPhotoExtra;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableAttach;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableProfile;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.UserProfile;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel;
import net.daum.android.cafe.v5.domain.model.Tenth2UploadResultModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.File;

public final class OcafePickerPhotoUploader implements e {
    public static final int $stable = 8;
    public final OcafeUploadUrlTypeModel a;
    public final c b;
    public final a c;
    public final b d;
    public int e;
    public int f;
    public boolean g;
    public float h;

    public OcafePickerPhotoUploader(OcafeUploadUrlTypeModel ocafeUploadUrlTypeModel0, c c0, a a0, b b0) {
        A.checkNotNullParameter(ocafeUploadUrlTypeModel0, "urlTypeModel");
        A.checkNotNullParameter(c0, "uploadTableCommentAttachUseCase");
        A.checkNotNullParameter(a0, "uploadTableProfileImageUseCase");
        A.checkNotNullParameter(b0, "uploadUserProfileImageUseCase");
        super();
        this.a = ocafeUploadUrlTypeModel0;
        this.b = c0;
        this.c = a0;
        this.d = b0;
        this.h = -1.0f;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public float getCropRatio() {
        return this.h;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public boolean getNeedResize() {
        return this.g;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public boolean getNeedUpload() {
        return true;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public int getRemainCount() {
        return this.e;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public int getTotalCount() {
        return this.f;
    }

    public final OcafeUploadUrlTypeModel getUrlTypeModel() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public io.reactivex.disposables.b resizeImage(vb.b b0, String s, l l0, l l1) {
        return e.super.resizeImage(b0, s, l0, l1);
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setCropRatio(float f) {
        this.h = f;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setNeedResize(boolean z) {
        this.g = z;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setRemainCount(int v) {
        this.e = v;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setTotalCount(int v) {
        this.f = v;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public Object uploadImage(Context context0, String s, d d0) {
        h h0;
        net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage.1 ocafePickerPhotoUploader$uploadImage$10;
        if(d0 instanceof net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage.1) {
            ocafePickerPhotoUploader$uploadImage$10 = (net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage.1)d0;
            int v = ocafePickerPhotoUploader$uploadImage$10.label;
            if((v & 0x80000000) == 0) {
                ocafePickerPhotoUploader$uploadImage$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        OcafePickerPhotoUploader.this = ocafePickerPhotoUploader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafePickerPhotoUploader.this.uploadImage(null, null, this);
                    }
                };
            }
            else {
                ocafePickerPhotoUploader$uploadImage$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafePickerPhotoUploader$uploadImage$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    OcafePickerPhotoUploader.this = ocafePickerPhotoUploader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafePickerPhotoUploader.this.uploadImage(null, null, this);
                }
            };
        }
        Object object0 = ocafePickerPhotoUploader$uploadImage$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafePickerPhotoUploader$uploadImage$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                File uploadInfoModel$File0 = new File(s, 0, 2, null);
                OcafeUploadUrlTypeModel ocafeUploadUrlTypeModel0 = this.a;
                if(ocafeUploadUrlTypeModel0 instanceof TableAttach) {
                    long v1 = ((TableAttach)ocafeUploadUrlTypeModel0).getTableId();
                    h0 = this.b.invoke(v1, uploadInfoModel$File0);
                }
                else if(ocafeUploadUrlTypeModel0 instanceof TableProfile) {
                    h0 = this.c.invoke(uploadInfoModel$File0);
                }
                else {
                    if(!(ocafeUploadUrlTypeModel0 instanceof UserProfile)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    h0 = this.d.invoke(uploadInfoModel$File0);
                }
                net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage..inlined.firstState.1 ocafePickerPhotoUploader$uploadImage$$inlined$firstState$10 = new p() {
                    Object L$0;
                    int label;

                    {
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage..inlined.firstState.1(d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((CafeAsyncState)object0), ((d)object1));
                    }

                    public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                        return ((net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader.uploadImage..inlined.firstState.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return cafeAsyncState0 instanceof Success || cafeAsyncState0 instanceof Error ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                    }
                };
                ocafePickerPhotoUploader$uploadImage$10.L$0 = null;
                ocafePickerPhotoUploader$uploadImage$10.L$1 = null;
                ocafePickerPhotoUploader$uploadImage$10.L$2 = null;
                ocafePickerPhotoUploader$uploadImage$10.L$3 = null;
                ocafePickerPhotoUploader$uploadImage$10.I$0 = 0;
                ocafePickerPhotoUploader$uploadImage$10.label = 1;
                object0 = j.first(h0, ocafePickerPhotoUploader$uploadImage$$inlined$firstState$10, ocafePickerPhotoUploader$uploadImage$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                h h1 = (h)ocafePickerPhotoUploader$uploadImage$10.L$3;
                File uploadInfoModel$File1 = (File)ocafePickerPhotoUploader$uploadImage$10.L$2;
                String s1 = (String)ocafePickerPhotoUploader$uploadImage$10.L$1;
                Context context1 = (Context)ocafePickerPhotoUploader$uploadImage$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0))) {
            Tenth2UploadResultModel tenth2UploadResultModel0 = (Tenth2UploadResultModel)((Success)(((CafeAsyncState)object0))).getData();
            return UploadedPhotoExtra.Companion.create(tenth2UploadResultModel0);
        }
        return UploadedPhotoExtra.Companion.uploadFailed();
    }
}

