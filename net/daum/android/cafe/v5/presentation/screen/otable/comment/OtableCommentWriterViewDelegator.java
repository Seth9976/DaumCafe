package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Q9.h;
import U7.p;
import io.reactivex.disposables.b;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.base.M;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import y7.c;

public final class OtableCommentWriterViewDelegator implements M {
    public static final int $stable = 0;
    public static final w Companion = null;
    public static final int MAX_IMAGE_ATTACH_COUNT = 5;
    public final CafeNewBaseFragment b;
    public final OtableWriteCommentViewModel c;
    public final x d;
    public final OtableCommentWriterView e;
    public final long f;
    public b g;
    public final l h;
    public t pickPhotoProcessorFactory;

    static {
        OtableCommentWriterViewDelegator.Companion = new w(null);
        OtableCommentWriterViewDelegator.$stable = 8;
    }

    public OtableCommentWriterViewDelegator(CafeNewBaseFragment cafeNewBaseFragment0, OtableWriteCommentViewModel otableWriteCommentViewModel0, x x0, OtableCommentWriterView otableCommentWriterView0, long v) {
        A.checkNotNullParameter(cafeNewBaseFragment0, "fragment");
        A.checkNotNullParameter(otableWriteCommentViewModel0, "viewModel");
        A.checkNotNullParameter(x0, "listener");
        A.checkNotNullParameter(otableCommentWriterView0, "commentWriter");
        super();
        this.b = cafeNewBaseFragment0;
        this.c = otableWriteCommentViewModel0;
        this.d = x0;
        this.e = otableCommentWriterView0;
        this.f = v;
        this.h = n.lazy(new u(this, 0));
        otableCommentWriterView0.setListener(new y(this));
    }

    public final void a(Runnable runnable0) {
        b b0 = this.g;
        if(b0 != null) {
            b0.dispose();
        }
        OtableCommentWriterView otableCommentWriterView0 = this.e;
        if(otableCommentWriterView0.hasWindowFocus()) {
            runnable0.run();
            otableCommentWriterView0.display(true);
            this.d.hideTabBar();
            return;
        }
        this.g = v7.A.interval(50L, TimeUnit.MILLISECONDS).take(20L).observeOn(c.mainThread()).filter(new v(new net.daum.android.cafe.v5.presentation.screen.otable.comment.n(this, 1))).take(1L).subscribe(new o(new O(this, runnable0, 6), 1), new o(new i(26), 2));
    }

    public static final net.daum.android.cafe.activity.photo.w access$getPickPhotoProcessor(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0) {
        return (net.daum.android.cafe.activity.photo.w)otableCommentWriterViewDelegator0.h.getValue();
    }

    public final OtableCommentWriterView getCommentWriter() {
        return this.e;
    }

    public final CafeNewBaseFragment getFragment() {
        return this.b;
    }

    public final x getListener() {
        return this.d;
    }

    public final t getPickPhotoProcessorFactory() {
        t t0 = this.pickPhotoProcessorFactory;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("pickPhotoProcessorFactory");
        return null;
    }

    public final long getTableId() {
        return this.f;
    }

    public final OtableWriteCommentViewModel getViewModel() {
        return this.c;
    }

    public final boolean handleOnBackPressed() {
        if(this.e.ifShowingThenHide()) {
            this.d.showTabBar();
            return true;
        }
        return false;
    }

    public final void hideWriteForm() {
        this.d.showTabBar();
        this.e.display(false);
    }

    public final void lazyInit() {
        ((net.daum.android.cafe.activity.photo.w)this.h.getValue()).setPickPhotoResultListener(new z(this));
        this.observeViewModel();
    }

    public final void observeViewModel() {
        r r0 = this.c.getOnCreatedCommentEvent();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.1 otableCommentWriterViewDelegator$observeViewModel$10 = new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentWriterViewDelegator.this = otableCommentWriterViewDelegator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.1(OtableCommentWriterViewDelegator.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((d)object1));
            }

