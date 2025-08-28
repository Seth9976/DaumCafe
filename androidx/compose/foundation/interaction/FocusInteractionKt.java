package androidx.compose.foundation.interaction;

import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

public abstract class FocusInteractionKt {
    public static final a2 collectIsFocusedAsState(m m0, o o0, int v) {
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(m0) || (v & 6) == 4;
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new p(m0, ((D0)object0), null) {
                final D0 $isFocused;
                final m $this_collectIsFocusedAsState;
                int label;

                {
                    this.$this_collectIsFocusedAsState = m0;
                    this.$isFocused = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState.1.1(this.$this_collectIsFocusedAsState, this.$isFocused, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            ArrayList arrayList0 = new ArrayList();
                            h h0 = this.$this_collectIsFocusedAsState.getInteractions();
                            androidx.compose.foundation.interaction.h h1 = new androidx.compose.foundation.interaction.h(arrayList0, this.$isFocused);
                            this.label = 1;
                            return h0.collect(h1, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(m0, ((p)object1), ((s)o0), v & 14);
        return (D0)object0;
    }
}

