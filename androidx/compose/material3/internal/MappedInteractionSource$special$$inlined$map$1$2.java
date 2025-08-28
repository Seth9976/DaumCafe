package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.s;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class MappedInteractionSource.special..inlined.map.1.2 implements i {
    public final i b;
    public final G c;

    public MappedInteractionSource.special..inlined.map.1.2(i i0, G g0) {
        this.b = i0;
        this.c = g0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        androidx.compose.material3.internal.MappedInteractionSource.special..inlined.map.1.2.1 mappedInteractionSource$special$$inlined$map$1$2$10;
        if(d0 instanceof androidx.compose.material3.internal.MappedInteractionSource.special..inlined.map.1.2.1) {
            mappedInteractionSource$special$$inlined$map$1$2$10 = (androidx.compose.material3.internal.MappedInteractionSource.special..inlined.map.1.2.1)d0;
            int v = mappedInteractionSource$special$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                mappedInteractionSource$special$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        MappedInteractionSource.special..inlined.map.1.2.this = mappedInteractionSource$special$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MappedInteractionSource.special..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                mappedInteractionSource$special$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            mappedInteractionSource$special$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    MappedInteractionSource.special..inlined.map.1.2.this = mappedInteractionSource$special$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MappedInteractionSource.special..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = mappedInteractionSource$special$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(mappedInteractionSource$special$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                l l0 = (l)object0;
                G g0 = this.c;
                if(l0 instanceof androidx.compose.foundation.interaction.r) {
                    androidx.compose.foundation.interaction.r r0 = G.access$mapPress(g0, ((androidx.compose.foundation.interaction.r)l0));
                    g0.b.put(l0, r0);
                    l0 = r0;
                }
                else if(l0 instanceof q) {
                    l0 = (q)l0;
                    androidx.compose.foundation.interaction.r r1 = (androidx.compose.foundation.interaction.r)g0.b.remove(((q)l0).getPress());
                    if(r1 != null) {
                        l0 = new q(r1);
                    }
                }
                else if(l0 instanceof s) {
                    l0 = (s)l0;
                    androidx.compose.foundation.interaction.r r2 = (androidx.compose.foundation.interaction.r)g0.b.remove(((s)l0).getPress());
                    if(r2 != null) {
                        l0 = new s(r2);
                    }
                }
                mappedInteractionSource$special$$inlined$map$1$2$10.label = 1;
                return this.b.emit(l0, mappedInteractionSource$special$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

