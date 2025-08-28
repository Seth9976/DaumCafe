package net.daum.android.cafe.db.history.visit;

import U7.p;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.L;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.W;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B-\b\u0007\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u000E\u0010\u000E\u001A\u00020\u000FH\u0096@¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/db/history/visit/VisitLogSendWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "repository", "Lnet/daum/android/cafe/v5/data/repository/VisitSendLogRepository;", "dataStore", "Lnet/daum/android/cafe/v5/data/local/CafeDataStore;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lnet/daum/android/cafe/v5/data/repository/VisitSendLogRepository;Lnet/daum/android/cafe/v5/data/local/CafeDataStore;)V", "getRepository", "()Lnet/daum/android/cafe/v5/data/repository/VisitSendLogRepository;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class VisitLogSendWorker extends CoroutineWorker {
    public static final int $stable;
    public static final i Companion;
    public final W b;
    public final CafeDataStore c;
    public static final L d;

    static {
        VisitLogSendWorker.Companion = new i(null);
        VisitLogSendWorker.$stable = 8;
        VisitLogSendWorker.d = j0.getIO().limitedParallelism(1);
    }

    public VisitLogSendWorker(Context context0, WorkerParameters workerParameters0, W w0, CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "params");
        A.checkNotNullParameter(w0, "repository");
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super(context0, workerParameters0);
        this.b = w0;
        this.c = cafeDataStore0;
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.1 visitLogSendWorker$doWork$10;
        if(d0 instanceof net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.1) {
            visitLogSendWorker$doWork$10 = (net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.1)d0;
            int v = visitLogSendWorker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                visitLogSendWorker$doWork$10 = new ContinuationImpl(d0) {
                    long J$0;
                    int label;
                    Object result;

                    {
                        VisitLogSendWorker.this = visitLogSendWorker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return VisitLogSendWorker.this.doWork(this);
                    }
                };
            }
            else {
                visitLogSendWorker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            visitLogSendWorker$doWork$10 = new ContinuationImpl(d0) {
                long J$0;
                int label;
                Object result;

                {
                    VisitLogSendWorker.this = visitLogSendWorker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return VisitLogSendWorker.this.doWork(this);
                }
            };
        }
        Object object0 = visitLogSendWorker$doWork$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(visitLogSendWorker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = this.c.getLastRescoreUpdatedTime();
                visitLogSendWorker$doWork$10.label = 1;
                object0 = j.firstOrNull(h0, visitLogSendWorker$doWork$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v1 = ((Long)object0) == null ? 0L : ((long)(((Long)object0)));
        if(System.currentTimeMillis() - v1 < ((long)net.daum.android.cafe.db.history.visit.j.access$getRESCORE_UPDATE_TIME_INTERVAL$p())) {
            Object object2 = w.success();
            A.checkNotNullExpressionValue(object2, "success(...)");
            return object2;
        }
        net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.2 visitLogSendWorker$doWork$20 = new p(null) {
            int I$0;
            private Object L$0;
            Object L$1;
            boolean Z$0;
            int label;

            {
                VisitLogSendWorker.this = visitLogSendWorker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.2(VisitLogSendWorker.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.db.history.visit.VisitLogSendWorker.doWork.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                Object object2;
                V v0 = (V)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            object0 = ((VisitLogRepositoryImpl)VisitLogSendWorker.this.getRepository()).sendLogs(this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_14;
                        }
                        catch(Throwable throwable0) {
                            goto label_17;
                        }
                    }
                    case 1: {
                        V v1 = (V)this.L$1;
                        try {
                            r.throwOnFailure(object0);
                        label_14:
                            object2 = Result.constructor-impl(O7.a.boxBoolean(((Boolean)object0).booleanValue()));
                        }
                        catch(Throwable throwable0) {
                        label_17:
                            object2 = Result.constructor-impl(r.createFailure(throwable0));
                        }
                        object3 = null;
                        if(Result.isFailure-impl(object2)) {
                            object2 = null;
                        }
                        if(((Boolean)object2) != null) {
                            VisitLogSendWorker visitLogSendWorker0 = VisitLogSendWorker.this;
                            if(((Boolean)object2).booleanValue()) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.Z$0 = true;
                                this.I$0 = 0;
                                this.label = 2;
                                if(visitLogSendWorker0.c.setLastRescoreUpdatedTime(System.currentTimeMillis(), this) == object1) {
                                    return object1;
                                }
                            }
                            goto label_32;
                        }
                        goto label_33;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                r.throwOnFailure(object0);
            label_32:
                object3 = w.success();
            label_33:
                if(object3 == null) {
                    object3 = w.failure();
                    A.checkNotNullExpressionValue(object3, "failure(...)");
                }
                return object3;
            }
        };
        visitLogSendWorker$doWork$10.J$0 = v1;
        visitLogSendWorker$doWork$10.label = 2;
        object0 = kotlinx.coroutines.j.withContext(VisitLogSendWorker.d, visitLogSendWorker$doWork$20, visitLogSendWorker$doWork$10);
        return object0 == object1 ? object1 : object0;
    }

    public final W getRepository() {
        return this.b;
    }
}

