package net.daum.android.cafe.activity.notice.cafeaction;

import U7.l;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeEventFeature;
import net.daum.android.cafe.activity.notice.b0;
import net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase;
import net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeNewCommentUseCase;
import net.daum.android.cafe.activity.notice.cafeaction.usecase.c;
import net.daum.android.cafe.activity.notice.cafeaction.usecase.d;
import net.daum.android.cafe.activity.notice.cafeaction.usecase.e;
import net.daum.android.cafe.activity.notice.f0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u00011BC\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u001D\u001A\u00020\u001EJ\u0006\u0010\u001F\u001A\u00020 J\u0006\u0010!\u001A\u00020\"J\u001C\u0010#\u001A\u00020$2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\'0&2\u0006\u0010(\u001A\u00020)J\n\u0010*\u001A\u0004\u0018\u00010\u001AH\u0002J\u000E\u0010+\u001A\u00020$2\u0006\u0010,\u001A\u00020)J\b\u0010-\u001A\u00020$H\u0002J\b\u0010.\u001A\u00020$H\u0002J\u0016\u0010/\u001A\u00020\u001E2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\'0&H\u0002J\u0016\u00100\u001A\u00020\u001E2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\'0&H\u0002R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u001A0\u0019\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C\u00A8\u00062"}, d2 = {"Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionSubViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "deleteNoticeCafeActionUseCase", "Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/DeleteNoticeCafeActionUseCase;", "deleteNoticeNewCommentUseCase", "Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/DeleteNoticeNewCommentUseCase;", "getCafeActionListsUseCase", "Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/GetCafeActionListsUseCase;", "removeAllNoticeNewCommentUseCase", "Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/RemoveAllNoticeNewCommentUseCase;", "resetAllNoticeUseCase", "Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/ResetAllNoticeUseCase;", "eventFeature", "Lnet/daum/android/cafe/activity/notice/MyNoticeEventFeature;", "selectedSubTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "<init>", "(Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/DeleteNoticeCafeActionUseCase;Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/DeleteNoticeNewCommentUseCase;Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/GetCafeActionListsUseCase;Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/RemoveAllNoticeNewCommentUseCase;Lnet/daum/android/cafe/activity/notice/cafeaction/usecase/ResetAllNoticeUseCase;Lnet/daum/android/cafe/activity/notice/MyNoticeEventFeature;Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;)V", "getSelectedSubTab", "()Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "noticeCafeActionEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/notice/NoticeUIEvent;", "getNoticeCafeActionEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "observeNoticeEvent", "Lkotlinx/coroutines/Job;", "getEmptyViewLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getDeleteResId", "", "deleteAction", "", "selectedList", "", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "isSelectedAll", "", "getActionEvent", "loadData", "isReload", "resetAllCafeActionData", "resetAllNewCommentData", "removeCafeAction", "removeNoticeNewComment", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeActionSubViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final DeleteNoticeCafeActionUseCase r;
    public final DeleteNoticeNewCommentUseCase s;
    public final c t;
    public final d u;
    public final e v;
    public final MyNoticeEventFeature w;
    public final MyNoticeCafeActionSubTab x;
    public final t y;

    public NoticeCafeActionSubViewModel(DeleteNoticeCafeActionUseCase deleteNoticeCafeActionUseCase0, DeleteNoticeNewCommentUseCase deleteNoticeNewCommentUseCase0, c c0, d d0, e e0, MyNoticeEventFeature myNoticeEventFeature0, MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        A.checkNotNullParameter(deleteNoticeCafeActionUseCase0, "deleteNoticeCafeActionUseCase");
        A.checkNotNullParameter(deleteNoticeNewCommentUseCase0, "deleteNoticeNewCommentUseCase");
        A.checkNotNullParameter(c0, "getCafeActionListsUseCase");
        A.checkNotNullParameter(d0, "removeAllNoticeNewCommentUseCase");
        A.checkNotNullParameter(e0, "resetAllNoticeUseCase");
        A.checkNotNullParameter(myNoticeEventFeature0, "eventFeature");
        A.checkNotNullParameter(myNoticeCafeActionSubTab0, "selectedSubTab");
        super(null, 1, null);
        this.r = deleteNoticeCafeActionUseCase0;
        this.s = deleteNoticeNewCommentUseCase0;
        this.t = c0;
        this.u = d0;
        this.v = e0;
        this.w = myNoticeEventFeature0;
        this.x = myNoticeCafeActionSubTab0;
        this.y = CafeFlow.Companion.stateFlow();
    }

    public static final f0 access$getActionEvent(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0) {
        return (f0)((i)noticeCafeActionSubViewModel0.y).getValue();
    }

    public static final DeleteNoticeCafeActionUseCase access$getDeleteNoticeCafeActionUseCase$p(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0) {
        return noticeCafeActionSubViewModel0.r;
    }

    public static final DeleteNoticeNewCommentUseCase access$getDeleteNoticeNewCommentUseCase$p(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0) {
        return noticeCafeActionSubViewModel0.s;
    }

    public final void deleteAction(List list0, boolean z) {
        List list2;
        List list1;
        A.checkNotNullParameter(list0, "selectedList");
        t t0 = this.y;
        switch(m.$EnumSwitchMapping$0[this.x.ordinal()]) {
            case 1: {
                if(z) {
                    f0 f00 = (f0)((i)t0).getValue();
                    if(f00 == null) {
                        list1 = h0.emptyList();
                    }
                    else {
                        list1 = f00.getNoticeNewComment();
                        if(list1 == null) {
                            list1 = h0.emptyList();
                        }
                    }
                    CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.v.invoke("activity"), new NoticeCafeActionSubViewModel.resetAllCafeActionData.1(this, list1, null)), new NoticeCafeActionSubViewModel.resetAllCafeActionData.2(this, null)), null, 1, null);
                    return;
                }
                CafeStateViewModel.launch$default(this, null, new NoticeCafeActionSubViewModel.removeCafeAction.1(this, list0, null), 1, null);
                return;
            }
            case 2: {
                if(z) {
                    f0 f01 = (f0)((i)t0).getValue();
                    if(f01 == null) {
                        list2 = h0.emptyList();
                    }
                    else {
                        list2 = f01.getNoticeActionList();
                        if(list2 == null) {
                            list2 = h0.emptyList();
                        }
                    }
                    CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.u.invoke(), new NoticeCafeActionSubViewModel.resetAllNewCommentData.1(this, list2, null)), new NoticeCafeActionSubViewModel.resetAllNewCommentData.2(this, null)), null, 1, null);
                    return;
                }
                CafeStateViewModel.launch$default(this, null, new NoticeCafeActionSubViewModel.removeNoticeNewComment.1(this, list0, null), 1, null);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final int getDeleteResId() {
        switch(m.$EnumSwitchMapping$0[this.x.ordinal()]) {
            case 1: {
                return Z0.MyNoticeView_cafe_action_delete_confirm;
            }
            case 2: {
                return Z0.MyNoticeView_new_comment_delete_confirm;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final ErrorLayoutType getEmptyViewLayout() {
        switch(m.$EnumSwitchMapping$0[this.x.ordinal()]) {
            case 1: {
                return ErrorLayoutType.EMPTY_NOTICE_CAFE_ACTION;
            }
            case 2: {
                return ErrorLayoutType.EMPTY_NOTICE_NEW_ARTICLE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final t getNoticeCafeActionEvent() {
        return this.y;
    }

    public final MyNoticeCafeActionSubTab getSelectedSubTab() {
        return this.x;
    }

    public final void loadData(boolean z) {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.onStart(this.t.invoke(), new l(z, null) {
            final boolean $isReload;
            int label;

            {
                NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
                this.$isReload = z;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.1(NoticeCafeActionSubViewModel.this, this.$isReload, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b0 b00 = new b0(new Loading(O7.a.boxBoolean(this.$isReload)), null, null, 6, null);
                        this.label = 1;
                        return NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), b00, this) == object1 ? object1 : L.INSTANCE;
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
        }), new p(z, null) {
            final boolean $isReload;
            Object L$0;
            int label;

            {
                NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
                this.$isReload = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.2(NoticeCafeActionSubViewModel.this, this.$isReload, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((net.daum.android.cafe.activity.notice.cafeaction.usecase.a)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(net.daum.android.cafe.activity.notice.cafeaction.usecase.a a0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.2)this.create(a0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.activity.notice.cafeaction.usecase.a a0 = (net.daum.android.cafe.activity.notice.cafeaction.usecase.a)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b0 b00 = new b0(new Success(O7.a.boxBoolean(this.$isReload)), a0.getActionList(), a0.getNewCommentList());
                        this.L$0 = null;
                        this.label = 1;
                        return NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), b00, this) == object1 ? object1 : L.INSTANCE;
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
        }), new p(null) {
            Object L$0;
            int label;

            {
                NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.3(NoticeCafeActionSubViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.loadData.3)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b0 b00 = new b0(new Error(ocafeError$Api0, null, false, 6, null), null, null, 6, null);
                        this.L$0 = null;
                        this.label = 1;
                        return NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), b00, this) == object1 ? object1 : O7.a.boxBoolean(true);
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return O7.a.boxBoolean(true);
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }), null, 1, null);
    }

    public final N0 observeNoticeEvent() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.observeNoticeEvent.1(NoticeCafeActionSubViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.observeNoticeEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(net.daum.android.cafe.activity.notice.d.class);
                        net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.observeNoticeEvent.1.1 noticeCafeActionSubViewModel$observeNoticeEvent$1$10 = new l(null) {
                            int label;

                            {
                                NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.observeNoticeEvent.1.1(NoticeCafeActionSubViewModel.this, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel.observeNoticeEvent.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                NoticeCafeActionSubViewModel.this.loadData(true);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return NoticeCafeActionSubViewModel.this.w.observeNoticeEvent(d0, noticeCafeActionSubViewModel$observeNoticeEvent$1$10, this) == object1 ? object1 : L.INSTANCE;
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

