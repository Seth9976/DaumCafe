package net.daum.android.cafe.activity.notice.cafeaction;

import O7.a;
import U7.p;
import androidx.lifecycle.E0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u001BJ\u000E\u0010&\u001A\u00020$2\u0006\u0010%\u001A\u00020\u001BJ\u0006\u0010\'\u001A\u00020\u001BJ\u000E\u0010(\u001A\u00020$2\u0006\u0010)\u001A\u00020\u0012J\u000E\u0010*\u001A\u00020$2\u0006\u0010+\u001A\u00020\u0015J\u000E\u0010,\u001A\u00020$2\u0006\u0010+\u001A\u00020\u0015R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u001B0\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0017R\u0017\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00120\u001E¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00120\u001E¢\u0006\b\n\u0000\u001A\u0004\b\"\u0010 ¨\u0006-"}, d2 = {"Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "dataStore", "Lnet/daum/android/cafe/v5/data/local/CafeDataStore;", "<init>", "(Lnet/daum/android/cafe/v5/data/local/CafeDataStore;)V", "cafeActionReceiveTime", "Lkotlinx/coroutines/flow/Flow;", "", "newCommentReceiveTime", "cafeActionLastTime", "newCommentLastTime", "visibleState", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "cafeActionCount", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "getCafeActionCount", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "newCommentCount", "getNewCommentCount", "selectedSubTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "getSelectedSubTab", "cafeActionBadgeOn", "Lkotlinx/coroutines/flow/StateFlow;", "getCafeActionBadgeOn", "()Lkotlinx/coroutines/flow/StateFlow;", "newCommentBadgeOn", "getNewCommentBadgeOn", "setLastAccessTime", "Lkotlinx/coroutines/Job;", "subTab", "setSubTab", "getSubTab", "setVisibleState", "visible", "postCafeActionCount", "count", "postNewCommentCount", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeActionViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final CafeDataStore r;
    public final r s;
    public final t t;
    public final t u;
    public final t v;
    public final e0 w;
    public final e0 x;

    public NoticeCafeActionViewModel(CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super(null, 1, null);
        this.r = cafeDataStore0;
        h h0 = cafeDataStore0.getCafeActionReceiveTime();
        h h1 = cafeDataStore0.getNewCommentReceiveTime();
        h h2 = cafeDataStore0.getCafeActionLastTime();
        h h3 = cafeDataStore0.getNewCommentLastTime();
        r r0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.s = r0;
        this.t = CafeFlow.Companion.stateFlow(0);
        this.u = CafeFlow.Companion.stateFlow(0);
        this.v = CafeFlow.Companion.stateFlow(MyNoticeCafeActionSubTab.Action);
        this.w = j.stateIn(j.combine(h0, h2, r0, new U7.r(null) {
            long J$0;
            long J$1;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                super(4, d0);
            }

            public final Object invoke(long v, long v1, boolean z, d d0) {
                net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.cafeActionBadgeOn.1 noticeCafeActionViewModel$cafeActionBadgeOn$10 = new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.cafeActionBadgeOn.1(NoticeCafeActionViewModel.this, d0);
                noticeCafeActionViewModel$cafeActionBadgeOn$10.J$0 = v;
                noticeCafeActionViewModel$cafeActionBadgeOn$10.J$1 = v1;
                return noticeCafeActionViewModel$cafeActionBadgeOn$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((Number)object0).longValue(), ((Number)object1).longValue(), ((Boolean)object2).booleanValue(), ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                long v = this.J$0;
                long v1 = this.J$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return ((i)NoticeCafeActionViewModel.this.getSelectedSubTab()).getValue() != MyNoticeCafeActionSubTab.NewComment || v <= v1 ? a.boxBoolean(false) : a.boxBoolean(true);
            }
        }), E0.getViewModelScope(this), c0.Companion.getLazily(), Boolean.FALSE);
        this.x = j.stateIn(j.combine(h1, h3, r0, new U7.r(null) {
            long J$0;
            long J$1;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                super(4, d0);
            }

            public final Object invoke(long v, long v1, boolean z, d d0) {
                net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.newCommentBadgeOn.1 noticeCafeActionViewModel$newCommentBadgeOn$10 = new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.newCommentBadgeOn.1(NoticeCafeActionViewModel.this, d0);
                noticeCafeActionViewModel$newCommentBadgeOn$10.J$0 = v;
                noticeCafeActionViewModel$newCommentBadgeOn$10.J$1 = v1;
                return noticeCafeActionViewModel$newCommentBadgeOn$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((Number)object0).longValue(), ((Number)object1).longValue(), ((Boolean)object2).booleanValue(), ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                long v = this.J$0;
                long v1 = this.J$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return ((i)NoticeCafeActionViewModel.this.getSelectedSubTab()).getValue() != MyNoticeCafeActionSubTab.Action || v <= v1 ? a.boxBoolean(false) : a.boxBoolean(true);
            }
        }), E0.getViewModelScope(this), c0.Companion.getLazily(), Boolean.FALSE);
    }

    public final e0 getCafeActionBadgeOn() {
        return this.w;
    }

    public final t getCafeActionCount() {
        return this.t;
    }

    public final e0 getNewCommentBadgeOn() {
        return this.x;
    }

    public final t getNewCommentCount() {
        return this.u;
    }

    public final t getSelectedSubTab() {
        return this.v;
    }

    public final MyNoticeCafeActionSubTab getSubTab() {
        return (MyNoticeCafeActionSubTab)((i)this.v).getValue();
    }

    public final N0 postCafeActionCount(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $count;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                this.$count = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.postCafeActionCount.1(NoticeCafeActionViewModel.this, this.$count, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.postCafeActionCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeCafeActionViewModel.this.emit(NoticeCafeActionViewModel.this.getCafeActionCount(), a.boxInt(this.$count), this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 postNewCommentCount(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $count;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                this.$count = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.postNewCommentCount.1(NoticeCafeActionViewModel.this, this.$count, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.postNewCommentCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeCafeActionViewModel.this.emit(NoticeCafeActionViewModel.this.getNewCommentCount(), a.boxInt(this.$count), this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setLastAccessTime(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        A.checkNotNullParameter(myNoticeCafeActionSubTab0, "subTab");
        return CafeStateViewModel.launch$default(this, null, new p(myNoticeCafeActionSubTab0, null) {
            final MyNoticeCafeActionSubTab $subTab;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                this.$subTab = myNoticeCafeActionSubTab0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setLastAccessTime.1(NoticeCafeActionViewModel.this, this.$subTab, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setLastAccessTime.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeCafeActionViewModel.this.r.setCafeActionLastTime(this.$subTab, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setSubTab(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        A.checkNotNullParameter(myNoticeCafeActionSubTab0, "subTab");
        return CafeStateViewModel.launch$default(this, null, new p(myNoticeCafeActionSubTab0, null) {
            final MyNoticeCafeActionSubTab $subTab;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                this.$subTab = myNoticeCafeActionSubTab0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setSubTab.1(NoticeCafeActionViewModel.this, this.$subTab, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setSubTab.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeCafeActionViewModel.this.emit(NoticeCafeActionViewModel.this.getSelectedSubTab(), this.$subTab, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setVisibleState(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $visible;
            int label;

            {
                NoticeCafeActionViewModel.this = noticeCafeActionViewModel0;
                this.$visible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setVisibleState.1(NoticeCafeActionViewModel.this, this.$visible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel.setVisibleState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeCafeActionViewModel.this.emit(NoticeCafeActionViewModel.this.s, a.boxBoolean(this.$visible), this) == object1 ? object1 : L.INSTANCE;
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
}

