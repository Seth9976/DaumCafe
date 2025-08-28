package net.daum.android.cafe.download;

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

@d(c = "net.daum.android.cafe.download.CafeDownloadManager$convertUrlToDownloadInfo$2", f = "CafeDownloadManager.kt", i = {0}, l = {0xD5}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lnet/daum/android/cafe/download/DownloadInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeDownloadManager.convertUrlToDownloadInfo.2 extends SuspendLambda implements p {
    final boolean $saveToPublicScope;
    final List $urls;
    private Object L$0;
    int label;

    public CafeDownloadManager.convertUrlToDownloadInfo.2(List list0, CafeDownloadManager cafeDownloadManager0, boolean z, kotlin.coroutines.d d0) {
        this.$urls = list0;
        CafeDownloadManager.this = cafeDownloadManager0;
        this.$saveToPublicScope = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeDownloadManager.convertUrlToDownloadInfo.2(this.$urls, CafeDownloadManager.this, this.$saveToPublicScope, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeDownloadManager.convertUrlToDownloadInfo.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        V v0 = (V)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                CafeDownloadManager cafeDownloadManager0 = CafeDownloadManager.this;
                boolean z = this.$saveToPublicScope;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$urls, 10));
                for(Object object2: this.$urls) {
                    arrayList0.add(l.async$default(v0, CafeDownloadManager.access$getParallelDispatcher$p(cafeDownloadManager0), null, new p(((String)object2), z, null) {
                        final boolean $saveToPublicScope;
                        final String $url;
                        int label;

                        {
                            CafeDownloadManager.this = cafeDownloadManager0;
                            this.$url = s;
                            this.$saveToPublicScope = z;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new net.daum.android.cafe.download.CafeDownloadManager.convertUrlToDownloadInfo.2.1.1(CafeDownloadManager.this, this.$url, this.$saveToPublicScope, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.download.CafeDownloadManager.convertUrlToDownloadInfo.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            return CafeDownloadManager.access$getDownloadInfo(CafeDownloadManager.this, this.$url, this.$saveToPublicScope);
                        }
                    }, 2, null));
                }
                this.L$0 = null;
                this.label = 1;
                object0 = AwaitKt.awaitAll(arrayList0, this);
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
}

