package androidx.compose.material3;

import U7.a;
import U7.p;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.compose.animation.core.Animatable;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1 implements OnBackAnimationCallback {
    public final V a;
    public final Animatable b;
    public final a c;

    public ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1(a a0, Animatable animatable0, V v0) {
        super();
        this.a = v0;
        this.b = animatable0;
        this.c = a0;
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackCancelled() {
        androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackCancelled.1 modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackCancelled$10 = new p(null) {
            final Animatable $predictiveBackProgress;
            int label;

            {
                this.$predictiveBackProgress = animatable0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackCancelled.1(this.$predictiveBackProgress, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackCancelled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return Animatable.animateTo$default(this.$predictiveBackProgress, O7.a.boxFloat(0.0f), null, null, null, this, 14, null) == object1 ? object1 : L.INSTANCE;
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
        l.launch$default(this.a, null, null, modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackCancelled$10, 3, null);
    }

    @Override  // android.window.OnBackInvokedCallback
    public void onBackInvoked() {
        this.c.invoke();
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackProgressed(BackEvent backEvent0) {
        androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackProgressed.1 modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackProgressed$10 = new p(backEvent0, null) {
            final BackEvent $backEvent;
            final Animatable $predictiveBackProgress;
            int label;

            {
                this.$predictiveBackProgress = animatable0;
                this.$backEvent = backEvent0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackProgressed.1(this.$predictiveBackProgress, this.$backEvent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackProgressed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        float f = this.$backEvent.getProgress();
                        Float float0 = O7.a.boxFloat(androidx.compose.material3.internal.L.INSTANCE.transform$material3_release(f));
                        this.label = 1;
                        return this.$predictiveBackProgress.snapTo(float0, this) == object1 ? object1 : L.INSTANCE;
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
        l.launch$default(this.a, null, null, modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackProgressed$10, 3, null);
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackStarted(BackEvent backEvent0) {
        androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackStarted.1 modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackStarted$10 = new p(backEvent0, null) {
            final BackEvent $backEvent;
            final Animatable $predictiveBackProgress;
            int label;

            {
                this.$predictiveBackProgress = animatable0;
                this.$backEvent = backEvent0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackStarted.1(this.$predictiveBackProgress, this.$backEvent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1.onBackStarted.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        float f = this.$backEvent.getProgress();
                        Float float0 = O7.a.boxFloat(androidx.compose.material3.internal.L.INSTANCE.transform$material3_release(f));
                        this.label = 1;
                        return this.$predictiveBackProgress.snapTo(float0, this) == object1 ? object1 : L.INSTANCE;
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
        l.launch$default(this.a, null, null, modalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackStarted$10, 3, null);
    }
}

