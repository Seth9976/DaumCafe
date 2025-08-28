package net.daum.android.cafe.activity.notice.cafeaction;

import O7.d;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.M;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.notice.a0;
import net.daum.android.cafe.activity.notice.b0;
import net.daum.android.cafe.activity.notice.f0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel$removeNoticeNewComment$1", f = "NoticeCafeActionSubViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {0x9B, 0xA0, 0xA2, 0xA4}, m = "invokeSuspend", n = {"actionEvent", "actionList", "commentList", "actionEvent", "actionList", "commentList", "actionEvent", "actionList", "commentList", "removedList", "actionEvent", "actionList", "commentList", "removedList"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionSubViewModel.removeNoticeNewComment.1 extends SuspendLambda implements p {
    final List $selectedList;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public NoticeCafeActionSubViewModel.removeNoticeNewComment.1(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0, List list0, kotlin.coroutines.d d0) {
        NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
        this.$selectedList = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new NoticeCafeActionSubViewModel.removeNoticeNewComment.1(NoticeCafeActionSubViewModel.this, this.$selectedList, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionSubViewModel.removeNoticeNewComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f0 f01;
        List list5;
        Object object2;
        List list6;
        f0 f02;
        List list7;
        List list10;
        List list8;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                f02 = NoticeCafeActionSubViewModel.access$getActionEvent(NoticeCafeActionSubViewModel.this);
                if(f02 == null) {
                    list8 = h0.emptyList();
                }
                else {
                    list8 = f02.getNoticeActionList();
                    if(list8 == null) {
                        list8 = h0.emptyList();
                    }
                }
                if(f02 == null) {
                    list10 = new ArrayList();
                }
                else {
                    List list9 = f02.getNoticeNewComment();
                    if(list9 == null) {
                        list10 = new ArrayList();
                    }
                    else {
                        list10 = s0.toMutableList(list9);
                        if(list10 == null) {
                            list10 = new ArrayList();
                        }
                    }
                }
                b0 b00 = new b0(new Loading(O7.a.boxBoolean(false)), null, null, 6, null);
                this.L$0 = null;
                this.L$1 = list8;
                this.L$2 = list10;
                this.label = 1;
                if(NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), b00, this) == object1) {
                    return object1;
                }
                list7 = list8;
                list6 = list10;
                break;
            }
            case 1: {
                list6 = (List)this.L$2;
                list7 = (List)this.L$1;
                f02 = (f0)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                list6 = (List)this.L$2;
                list5 = (List)this.L$1;
                f01 = (f0)this.L$0;
                r.throwOnFailure(object0);
                object2 = object0;
                goto label_61;
            }
            case 3: {
                List list3 = (List)this.L$3;
                List list4 = (List)this.L$2;
                list5 = (List)this.L$1;
                f01 = (f0)this.L$0;
                r.throwOnFailure(object0);
                goto label_71;
            }
            case 4: {
                List list0 = (List)this.L$3;
                List list1 = (List)this.L$2;
                List list2 = (List)this.L$1;
                f0 f00 = (f0)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.L$0 = null;
        this.L$1 = list7;
        this.L$2 = list6;
        this.label = 2;
        object2 = NoticeCafeActionSubViewModel.access$getDeleteNoticeNewCommentUseCase$p(NoticeCafeActionSubViewModel.this).invoke(this.$selectedList, this);
        if(object2 == object1) {
            return object1;
        }
        list5 = list7;
    label_61:
        List list11 = s0.filterNotNull(((Iterable)object2));
        M.asMutableCollection(list6).removeAll(list11);
        a0 a00 = new a0(list5, list6, list11);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 3;
        if(NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), a00, this) == object1) {
            return object1;
        }
    label_71:
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 4;
        return NoticeCafeActionSubViewModel.access$getEventFeature$p(NoticeCafeActionSubViewModel.this).produceEvent(net.daum.android.cafe.activity.notice.d.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
    }
}

