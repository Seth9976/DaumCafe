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
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.android.cafe.activity.photo.di.e;

@d(c = "net.daum.android.cafe.activity.photo.PickPhotoProcessor$processUploadIfNeeded$2", f = "PickPhotoProcessor.kt", i = {0, 0}, l = {0xE8}, m = "invokeSuspend", n = {"$this$withContext", "list"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lnet/daum/android/cafe/activity/photo/PickPhotoExtra;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PickPhotoProcessor.processUploadIfNeeded.2 extends SuspendLambda implements p {
    final List $this_processUploadIfNeeded;
    private Object L$0;
    Object L$1;
    int label;

    public PickPhotoProcessor.processUploadIfNeeded.2(List list0, w w0, kotlin.coroutines.d d0) {
        this.$this_processUploadIfNeeded = list0;
        w.this = w0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PickPhotoProcessor.processUploadIfNeeded.2(this.$this_processUploadIfNeeded, w.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((PickPhotoProcessor.processUploadIfNeeded.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        V v0 = (V)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Object object2 = this.$this_processUploadIfNeeded;
                if(w.access$getPickPhotoUploader(w.this).getNeedUpload()) {
                    w w0 = w.this;
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((Iterable)object2), 10));
                    for(Object object3: ((Iterable)object2)) {
                        arrayList0.add(l.async$default(v0, null, null, new p(((PickPhotoExtra)object3), null) {
                            final PickPhotoExtra $it;
                            int label;

                            {
                                w.this = w0;
                                this.$it = pickPhotoExtra0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.activity.photo.PickPhotoProcessor.processUploadIfNeeded.2.1.1(w.this, this.$it, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.photo.PickPhotoProcessor.processUploadIfNeeded.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        e e0 = w.access$getPickPhotoUploader(w.this);
                                        String s = this.$it.getUrl();
                                        this.label = 1;
                                        object0 = e0.uploadImage(w.access$getActivity$p(w.this), s, this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        }, 3, null));
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    object0 = AwaitKt.awaitAll(arrayList0, this);
                    return object0 == object1 ? object1 : ((List)object0);
                }
                return object2;
            }
            case 1: {
                List list0 = (List)this.L$1;
                r.throwOnFailure(object0);
                return (List)object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

