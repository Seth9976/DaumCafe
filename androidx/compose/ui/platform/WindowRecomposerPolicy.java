package androidx.compose.ui.platform;

import U7.p;
import android.view.View;
import androidx.compose.runtime.Recomposer;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.android.g;
import kotlinx.coroutines.l;

public final class WindowRecomposerPolicy {
    public static final int $stable;
    public static final WindowRecomposerPolicy INSTANCE;
    public static final AtomicReference a;

    static {
        WindowRecomposerPolicy.INSTANCE = new WindowRecomposerPolicy();  // 初始化器: Ljava/lang/Object;-><init>()V
        WindowRecomposerPolicy.a = new AtomicReference(X1.Companion.getLifecycleAware());
        WindowRecomposerPolicy.$stable = 8;
    }

    public final boolean compareAndSetFactory(X1 x10, X1 x11) {
        AtomicReference atomicReference0 = WindowRecomposerPolicy.a;
        do {
            if(atomicReference0.compareAndSet(x10, x11)) {
                return true;
            }
        }
        while(atomicReference0.get() == x10);
        return false;
    }

    public final Recomposer createAndInstallWindowRecomposer$ui_release(View view0) {
        ((V1)(((X1)WindowRecomposerPolicy.a.get()))).getClass();
        Recomposer recomposer0 = d2.createLifecycleAwareWindowRecomposer$default(view0, null, null, 3, null);
        d2.setCompositionContext(view0, recomposer0);
        d d0 = g.from(view0.getHandler(), "windowRecomposer cleanup").getImmediate();
        androidx.compose.ui.platform.WindowRecomposerPolicy.createAndInstallWindowRecomposer.unsetJob.1 windowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$10 = new p(view0, null) {
            final Recomposer $newRecomposer;
            final View $rootView;
            int label;

            {
                this.$newRecomposer = recomposer0;
                this.$rootView = view0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.ui.platform.WindowRecomposerPolicy.createAndInstallWindowRecomposer.unsetJob.1(this.$newRecomposer, this.$rootView, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.platform.WindowRecomposerPolicy.createAndInstallWindowRecomposer.unsetJob.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            if(this.$newRecomposer.join(this) == object1) {
                                return object1;
                            label_7:
                                r.throwOnFailure(object0);
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            goto label_10;
                        }
                    }
                    case 1: {
                        goto label_7;
                    label_10:
                        if(d2.getCompositionContext(this.$rootView) == this.$newRecomposer) {
                            d2.setCompositionContext(this.$rootView, null);
                        }
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(d2.getCompositionContext(this.$rootView) == this.$newRecomposer) {
                    d2.setCompositionContext(this.$rootView, null);
                }
                return L.INSTANCE;
            }
        };
        view0.addOnAttachStateChangeListener(new Y1(l.launch$default(D0.INSTANCE, d0, null, windowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$10, 2, null)));
        return recomposer0;
    }

    public final X1 getAndSetFactory(X1 x10) {
        return (X1)WindowRecomposerPolicy.a.getAndSet(x10);
    }

    public final void setFactory(X1 x10) {
        WindowRecomposerPolicy.a.set(x10);
    }

    public final Object withFactory(X1 x10, U7.a a0) {
        Object object0;
        X1 x11 = this.getAndSetFactory(x10);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            if(this.compareAndSetFactory(x10, x11)) {
                throw throwable0;
            }
            kotlin.g.addSuppressed(throwable0, new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state"));
            throw throwable0;
        }
        if(!this.compareAndSetFactory(x10, x11)) {
            throw new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state");
        }
        return object0;
    }
}

