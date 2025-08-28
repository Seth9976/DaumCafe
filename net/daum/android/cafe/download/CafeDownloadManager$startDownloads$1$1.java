package net.daum.android.cafe.download;

import O7.d;
import O7.i;
import U7.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.l;
import net.daum.android.cafe.push.DownloadState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.presentation.model.OcafeError.NoSpaceLeftError;

@d(c = "net.daum.android.cafe.download.CafeDownloadManager$startDownloads$1$1", f = "CafeDownloadManager.kt", i = {0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9}, l = {0x85, 0x86, 0x89, 0x95, 0xA0, 0xA1, 0xA2, 0xA5, 0xA7, 170}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "downloadInfoList", "$this$launch", "downloadInfoList", "count", "$this$launch", "downloadInfoList", "count", "result", "$this$launch", "downloadInfoList", "count", "result", "$this$launch", "downloadInfoList", "count", "result", "$this$launch", "downloadInfoList", "count", "result", "$this$launch", "downloadInfoList", "count", "result", "$this$launch", "e"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeDownloadManager.startDownloads.1.1 extends SuspendLambda implements p {
    final boolean $saveToPublicScope;
    final List $urls;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public CafeDownloadManager.startDownloads.1.1(CafeDownloadManager cafeDownloadManager0, List list0, boolean z, kotlin.coroutines.d d0) {
        CafeDownloadManager.this = cafeDownloadManager0;
        this.$urls = list0;
        this.$saveToPublicScope = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeDownloadManager.startDownloads.1.1(CafeDownloadManager.this, this.$urls, this.$saveToPublicScope, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeDownloadManager.startDownloads.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        List list2;
        Object object4;
        List list0;
        V v0 = (V)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        try {
            switch(this.label) {
                case 0: {
                    goto label_7;
                }
                case 1: {
                    goto label_12;
                }
                case 2: {
                    goto label_18;
                }
                case 3: {
                    goto label_29;
                }
                case 4: {
                    goto label_48;
                }
                case 5: {
                    goto label_92;
                }
                case 6: {
                    goto label_103;
                }
                case 7: {
                    goto label_114;
                }
                case 8: {
                    goto label_118;
                }
                case 9: {
                    goto label_122;
                }
                case 10: {
                    goto label_4;
                }
            }
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_4:
        Exception exception0 = (Exception)this.L$1;
        r.throwOnFailure(object0);
        return L.INSTANCE;
    label_7:
        r.throwOnFailure(object0);
        try {
            this.L$0 = v0;
            this.label = 1;
            if(((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.Queued, this) == object1) {
                return object1;
            label_12:
                r.throwOnFailure(object0);
            }
            this.L$0 = v0;
            this.label = 2;
            Object object2 = CafeDownloadManager.access$convertUrlToDownloadInfo(CafeDownloadManager.this, this.$urls, this.$saveToPublicScope, this);
            if(object2 == object1) {
                return object1;
            label_18:
                r.throwOnFailure(object0);
                object2 = object0;
            }
            list0 = (List)object2;
            m m0 = CafeDownloadManager.access$getFileDownloadListener$p(CafeDownloadManager.this);
            if(m0 != null) {
                m0.updateDownloadInfoBeforeQueue(((g)s0.first(list0)));
            }
            this.L$0 = v0;
            this.L$1 = list0;
            this.label = 3;
            if(((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.Progress, this) == object1) {
                return object1;
            }
            goto label_31;
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
    label_29:
        list0 = (List)this.L$1;
        try {
            r.throwOnFailure(object0);
        label_31:
            AtomicInteger atomicInteger0 = new AtomicInteger();
            CafeDownloadManager cafeDownloadManager0 = CafeDownloadManager.this;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object3: list0) {
                b0 b00 = l.async$default(v0, CafeDownloadManager.access$getParallelDispatcher$p(cafeDownloadManager0), null, new p(atomicInteger0, ((g)object3), null) {
                    final AtomicInteger $count;
                    final g $downloadInfo;
                    int label;

                    {
                        CafeDownloadManager.this = cafeDownloadManager0;
                        this.$count = atomicInteger0;
                        this.$downloadInfo = g0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.download.CafeDownloadManager.startDownloads.1.1.result.1.1(CafeDownloadManager.this, this.$count, this.$downloadInfo, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.download.CafeDownloadManager.startDownloads.1.1.result.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                int v = this.$count.incrementAndGet();
                                this.label = 1;
                                object0 = CafeDownloadManager.access$downloadProcess(CafeDownloadManager.this, v, this.$downloadInfo, this);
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
                }, 2, null);
                b00.invokeOnCompletion(new f(((g)object3)));
                arrayList0.add(b00);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 4;
            object4 = AwaitKt.awaitAll(arrayList0, this);
            if(object4 == object1) {
                return object1;
            }
            goto label_52;
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
    label_48:
        AtomicInteger atomicInteger1 = (AtomicInteger)this.L$2;
        List list1 = (List)this.L$1;
        try {
            r.throwOnFailure(object0);
            object4 = object0;
        label_52:
            if(this.$saveToPublicScope) {
                CafeDownloadManager.access$copyToPublicStorage(CafeDownloadManager.this, ((List)object4));
            }
            else {
                CafeDownloadManager.access$setDestFileUri(CafeDownloadManager.this, ((List)object4));
            }
            CafeDownloadManager.access$removeTemporaryFiles(CafeDownloadManager.this, ((List)object4));
            if(((List)object4) instanceof Collection && ((List)object4).isEmpty()) {
            label_83:
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = i.nullOutSpilledVariable(((List)object4));
                this.label = 5;
                if(((StateFlowImpl)CafeDownloadManager.access$getProgressIndexFlow$p(CafeDownloadManager.this)).emit(O7.a.boxInt(this.$urls.size()), this) == object1) {
                    return object1;
                }
                list2 = (List)object4;
                goto label_96;
            }
            else {
                Iterator iterator1 = ((List)object4).iterator();
                while(true) {
                    if(!iterator1.hasNext()) {
                        goto label_83;
                    }
                    Object object5 = iterator1.next();
                    if(!CafeAsyncStateKt.isSuccess(((CafeAsyncState)object5))) {
                        Object object6 = null;
                        for(Object object7: ((List)object4)) {
                            if(((CafeAsyncState)object7) instanceof Error && ((Error)(((CafeAsyncState)object7))).getError() instanceof NoSpaceLeftError) {
                                object6 = object7;
                                break;
                            }
                        }
                        if(object6 == null) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = i.nullOutSpilledVariable(((List)object4));
                            this.label = 9;
                            if(((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.Failure, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = i.nullOutSpilledVariable(((List)object4));
                            this.label = 8;
                            if(((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.FailNoSpaceError, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                }
            }
            return L.INSTANCE;
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
    label_92:
        list2 = (List)this.L$3;
        AtomicInteger atomicInteger2 = (AtomicInteger)this.L$2;
        List list3 = (List)this.L$1;
        try {
            r.throwOnFailure(object0);
        label_96:
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 6;
            if(((StateFlowImpl)CafeDownloadManager.access$getProgressFlow$p(CafeDownloadManager.this)).emit(O7.a.boxInt(this.$urls.size() * 100), this) == object1) {
                return object1;
            }
            goto label_107;
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
    label_103:
        list2 = (List)this.L$3;
        atomicInteger2 = (AtomicInteger)this.L$2;
        list3 = (List)this.L$1;
        try {
            r.throwOnFailure(object0);
        label_107:
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 7;
            return ((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.Success, this) == object1 ? object1 : L.INSTANCE;
        }
        catch(Exception unused_ex) {
            goto label_127;
        }
        return object1;
    label_114:
        List list4 = (List)this.L$3;
        AtomicInteger atomicInteger3 = (AtomicInteger)this.L$2;
        List list5 = (List)this.L$1;
        goto label_125;
    label_118:
        List list6 = (List)this.L$3;
        AtomicInteger atomicInteger4 = (AtomicInteger)this.L$2;
        List list7 = (List)this.L$1;
        goto label_125;
    label_122:
        List list8 = (List)this.L$3;
        AtomicInteger atomicInteger5 = (AtomicInteger)this.L$2;
        List list9 = (List)this.L$1;
        try {
        label_125:
            r.throwOnFailure(object0);
            return L.INSTANCE;
        }
        catch(Exception unused_ex) {
        label_127:
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 10;
            if(((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(CafeDownloadManager.this)).emit(DownloadState.Failure, this) == object1) {
                return object1;
            }
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$2$lambda$1$lambda$0(g g0, Throwable throwable0) {
        if(throwable0 instanceof CancellationException) {
            net.daum.android.cafe.download.l.Companion.deleteFileUrl(g0.getTemporaryFileUri());
        }
        return L.INSTANCE;
    }
}

