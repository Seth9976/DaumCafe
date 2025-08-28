package net.daum.android.cafe.activity.myfeed;

import U7.p;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.Q;
import net.daum.android.cafe.extension.c0;
import net.daum.android.cafe.util.setting.MyFeedTab;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u000E\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EJ\u000E\u0010\u001F\u001A\u00020\u001C2\u0006\u0010 \u001A\u00020\u000FJ\u0006\u0010!\u001A\u00020\u001CJ\u0006\u0010\"\u001A\u00020\u001CJ\u0006\u0010#\u001A\u00020\u001CR\u0014\u0010\u0006\u001A\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\u00020\u000F8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000F0\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001A¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/extension/SavedStateHandleGetter;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "eventFeature", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "startTabIndex", "", "getStartTabIndex", "()I", "startTabIndexFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "getStartTabIndexFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "event", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEvent;", "getEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "onNewIntent", "Lkotlinx/coroutines/Job;", "intent", "Landroid/content/Intent;", "setCurrentPageIndex", "position", "onStart", "onSubscribeTabSelected", "onReselect", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyFeedViewModel extends CafeStateViewModel implements Q {
    public static final int $stable = 8;
    public final r0 r;
    public final o s;
    public final t t;
    public final r u;

    public MyFeedViewModel(r0 r00, o o0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(o0, "eventFeature");
        super(null, 1, null);
        this.r = r00;
        this.s = o0;
        MyFeedTab myFeedTab0 = (MyFeedTab)this.getHandle().remove("MY_FEED_START_TAB");
        int v = myFeedTab0 == null ? SettingManager.getMyFeedDefaultTab() : myFeedTab0.ordinal();
        this.t = CafeFlow.Companion.stateFlow(v);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public static final int access$getStartTabIndex(MyFeedViewModel myFeedViewModel0) {
        MyFeedTab myFeedTab0 = (MyFeedTab)myFeedViewModel0.getHandle().remove("MY_FEED_START_TAB");
        return myFeedTab0 == null ? SettingManager.getMyFeedDefaultTab() : myFeedTab0.ordinal();
    }

    public final r getEvent() {
        return this.u;
    }

    @Override  // net.daum.android.cafe.extension.Q
    public r0 getHandle() {
        return this.r;
    }

    public final t getStartTabIndexFlow() {
        return this.t;
    }

    public final N0 onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        return CafeStateViewModel.launch$default(this, null, new p(intent0, null) {
            final Intent $intent;
            int label;

            {
                MyFeedViewModel.this = myFeedViewModel0;
                this.$intent = intent0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onNewIntent.1(MyFeedViewModel.this, this.$intent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onNewIntent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Bundle bundle0 = this.$intent.getExtras();
                        c0.updateHandleToBundle(MyFeedViewModel.this, bundle0);
                        Integer integer0 = O7.a.boxInt(MyFeedViewModel.access$getStartTabIndex(MyFeedViewModel.this));
                        this.label = 1;
                        return MyFeedViewModel.this.emit(MyFeedViewModel.this.getStartTabIndexFlow(), integer0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onReselect() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                MyFeedViewModel.this = myFeedViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onReselect.1(MyFeedViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onReselect.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyFeedViewModel.this.s.produceEvent(m.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onStart() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                MyFeedViewModel.this = myFeedViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onStart.1(MyFeedViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onStart.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyFeedViewModel.this.s.produceEvent(l.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onSubscribeTabSelected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                MyFeedViewModel.this = myFeedViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onSubscribeTabSelected.1(MyFeedViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.myfeed.MyFeedViewModel.onSubscribeTabSelected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyFeedViewModel.this.s.produceEvent(k.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setCurrentPageIndex(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $position;
            int label;

            {
                MyFeedViewModel.this = myFeedViewModel0;
                this.$position = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.myfeed.MyFeedViewModel.setCurrentPageIndex.1(MyFeedViewModel.this, this.$position, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.myfeed.MyFeedViewModel.setCurrentPageIndex.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyFeedViewModel.this.emit(MyFeedViewModel.this.getStartTabIndexFlow(), O7.a.boxInt(this.$position), this) == object1 ? object1 : L.INSTANCE;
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

