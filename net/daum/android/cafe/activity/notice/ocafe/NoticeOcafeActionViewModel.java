package net.daum.android.cafe.activity.notice.ocafe;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.notice.MyNoticeEventFeature;
import net.daum.android.cafe.activity.notice.e;
import net.daum.android.cafe.activity.notice.f;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001A\u00020\u0012J\u000E\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u0015J\u0006\u0010\u0016\u001A\u00020\u0012R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "eventFeature", "Lnet/daum/android/cafe/activity/notice/MyNoticeEventFeature;", "<init>", "(Lnet/daum/android/cafe/activity/notice/MyNoticeEventFeature;)V", "actionChangedEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "getActionChangedEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "setActionChangedEvent", "(Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;)V", "observeNoticeEvent", "Lkotlinx/coroutines/Job;", "produceEvent", "event", "Lnet/daum/android/cafe/activity/notice/MyNoticeActionEvent;", "clearEvent", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeOcafeActionViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final MyNoticeEventFeature r;
    public t s;

    public NoticeOcafeActionViewModel(MyNoticeEventFeature myNoticeEventFeature0) {
        A.checkNotNullParameter(myNoticeEventFeature0, "eventFeature");
        super(null, 1, null);
        this.r = myNoticeEventFeature0;
        this.s = CafeFlow.Companion.stateFlow(Boolean.FALSE);
    }

    public final N0 clearEvent() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                NoticeOcafeActionViewModel.this = noticeOcafeActionViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.clearEvent.1(NoticeOcafeActionViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.clearEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeOcafeActionViewModel.this.emit(NoticeOcafeActionViewModel.this.getActionChangedEvent(), O7.a.boxBoolean(false), this) == object1 ? object1 : L.INSTANCE;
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

    public final t getActionChangedEvent() {
        return this.s;
    }

    public final N0 observeNoticeEvent() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                NoticeOcafeActionViewModel.this = noticeOcafeActionViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.observeNoticeEvent.1(NoticeOcafeActionViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.observeNoticeEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(e.class);
                        net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.observeNoticeEvent.1.1 noticeOcafeActionViewModel$observeNoticeEvent$1$10 = new l(null) {
                            int label;

                            {
                                NoticeOcafeActionViewModel.this = noticeOcafeActionViewModel0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(d d0) {
                                return new net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.observeNoticeEvent.1.1(NoticeOcafeActionViewModel.this, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.observeNoticeEvent.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return NoticeOcafeActionViewModel.this.emit(NoticeOcafeActionViewModel.this.getActionChangedEvent(), O7.a.boxBoolean(true), this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        this.label = 1;
                        return NoticeOcafeActionViewModel.this.r.observeNoticeEvent(d0, noticeOcafeActionViewModel$observeNoticeEvent$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 produceEvent(f f0) {
        A.checkNotNullParameter(f0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(f0, null) {
            final f $event;
            int label;

            {
                NoticeOcafeActionViewModel.this = noticeOcafeActionViewModel0;
                this.$event = f0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.produceEvent.1(NoticeOcafeActionViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel.produceEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return NoticeOcafeActionViewModel.this.r.produceEvent(this.$event, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setActionChangedEvent(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.s = t0;
    }
}