            public final Object invoke(a a0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.1)this.create(a0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                a a0 = (a)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentWriterViewDelegator.this.hideWriteForm();
                OtableCommentWriterViewDelegator.this.getCommentWriter().setSubmitProgress(false);
                OtableCommentWriterViewDelegator.this.getListener().onCreatedComment(a0);
                return L.INSTANCE;
            }
        };
        FlowKt.launchWithLifecycle$default(r0, this.b, null, otableCommentWriterViewDelegator$observeViewModel$10, 2, null);
        r r1 = this.c.getOnUpdatedCommentEvent();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.2 otableCommentWriterViewDelegator$observeViewModel$20 = new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentWriterViewDelegator.this = otableCommentWriterViewDelegator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.2(OtableCommentWriterViewDelegator.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Pair)object0), ((d)object1));
            }

            public final Object invoke(Pair pair0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.2)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Pair pair0 = (Pair)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentWriterViewDelegator.this.hideWriteForm();
                OtableCommentWriterViewDelegator.this.getCommentWriter().setSubmitProgress(false);
                OtableCommentWriterViewDelegator.this.getListener().onUpdatedComment(((OtablePostComment)pair0.component1()), ((Boolean)pair0.component2()).booleanValue());
                return L.INSTANCE;
            }
        };
        FlowKt.launchWithLifecycle$default(r1, this.b, null, otableCommentWriterViewDelegator$observeViewModel$20, 2, null);
        r r2 = this.c.getOnDeletedCommentEvent();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.3 otableCommentWriterViewDelegator$observeViewModel$30 = new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentWriterViewDelegator.this = otableCommentWriterViewDelegator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.3(OtableCommentWriterViewDelegator.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableRequestCommentId)object0), ((d)object1));
            }

            public final Object invoke(OtableRequestCommentId otableRequestCommentId0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.3)this.create(otableRequestCommentId0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableRequestCommentId otableRequestCommentId0 = (OtableRequestCommentId)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentWriterViewDelegator.this.getListener().onDeletedComment(otableRequestCommentId0);
                return L.INSTANCE;
            }
        };
        FlowKt.launchWithLifecycle$default(r2, this.b, null, otableCommentWriterViewDelegator$observeViewModel$30, 2, null);
        r r3 = this.c.getOnErrorUpdatedComment();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.4 otableCommentWriterViewDelegator$observeViewModel$40 = new p(null) {
            int label;

            {
                OtableCommentWriterViewDelegator.this = otableCommentWriterViewDelegator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.4(OtableCommentWriterViewDelegator.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((d)object1));
            }

            public final Object invoke(L l0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.4)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentWriterViewDelegator.this.hideWriteForm();
                OtableCommentWriterViewDelegator.this.getCommentWriter().setSubmitProgress(false);
                return L.INSTANCE;
            }
        };
        FlowKt.launchWithLifecycle$default(r3, this.b, null, otableCommentWriterViewDelegator$observeViewModel$40, 2, null);
        r r4 = this.c.getOnDetectBlackImagesEvent();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.5 otableCommentWriterViewDelegator$observeViewModel$50 = new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentWriterViewDelegator.this = otableCommentWriterViewDelegator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.5(OtableCommentWriterViewDelegator.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((d)object1));
            }

            public final Object invoke(List list0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator.observeViewModel.5)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentWriterViewDelegator.this.getCommentWriter().setSubmitProgress(false);
                OtableCommentWriterViewDelegator.this.getCommentWriter().markBlackImages(list0);
                return L.INSTANCE;
            }
        };
        FlowKt.launchWithLifecycle$default(r4, this.b, null, otableCommentWriterViewDelegator$observeViewModel$50, 2, null);
    }

    public final void removeComment(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        OtableRequestCommentId otableRequestCommentId0 = otablePostComment0.toRequestCommentId();
        this.c.delete(otableRequestCommentId0);
    }

    public final void setPickPhotoProcessorFactory(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.pickPhotoProcessorFactory = t0;
    }

    public final void showCommentModifyView(OtablePostComment otablePostComment0, boolean z) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        h h0 = new h(this, otablePostComment0, z, 3);
        otablePostComment0.getCommentId();
        this.a(h0);
    }

    public static void showCommentModifyView$default(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0, OtablePostComment otablePostComment0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        otableCommentWriterViewDelegator0.showCommentModifyView(otablePostComment0, z);
    }

    public final void showCommentReplyView(OtablePostComment otablePostComment0, U7.a a0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        Tc.d d0 = new Tc.d(this, 6, otablePostComment0, a0);
        if(this.e.needToConfirmToChangingReplyTarget(otablePostComment0.getCommentId())) {
            U u0 = new U(3, this, d0);
            u u1 = new u(this, 1);
            this.c.showReplyTargetChangedAlert(u0, u1);
            return;
        }
        d0.invoke();
    }

    public static void showCommentReplyView$default(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0, OtablePostComment otablePostComment0, U7.a a0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        otableCommentWriterViewDelegator0.showCommentReplyView(otablePostComment0, a0);
    }

    public final void showCommentWriteView() {
        this.a(new net.daum.android.cafe.v5.presentation.screen.otable.comment.L(this, 2));
    }
}

