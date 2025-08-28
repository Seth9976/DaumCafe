package androidx.compose.foundation.layout;

import G0.k;
import O7.d;
import U7.p;
import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.Animatable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", f = "WindowInsetsConnection.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsNestedScrollConnection.fling.3 extends SuspendLambda implements p {
    final WindowInsetsAnimationController $animationController;
    final int $current;
    final float $flingAmount;
    final int $target;
    final boolean $targetShown;
    private Object L$0;
    int label;

    public WindowInsetsNestedScrollConnection.fling.3(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, int v, int v1, float f, WindowInsetsAnimationController windowInsetsAnimationController0, boolean z, kotlin.coroutines.d d0) {
        WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
        this.$current = v;
        this.$target = v1;
        this.$flingAmount = f;
        this.$animationController = windowInsetsAnimationController0;
        this.$targetShown = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new WindowInsetsNestedScrollConnection.fling.3(WindowInsetsNestedScrollConnection.this, this.$current, this.$target, this.$flingAmount, this.$animationController, this.$targetShown, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((WindowInsetsNestedScrollConnection.fling.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        N0 n00 = l.launch$default(((V)this.L$0), null, null, new p(this.$target, this.$flingAmount, this.$animationController, this.$targetShown, WindowInsetsNestedScrollConnection.this, null) {
            final WindowInsetsAnimationController $animationController;
            final int $current;
            final float $flingAmount;
            final int $target;
            final boolean $targetShown;
            int label;

            {
                this.$current = v;
                this.$target = v1;
                this.$flingAmount = f;
                this.$animationController = windowInsetsAnimationController0;
                this.$targetShown = z;
                WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.3.1(this.$current, this.$target, this.$flingAmount, this.$animationController, this.$targetShown, WindowInsetsNestedScrollConnection.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Animatable animatable0 = androidx.compose.animation.core.a.Animatable$default(this.$current, 0.0f, 2, null);
                        androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.3.1.1 windowInsetsNestedScrollConnection$fling$3$1$10 = new U7.l() {
                            {
                                WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Animatable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Animatable animatable0) {
                                float f = ((Number)animatable0.getValue()).floatValue();
                                WindowInsetsNestedScrollConnection.access$adjustInsets(WindowInsetsNestedScrollConnection.this, f);
                            }
                        };
                        this.label = 1;
                        if(Animatable.animateTo$default(animatable0, O7.a.boxFloat(this.$target), null, O7.a.boxFloat(this.$flingAmount), windowInsetsNestedScrollConnection$fling$3$1$10, this, 2, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                k.s(this.$animationController, this.$targetShown);
                WindowInsetsNestedScrollConnection.access$setAnimationController$p(WindowInsetsNestedScrollConnection.this, null);
                return L.INSTANCE;
            }
        }, 3, null);
        WindowInsetsNestedScrollConnection.access$setAnimationJob$p(WindowInsetsNestedScrollConnection.this, n00);
        return L.INSTANCE;
    }
}

