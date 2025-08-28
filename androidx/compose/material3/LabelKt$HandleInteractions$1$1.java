package androidx.compose.material3;

import O7.d;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.interaction.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.compose.material3.LabelKt$HandleInteractions$1$1", f = "Label.kt", i = {}, l = {0x70}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class LabelKt.HandleInteractions.1.1 extends SuspendLambda implements p {
    final o $interactionSource;
    final S2 $state;
    int label;

    public LabelKt.HandleInteractions.1.1(o o0, S2 s20, kotlin.coroutines.d d0) {
        this.$interactionSource = o0;
        this.$state = s20;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new LabelKt.HandleInteractions.1.1(this.$interactionSource, this.$state, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((LabelKt.HandleInteractions.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = this.$interactionSource.getInteractions();
                androidx.compose.material3.LabelKt.HandleInteractions.1.1.1 labelKt$HandleInteractions$1$1$10 = new p(null) {
                    final S2 $state;
                    Object L$0;
                    int label;

                    {
                        this.$state = s20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.material3.LabelKt.HandleInteractions.1.1.1(this.$state, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(l l0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.material3.LabelKt.HandleInteractions.1.1.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((l)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        boolean z = true;
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                l l0 = (l)this.L$0;
                                if(((l0 instanceof androidx.compose.foundation.interaction.r ? true : l0 instanceof b) ? true : l0 instanceof i)) {
                                    this.label = 1;
                                    if(this.$state.show(MutatePriority.UserInput, this) == object1) {
                                        return object1;
                                    }
                                }
                                else {
                                    if(!(l0 instanceof s ? true : l0 instanceof c)) {
                                        z = l0 instanceof j;
                                    }
                                    if(z) {
                                        this.$state.dismiss();
                                    }
                                }
                                return L.INSTANCE;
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
                return kotlinx.coroutines.flow.j.collectLatest(h0, labelKt$HandleInteractions$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

