package net.daum.android.cafe.activity.popular.table;

import Tc.c;
import U7.p;
import bd.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010\u0010\u001A\u00020\u0011J\u000E\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0015J\u0017\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u0019\u001A\u00020\u0005H\u0096A¢\u0006\u0002\u0010\u001CJ\u0019\u0010\u001D\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u001E0\u00172\u0006\u0010\u0019\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010\u001F\u001A\u00020 2\u0006\u0010\u0019\u001A\u00020\u0005H\u0096A¢\u0006\u0002\u0010\u001CJ \u0010!\u001A\u00020\u00112\u0006\u0010\u0019\u001A\u00020\u00052\b\u0010\"\u001A\u0004\u0018\u00010\u001EH\u0096A¢\u0006\u0002\u0010#R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/popular/table/PopularTableListViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/activity/popular/table/PopularTableListUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "popularReadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "getTableListUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/GetTableListUseCase;", "<init>", "(Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/activity/popular/usecase/GetTableListUseCase;)V", "uiState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "getUiState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "fetchTableList", "", "setRead", "Lkotlinx/coroutines/Job;", "popularContent", "Lnet/daum/android/cafe/model/popular/PopularContent;", "contains", "Lkotlinx/coroutines/flow/Flow;", "", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "", "insertReadPost", "", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularTableListViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final d r;
    public final net.daum.android.cafe.activity.popular.usecase.d s;
    public final t t;

    public PopularTableListViewModel(d d0, net.daum.android.cafe.activity.popular.usecase.d d1) {
        A.checkNotNullParameter(d0, "popularReadDelegate");
        A.checkNotNullParameter(d1, "getTableListUseCase");
        super(new net.daum.android.cafe.activity.popular.table.t(null, 1, null));
        this.r = d0;
        this.s = d1;
        net.daum.android.cafe.activity.popular.table.t t0 = new net.daum.android.cafe.activity.popular.table.t(null, 1, null);
        this.t = CafeFlow.Companion.stateFlow(t0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.r.contains(readUnreadCheckable0);
    }

    public final void fetchTableList() {
        this.launchInScopeWithState(CafeStateStoreFlow.stateValueFlow$default(this, null, new k(this, 2), 1, null), new a(27));

        @O7.d(c = "net.daum.android.cafe.activity.popular.table.PopularTableListViewModel$fetchTableList$1$1", f = "PopularTableListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafeItemsProvider;", "Lnet/daum/android/cafe/model/popular/PopularCard;", "popularPage", "Lnet/daum/android/cafe/model/popular/PopularPage;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1 extends SuspendLambda implements p {
            Object L$0;
            int label;

            public net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1(kotlin.coroutines.d d0) {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((PopularPage)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(PopularPage popularPage0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1)this.create(popularPage0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                PopularPage popularPage0 = (PopularPage)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return c.Companion.from(popularPage0.getCards());
            }
        }

    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.r.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.r.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    public final t getUiState() {
        return this.t;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.r.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.r.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final N0 setRead(PopularContent popularContent0) {
        A.checkNotNullParameter(popularContent0, "popularContent");
        return CafeStateViewModel.launch$default(this, null, new p(popularContent0, null) {
            final PopularContent $popularContent;
            int label;

            {
                PopularTableListViewModel.this = popularTableListViewModel0;
                this.$popularContent = popularContent0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.setRead.1(PopularTableListViewModel.this, this.$popularContent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.setRead.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ReadUnreadCheckable readUnreadCheckable0 = this.$popularContent.getReadUnreadCheckable();
                        this.label = 1;
                        return PopularTableListViewModel.this.insertReadPost(readUnreadCheckable0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}

