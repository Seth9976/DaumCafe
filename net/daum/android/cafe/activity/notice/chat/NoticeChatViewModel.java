package net.daum.android.cafe.activity.notice.chat;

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
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.chat.usecase.c;
import net.daum.android.cafe.model.mynotice.NoticeChatCount;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010&\u001A\u00020\'J\u000E\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020\u001BJ\u0006\u0010+\u001A\u00020\u001BJ\u000E\u0010,\u001A\u00020)2\u0006\u0010-\u001A\u00020\u001BJ\u000E\u0010.\u001A\u00020)2\u0006\u0010/\u001A\u00020\u0014R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000E0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000E0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u001B0\u001A¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0014\u0010\u001E\u001A\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u001FR\u0017\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00140!¢\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0017\u0010$\u001A\b\u0012\u0004\u0012\u00020\u00140!¢\u0006\b\n\u0000\u001A\u0004\b%\u0010#¨\u00060"}, d2 = {"Lnet/daum/android/cafe/activity/notice/chat/NoticeChatViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "getNoticeChatCountUseCase", "Lnet/daum/android/cafe/activity/notice/chat/usecase/GetNoticeChatCountUseCase;", "dataStore", "Lnet/daum/android/cafe/v5/data/local/CafeDataStore;", "<init>", "(Lnet/daum/android/cafe/activity/notice/chat/usecase/GetNoticeChatCountUseCase;Lnet/daum/android/cafe/v5/data/local/CafeDataStore;)V", "userChatReceiveTime", "Lkotlinx/coroutines/flow/Flow;", "", "cafeChatReceiveTime", "userChatLastTime", "cafeChatLastTime", "visibleState", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "noticeChatCountEvent", "Lnet/daum/android/cafe/model/mynotice/NoticeChatCount;", "getNoticeChatCountEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "selectedSubTab", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "getSelectedSubTab", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "isUserChat", "()Z", "userChatBadgeOn", "Lkotlinx/coroutines/flow/StateFlow;", "getUserChatBadgeOn", "()Lkotlinx/coroutines/flow/StateFlow;", "cafeChatBadgeOn", "getCafeChatBadgeOn", "loadUnReadCount", "", "setSubTab", "Lkotlinx/coroutines/Job;", "subTab", "getSubTab", "setLastAccessTime", "tab", "setVisibleState", "visible", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeChatViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final c r;
    public final CafeDataStore s;
    public final r t;
    public final r u;
    public final t v;
    public final e0 w;
    public final e0 x;

    public NoticeChatViewModel(c c0, CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(c0, "getNoticeChatCountUseCase");
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super(null, 1, null);
        this.r = c0;
        this.s = cafeDataStore0;
        h h0 = cafeDataStore0.getUserChatReceiveTime();
        h h1 = cafeDataStore0.getCafeChatReceiveTime();
        h h2 = cafeDataStore0.getUserChatLastTime();
        h h3 = cafeDataStore0.getCafeChatLastTime();
        r r0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.t = r0;
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.stateFlow(MyNoticeChatSubTab.Chat);
        this.w = j.stateIn(j.combine(h0, h2, r0, new U7.r(null) {
            long J$0;
            long J$1;
            int label;

            {
                NoticeChatViewModel.this = noticeChatViewModel0;
                super(4, d0);
            }

            public final Object invoke(long v, long v1, boolean z, d d0) {
                net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.userChatBadgeOn.1 noticeChatViewModel$userChatBadgeOn$10 = new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.userChatBadgeOn.1(NoticeChatViewModel.this, d0);
                noticeChatViewModel$userChatBadgeOn$10.J$0 = v;
                noticeChatViewModel$userChatBadgeOn$10.J$1 = v1;
                return noticeChatViewModel$userChatBadgeOn$10.invokeSuspend(L.INSTANCE);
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
                return NoticeChatViewModel.access$isUserChat(NoticeChatViewModel.this) || v <= v1 ? a.boxBoolean(false) : a.boxBoolean(true);
            }
        }), E0.getViewModelScope(this), c0.Companion.getLazily(), Boolean.FALSE);
        this.x = j.stateIn(j.combine(h1, h3, r0, new U7.r(null) {
            long J$0;
            long J$1;
            int label;

            {
                NoticeChatViewModel.this = noticeChatViewModel0;
                super(4, d0);
            }

            public final Object invoke(long v, long v1, boolean z, d d0) {
                net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.cafeChatBadgeOn.1 noticeChatViewModel$cafeChatBadgeOn$10 = new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.cafeChatBadgeOn.1(NoticeChatViewModel.this, d0);
                noticeChatViewModel$cafeChatBadgeOn$10.J$0 = v;
                noticeChatViewModel$cafeChatBadgeOn$10.J$1 = v1;
                return noticeChatViewModel$cafeChatBadgeOn$10.invokeSuspend(L.INSTANCE);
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
                return !NoticeChatViewModel.access$isUserChat(NoticeChatViewModel.this) || v <= v1 ? a.boxBoolean(false) : a.boxBoolean(true);
            }
        }), E0.getViewModelScope(this), c0.Companion.getLazily(), Boolean.FALSE);
    }

    public static final boolean access$isUserChat(NoticeChatViewModel noticeChatViewModel0) {
        return noticeChatViewModel0.getSubTab().isUserChat();
    }

    public final e0 getCafeChatBadgeOn() {
        return this.x;
    }

    public final r getNoticeChatCountEvent() {
        return this.u;
    }

    public final t getSelectedSubTab() {
        return this.v;
    }

    public final MyNoticeChatSubTab getSubTab() {
        return (MyNoticeChatSubTab)((i)this.v).getValue();
    }

    public final e0 getUserChatBadgeOn() {
        return this.w;
    }

    public final void loadUnReadCount() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.r.invoke(), new p(null) {
            Object L$0;
            int label;

            {
                NoticeChatViewModel.this = noticeChatViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.loadUnReadCount.1(NoticeChatViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((NoticeChatCount)object0), ((d)object1));
            }

            public final Object invoke(NoticeChatCount noticeChatCount0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.loadUnReadCount.1)this.create(noticeChatCount0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                NoticeChatCount noticeChatCount0 = (NoticeChatCount)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        return NoticeChatViewModel.this.emit(NoticeChatViewModel.this.getNoticeChatCountEvent(), noticeChatCount0, this) == object1 ? object1 : L.INSTANCE;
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
        }), null, 1, null);
    }

    public final N0 setLastAccessTime(MyNoticeChatSubTab myNoticeChatSubTab0) {
        A.checkNotNullParameter(myNoticeChatSubTab0, "tab");
        return CafeStateViewModel.launch$default(this, null, new p(myNoticeChatSubTab0, null) {
            final MyNoticeChatSubTab $tab;
            int label;

            {
                NoticeChatViewModel.this = noticeChatViewModel0;
                this.$tab = myNoticeChatSubTab0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setLastAccessTime.1(NoticeChatViewModel.this, this.$tab, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setLastAccessTime.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeChatViewModel.this.s.setCafeChatLastTime(this.$tab, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setSubTab(MyNoticeChatSubTab myNoticeChatSubTab0) {
        A.checkNotNullParameter(myNoticeChatSubTab0, "subTab");
        return CafeStateViewModel.launch$default(this, null, new p(myNoticeChatSubTab0, null) {
            final MyNoticeChatSubTab $subTab;
            int label;

            {
                NoticeChatViewModel.this = noticeChatViewModel0;
                this.$subTab = myNoticeChatSubTab0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setSubTab.1(NoticeChatViewModel.this, this.$subTab, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setSubTab.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeChatViewModel.this.emit(NoticeChatViewModel.this.getSelectedSubTab(), this.$subTab, this) == object1 ? object1 : L.INSTANCE;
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
                NoticeChatViewModel.this = noticeChatViewModel0;
                this.$visible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setVisibleState.1(NoticeChatViewModel.this, this.$visible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel.setVisibleState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeChatViewModel.this.emit(NoticeChatViewModel.this.t, a.boxBoolean(this.$visible), this) == object1 ? object1 : L.INSTANCE;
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

