package net.daum.android.cafe.activity.photo;

import O7.d;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.util.x0;

@d(c = "net.daum.android.cafe.activity.photo.PickPhotoProcessor$successPickPhotoList$1", f = "PickPhotoProcessor.kt", i = {}, l = {0xC2, 0xC3}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PickPhotoProcessor.successPickPhotoList.1 extends SuspendLambda implements p {
    final List $pathList;
    Object L$0;
    int label;

    public PickPhotoProcessor.successPickPhotoList.1(w w0, List list0, kotlin.coroutines.d d0) {
        w.this = w0;
        this.$pathList = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new PickPhotoProcessor.successPickPhotoList.1(w.this, this.$pathList, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((PickPhotoProcessor.successPickPhotoList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        List list0;
        w w0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                w.access$showProgress(w.this);
                try {
                    w0 = w.this;
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$pathList, 10));
                    for(Object object2: this.$pathList) {
                        arrayList0.add(new PickPhotoExtra(((String)object2)));
                    }
                    this.L$0 = w0;
                    this.label = 1;
                    object0 = w.access$processResizeIfNeeded(w0, arrayList0, this);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_19;
                }
                catch(PickPhotoProcessor.FailPickPhotoException pickPhotoProcessor$FailPickPhotoException0) {
                    break;
                }
                catch(Exception unused_ex) {
                    w.access$failPickPhoto(w.this, UploadErrorCodes.UPLOAD_FAIL.getCode());
                    return L.INSTANCE;
                }
            }
            case 1: {
                w0 = (w)this.L$0;
                try {
                    r.throwOnFailure(object0);
                label_19:
                    this.L$0 = null;
                    this.label = 2;
                    object0 = w.access$processUploadIfNeeded(w0, ((List)object0), this);
                    if(object0 == object1) {
                        return object1;
                    label_24:
                        r.throwOnFailure(object0);
                    }
                    list0 = (List)object0;
                    goto label_34;
                }
                catch(PickPhotoProcessor.FailPickPhotoException pickPhotoProcessor$FailPickPhotoException0) {
                    break;
                }
                catch(Exception unused_ex) {
                    w.access$failPickPhoto(w.this, UploadErrorCodes.UPLOAD_FAIL.getCode());
                    return L.INSTANCE;
                }
            }
            case 2: {
                goto label_24;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v = UploadErrorCodes.getMessage(pickPhotoProcessor$FailPickPhotoException0.getCode());
        x0.showToast(w.access$getActivity$p(w.this), v);
        w.access$failPickPhoto(w.this, pickPhotoProcessor$FailPickPhotoException0.getCode());
        return L.INSTANCE;
    label_34:
        w.access$successResultList(w.this, list0);
        return L.INSTANCE;
    }
}

