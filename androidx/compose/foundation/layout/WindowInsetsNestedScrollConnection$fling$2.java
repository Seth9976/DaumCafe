package androidx.compose.foundation.layout;

import G0.k;
import O7.d;
import U7.p;
import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", f = "WindowInsetsConnection.android.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsNestedScrollConnection.fling.2 extends SuspendLambda implements p {
    final WindowInsetsAnimationController $animationController;
    final int $current;
    final Ref.FloatRef $endVelocity;
    final float $flingAmount;
    final int $hidden;
    final int $shown;
    final j1 $spec;
    final boolean $targetShown;
    private Object L$0;
    int label;

    public WindowInsetsNestedScrollConnection.fling.2(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, int v, float f, j1 j10, int v1, int v2, Ref.FloatRef ref$FloatRef0, WindowInsetsAnimationController windowInsetsAnimationController0, boolean z, kotlin.coroutines.d d0) {
        WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
        this.$current = v;
        this.$flingAmount = f;
        this.$spec = j10;
        this.$hidden = v1;
        this.$shown = v2;
        this.$endVelocity = ref$FloatRef0;
        this.$animationController = windowInsetsAnimationController0;
        this.$targetShown = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new WindowInsetsNestedScrollConnection.fling.2(WindowInsetsNestedScrollConnection.this, this.$current, this.$flingAmount, this.$spec, this.$hidden, this.$shown, this.$endVelocity, this.$animationController, this.$targetShown, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((WindowInsetsNestedScrollConnection.fling.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                N0 n00 = l.launch$default(((V)this.L$0), null, null, new p(this.$flingAmount, this.$spec, this.$hidden, this.$shown, WindowInsetsNestedScrollConnection.this, this.$endVelocity, this.$animationController, this.$targetShown, null) {
                    final WindowInsetsAnimationController $animationController;
                    final int $current;
                    final Ref.FloatRef $endVelocity;
                    final float $flingAmount;
                    final int $hidden;
                    final int $shown;
                    final j1 $spec;
                    final boolean $targetShown;
                    int label;

                    {
                        this.$current = v;
                        this.$flingAmount = f;
                        this.$spec = j10;
                        this.$hidden = v1;
                        this.$shown = v2;
                        WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
                        this.$endVelocity = ref$FloatRef0;
                        this.$animationController = windowInsetsAnimationController0;
                        this.$targetShown = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.2.1(this.$current, this.$flingAmount, this.$spec, this.$hidden, this.$shown, WindowInsetsNestedScrollConnection.this, this.$endVelocity, this.$animationController, this.$targetShown, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.2.1.1 windowInsetsNestedScrollConnection$fling$2$1$10 = new p(this.$shown, WindowInsetsNestedScrollConnection.this, this.$endVelocity, this.$animationController, this.$targetShown) {
                                    final WindowInsetsAnimationController $animationController;
                                    final Ref.FloatRef $endVelocity;
                                    final int $hidden;
                                    final int $shown;
                                    final boolean $targetShown;

                                    {
                                        this.$hidden = v;
                                        this.$shown = v1;
                                        WindowInsetsNestedScrollConnection.this = windowInsetsNestedScrollConnection0;
                                        this.$endVelocity = ref$FloatRef0;
                                        this.$animationController = windowInsetsAnimationController0;
                                        this.$targetShown = z;
                                        super(2);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(float f, float f1) {
                                        if(f <= ((float)this.$shown) && ((float)this.$hidden) <= f) {
                                            WindowInsetsNestedScrollConnection.access$adjustInsets(WindowInsetsNestedScrollConnection.this, f);
                                            return;
                                        }
                                        this.$endVelocity.element = f1;
                                        k.s(this.$animationController, this.$targetShown);
                                        WindowInsetsNestedScrollConnection.access$setAnimationController$p(WindowInsetsNestedScrollConnection.this, null);
                                        N0 n00 = WindowInsetsNestedScrollConnection.access$getAnimationJob$p(WindowInsetsNestedScrollConnection.this);
                                        if(n00 != null) {
                                            n00.cancel(new WindowInsetsAnimationCancelledException());
                                        }
                                    }
                                };
                                this.label = 1;
                                return SuspendAnimationKt.animateDecay(this.$current, this.$flingAmount, this.$spec, windowInsetsNestedScrollConnection$fling$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                }, 3, null);
                WindowInsetsNestedScrollConnection.access$setAnimationJob$p(WindowInsetsNestedScrollConnection.this, n00);
                N0 n01 = WindowInsetsNestedScrollConnection.access$getAnimationJob$p(WindowInsetsNestedScrollConnection.this);
                if(n01 != null) {
                    this.label = 1;
                    if(n01.join(this) == object1) {
                        return object1;
                    }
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
        WindowInsetsNestedScrollConnection.access$setAnimationJob$p(WindowInsetsNestedScrollConnection.this, null);
        return L.INSTANCE;
    }
}

