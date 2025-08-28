package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.l;
import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.ShotsResponseModel;
import net.daum.android.cafe.v5.domain.model.request.ShotsRequestModel;
import net.daum.android.cafe.v5.domain.usecase.a;
import net.daum.android.cafe.v5.domain.usecase.j;
import net.daum.android.cafe.v5.domain.usecase.post.e;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.Shot;
import net.daum.android.cafe.v5.presentation.model.Shots;

@Metadata(d1 = {"\u0000\u00A6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001KB=\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\b\u0001\u0010\r\u001A\u00020\u000E\u0012\b\b\u0001\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\b\u0010.\u001A\u00020/H\u0002J\u0006\u00100\u001A\u000201J\u000E\u00102\u001A\u00020/2\u0006\u00103\u001A\u00020\u0010J8\u00104\u001A\u0002012\u0006\u00103\u001A\u00020\u00102 \u00105\u001A\u001C\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020107\u0012\u0006\u0012\u0004\u0018\u00010806j\u0002`9H\u0082@\u00A2\u0006\u0002\u0010:J\u0010\u0010;\u001A\u00020\u00192\u0006\u00103\u001A\u00020\u0010H\u0002J\u0010\u0010<\u001A\u0002012\u0006\u0010=\u001A\u00020%H\u0002J\u0006\u0010>\u001A\u000201J\u000E\u0010?\u001A\u00020/2\u0006\u00103\u001A\u00020@J\u0006\u0010A\u001A\u000201J\u0018\u0010B\u001A\u0002012\u0010\u0010C\u001A\f\u0012\u0004\u0012\u0002010Dj\u0002`EJ\u0006\u0010\u0017\u001A\u00020\u0019J\u0006\u0010F\u001A\u00020/J\u000E\u0010G\u001A\u00020/2\u0006\u0010H\u001A\u00020\u0010J\u000E\u0010I\u001A\u0002012\u0006\u0010J\u001A\u00020\u0019R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u001AR\u0017\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u001E0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001AR\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020\"0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001AR\u0017\u0010$\u001A\b\u0012\u0004\u0012\u00020%0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001AR\u0017\u0010\'\u001A\b\u0012\u0004\u0012\u00020\u001E0(\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0017\u0010+\u001A\b\u0012\u0004\u0012\u00020,0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010\u001A\u00A8\u0006L"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getShotListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetShotListUseCase;", "setShotListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/SetShotListUseCase;", "suggestShotQueriesFeature", "Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesFeature;", "checkShotCleanUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/CheckShotCleanUseCase;", "tableId", "", "postId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/post/GetShotListUseCase;Lnet/daum/android/cafe/v5/domain/usecase/SetShotListUseCase;Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesFeature;Lnet/daum/android/cafe/v5/domain/usecase/CheckShotCleanUseCase;JLjava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "isConfirmEnabled", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "hasFocusFlow", "getHasFocusFlow", "originShots", "Lnet/daum/android/cafe/v5/presentation/model/Shots;", "shotList", "getShotList", "shotMaxCountFlow", "", "getShotMaxCountFlow", "errorTypeFlow", "Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotErrorType;", "getErrorTypeFlow", "onCompletedShots", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "getOnCompletedShots", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "suggestShotQueriesState", "Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesState;", "getSuggestShotQueriesState", "observeSuggestShotQueries", "Lkotlinx/coroutines/Job;", "fetchShotList", "", "addShot", "shot", "checkForAdd", "add", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Lnet/daum/android/cafe/extension/CafeSuspendAction;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDuplicated", "setErrorType", "errorType", "clearErrorType", "deleteShot", "Lnet/daum/android/cafe/v5/presentation/model/Shot;", "checkConfirmEnabled", "showAlertIfConfirmEnabled", "finishView", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "setShotList", "setSuggestShotQuery", "query", "setHasFocus", "hasFocus", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableAddShotViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final t A;
    public final t B;
    public final t C;
    public final r D;
    public final t E;
    public final e r;
    public final j s;
    public final SuggestShotQueriesFeature t;
    public final a u;
    public final long v;
    public final String w;
    public final t x;
    public final t y;
    public Shots z;

    public OtableAddShotViewModel(e e0, j j0, SuggestShotQueriesFeature suggestShotQueriesFeature0, a a0, long v, String s) {
        A.checkNotNullParameter(e0, "getShotListUseCase");
        A.checkNotNullParameter(j0, "setShotListUseCase");
        A.checkNotNullParameter(suggestShotQueriesFeature0, "suggestShotQueriesFeature");
        A.checkNotNullParameter(a0, "checkShotCleanUseCase");
        A.checkNotNullParameter(s, "postId");
        super(null, 1, null);
        this.r = e0;
        this.s = j0;
        this.t = suggestShotQueriesFeature0;
        this.u = a0;
        this.v = v;
        this.w = s;
        this.x = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.y = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        Shots shots0 = Shots.Companion.empty();
        this.z = shots0;
        Shots shots1 = Shots.copy$default(shots0, null, null, 3, null);
        this.A = CafeFlow.Companion.stateFlow(shots1);
        this.B = CafeFlow.Companion.stateFlow(0);
        this.C = CafeFlow.Companion.stateFlow(g.INSTANCE);
        this.D = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        net.daum.android.cafe.v5.domain.feature.r r0 = new net.daum.android.cafe.v5.domain.feature.r(null, null, 3, null);
        this.E = CafeFlow.Companion.stateFlow(r0);
        CafeStateViewModel.launch$default(this, null, new OtableAddShotViewModel.observeSuggestShotQueries.1(this, null), 1, null);
    }

    public static final Object access$checkForAdd(OtableAddShotViewModel otableAddShotViewModel0, String s, l l0, d d0) {
        i i0 = (i)otableAddShotViewModel0.A;
        if(((Shots)i0.getValue()).count() < ((Number)((i)otableAddShotViewModel0.B).getValue()).intValue()) {
            if(!((Shots)i0.getValue()).find(s)) {
                Object object0 = l0.invoke(d0);
                return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
            }
            otableAddShotViewModel0.tryEmit(otableAddShotViewModel0.C, net.daum.android.cafe.v5.presentation.screen.otable.shot.d.INSTANCE);
        }
        return L.INSTANCE;
    }

    public static final void access$setErrorType(OtableAddShotViewModel otableAddShotViewModel0, h h0) {
        otableAddShotViewModel0.tryEmit(otableAddShotViewModel0.C, h0);
    }

    public final N0 addShot(String s) {
        A.checkNotNullParameter(s, "shot");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $shot;
            int label;

            {
                OtableAddShotViewModel.this = otableAddShotViewModel0;
                this.$shot = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1(OtableAddShotViewModel.this, this.$shot, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1 otableAddShotViewModel$addShot$1$10 = new l(this.$shot, null) {
                            final String $shot;
                            int label;

                            {
                                OtableAddShotViewModel.this = otableAddShotViewModel0;
                                this.$shot = s;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1(OtableAddShotViewModel.this, this.$shot, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        kotlinx.coroutines.flow.h h0 = OtableAddShotViewModel.this.u.invoke(this.$shot);
                                        kotlinx.coroutines.flow.h h1 = OtableAddShotViewModel.this.showLoading(h0);
                                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1 otableAddShotViewModel$addShot$1$1$10 = new p(this.$shot, null) {
                                            final String $shot;
                                            boolean Z$0;
                                            int label;

                                            {
                                                OtableAddShotViewModel.this = otableAddShotViewModel0;
                                                this.$shot = s;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1(OtableAddShotViewModel.this, this.$shot, d0);
                                                d1.Z$0 = ((Boolean)object0).booleanValue();
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Boolean)object0).booleanValue(), ((d)object1));
                                            }

                                            public final Object invoke(boolean z, d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                boolean z = this.Z$0;
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        if(!z) {
                                                            OtableAddShotViewModel.access$setErrorType(OtableAddShotViewModel.this, net.daum.android.cafe.v5.presentation.screen.otable.shot.e.INSTANCE);
                                                            return L.INSTANCE;
                                                        }
                                                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1.1 otableAddShotViewModel$addShot$1$1$1$10 = new p(null) {
                                                            final String $shot;
                                                            private Object L$0;
                                                            int label;

                                                            {
                                                                this.$shot = s;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final d create(Object object0, d d0) {
                                                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1.1(this.$shot, d0);
                                                                d1.L$0 = object0;
                                                                return d1;
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                return this.invoke(((Shots)object0), ((d)object1));
                                                            }

                                                            public final Object invoke(Shots shots0, d d0) {
                                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.addShot.1.1.1.1)this.create(shots0, d0)).invokeSuspend(L.INSTANCE);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                Shots shots0 = (Shots)this.L$0;
                                                                if(this.label != 0) {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                                kotlin.r.throwOnFailure(object0);
                                                                shots0.addShot(this.$shot);
                                                                return L.INSTANCE;
                                                            }
                                                        };
                                                        this.Z$0 = true;
                                                        this.label = 1;
                                                        if(OtableAddShotViewModel.this.update(OtableAddShotViewModel.this.getShotList(), otableAddShotViewModel$addShot$1$1$1$10, this) == object1) {
                                                            return object1;
                                                        }
                                                        break;
                                                    }
                                                    case 1: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                OtableAddShotViewModel.this.setSuggestShotQuery("");
                                                OtableAddShotViewModel.access$setErrorType(OtableAddShotViewModel.this, g.INSTANCE);
                                                return L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.flow.h h2 = OtableAddShotViewModel.this.onSuccess(h1, otableAddShotViewModel$addShot$1$1$10);
                                        this.label = 1;
                                        return CafeAsyncStateFlow.collectWithState$default(OtableAddShotViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        if(OtableAddShotViewModel.access$checkForAdd(OtableAddShotViewModel.this, this.$shot, otableAddShotViewModel$addShot$1$10, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OtableAddShotViewModel.this.checkConfirmEnabled();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void checkConfirmEnabled() {
        Iterable iterable0 = ((Shots)((i)this.A).getValue()).all();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((Shot)object0).getName());
        }
        Iterable iterable1 = this.z.all();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
        for(Object object1: iterable1) {
            arrayList1.add(((Shot)object1).getName());
        }
        boolean z = !A.areEqual(arrayList0, arrayList1) && !((Boolean)this.invoke(this.y)).booleanValue();
        this.tryEmit(this.x, Boolean.valueOf(z));
    }

    public final void clearErrorType() {
        this.tryEmit(this.C, g.INSTANCE);
    }

    public final N0 deleteShot(Shot shot0) {
        A.checkNotNullParameter(shot0, "shot");
        return CafeStateViewModel.launch$default(this, null, new p(shot0, null) {
            final Shot $shot;
            int label;

            {
                OtableAddShotViewModel.this = otableAddShotViewModel0;
                this.$shot = shot0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.deleteShot.1(OtableAddShotViewModel.this, this.$shot, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.deleteShot.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.deleteShot.1.1 otableAddShotViewModel$deleteShot$1$10 = new p(null) {
                            final Shot $shot;
                            private Object L$0;
                            int label;

                            {
                                this.$shot = shot0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.deleteShot.1.1(this.$shot, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Shots)object0), ((d)object1));
                            }

                            public final Object invoke(Shots shots0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.deleteShot.1.1)this.create(shots0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Shots shots0 = (Shots)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                shots0.removeShot(this.$shot);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(OtableAddShotViewModel.this.update(OtableAddShotViewModel.this.getShotList(), otableAddShotViewModel$deleteShot$1$10, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OtableAddShotViewModel.this.checkConfirmEnabled();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void fetchShotList() {
        this.launchInScopeWithState(this.onSuccess(this.showLoading(this.r.invoke(this.v, this.w)), new p(null) {
            Object L$0;
            int label;

            {
                OtableAddShotViewModel.this = otableAddShotViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.fetchShotList.1(OtableAddShotViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((ShotsResponseModel)object0), ((d)object1));
            }

            public final Object invoke(ShotsResponseModel shotsResponseModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.fetchShotList.1)this.create(shotsResponseModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                ShotsResponseModel shotsResponseModel0 = (ShotsResponseModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Shots shots0 = Shots.Companion.from(shotsResponseModel0);
                        OtableAddShotViewModel.this.z = shots0;
                        this.L$0 = shotsResponseModel0;
                        this.label = 1;
                        if(OtableAddShotViewModel.this.emit(OtableAddShotViewModel.this.getShotList(), OtableAddShotViewModel.this.z, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return OtableAddShotViewModel.this.emit(OtableAddShotViewModel.this.getShotMaxCountFlow(), O7.a.boxInt(shotsResponseModel0.getShotMaxCount()), this) == object1 ? object1 : L.INSTANCE;
            }
        }), ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR());
    }

    public final t getErrorTypeFlow() {
        return this.C;
    }

    public final t getHasFocusFlow() {
        return this.y;
    }

    public final r getOnCompletedShots() {
        return this.D;
    }

    public final String getPostId() {
        return this.w;
    }

    public final t getShotList() {
        return this.A;
    }

    public final t getShotMaxCountFlow() {
        return this.B;
    }

    public final t getSuggestShotQueriesState() {
        return this.E;
    }

    public final long getTableId() {
        return this.v;
    }

    public final t isConfirmEnabled() {
        return this.x;
    }

    public final boolean isConfirmEnabled() {
        return ((Boolean)((i)this.x).getValue()).booleanValue();
    }

    public final void setHasFocus(boolean z) {
        this.tryEmit(this.y, Boolean.valueOf(z));
        this.checkConfirmEnabled();
    }

    public final N0 setShotList() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableAddShotViewModel.this = otableAddShotViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1(OtableAddShotViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1 otableAddShotViewModel$setShotList$1$10 = new l(null) {
                            int label;

                            {
                                OtableAddShotViewModel.this = otableAddShotViewModel0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1(OtableAddShotViewModel.this, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        Shots shots0 = (Shots)((i)OtableAddShotViewModel.this.getShotList()).getValue();
                                        kotlinx.coroutines.flow.h h0 = OtableAddShotViewModel.this.s.invoke(OtableAddShotViewModel.this.getTableId(), OtableAddShotViewModel.this.getPostId(), ShotsRequestModel.Companion.from(shots0));
                                        net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1.1 otableAddShotViewModel$setShotList$1$1$10 = new p(null) {
                                            int label;

                                            {
                                                OtableAddShotViewModel.this = otableAddShotViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1.1(OtableAddShotViewModel.this, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((EmptyModel)object0), ((d)object1));
                                            }

                                            public final Object invoke(EmptyModel emptyModel0, d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setShotList.1.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        if(OtableAddShotViewModel.this.emit(OtableAddShotViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtableShotAddFragment_complete_shots), this) == object1) {
                                                            return object1;
                                                        }
                                                        break;
                                                    }
                                                    case 1: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        break;
                                                    }
                                                    case 2: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        return L.INSTANCE;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                Object object2 = ((i)OtableAddShotViewModel.this.getShotList()).getValue();
                                                this.label = 2;
                                                return OtableAddShotViewModel.this.emit(OtableAddShotViewModel.this.getOnCompletedShots(), object2, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.flow.h h1 = OtableAddShotViewModel.this.onSuccess(h0, otableAddShotViewModel$setShotList$1$1$10);
                                        this.label = 1;
                                        return CafeAsyncStateFlow.collectWithState$default(OtableAddShotViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OtableAddShotViewModel.this, 0L, otableAddShotViewModel$setShotList$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setSuggestShotQuery(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                OtableAddShotViewModel.this = otableAddShotViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setSuggestShotQuery.1(OtableAddShotViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotViewModel.setSuggestShotQuery.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableAddShotViewModel.this.t.setQuery(this.$query, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void showAlertIfConfirmEnabled(U7.a a0) {
        A.checkNotNullParameter(a0, "finishView");
        if(this.isConfirmEnabled()) {
            this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.OtableShotAddFragment_show_confirm_if_shot_edited, new Object[0]).setTitle(Z0.OtableShotAddFragment_show_confirm_title_if_shot_edited, new Object[0]), new F(new Fa.F(a0, 20)), I.INSTANCE, false, Z0.OtableShotAddFragment_exit, 0, 40, null));
            return;
        }
        a0.invoke();
    }
}

