package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.g;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;

public final class FloatingActionButtonElevation.animateElevation.2.1.1 implements i {
    public final ArrayList b;
    public final V c;
    public final FloatingActionButtonElevationAnimatable d;

    public FloatingActionButtonElevation.animateElevation.2.1.1(ArrayList arrayList0, V v0, FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0) {
        super();
        this.b = arrayList0;
        this.c = v0;
        this.d = floatingActionButtonElevationAnimatable0;
    }

    public final Object emit(l l0, d d0) {
        ArrayList arrayList0 = this.b;
        if(l0 instanceof androidx.compose.foundation.interaction.i) {
            arrayList0.add(l0);
        }
        else if(l0 instanceof j) {
            arrayList0.remove(((j)l0).getEnter());
        }
        else if(l0 instanceof f) {
            arrayList0.add(l0);
        }
        else if(l0 instanceof g) {
            arrayList0.remove(((g)l0).getFocus());
        }
        else if(l0 instanceof r) {
            arrayList0.add(l0);
        }
        else if(l0 instanceof s) {
            arrayList0.remove(((s)l0).getPress());
        }
        else if(l0 instanceof q) {
            arrayList0.remove(((q)l0).getPress());
        }
        l l1 = (l)s0.lastOrNull(arrayList0);
        androidx.compose.material3.FloatingActionButtonElevation.animateElevation.2.1.1.1 floatingActionButtonElevation$animateElevation$2$1$1$10 = new p(l1, null) {
            final FloatingActionButtonElevationAnimatable $animatable;
            final l $targetInteraction;
            int label;

            {
                this.$animatable = floatingActionButtonElevationAnimatable0;
                this.$targetInteraction = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.FloatingActionButtonElevation.animateElevation.2.1.1.1(this.$animatable, this.$targetInteraction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.FloatingActionButtonElevation.animateElevation.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$animatable.animateElevation(this.$targetInteraction, this) == object1 ? object1 : L.INSTANCE;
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
        };
        kotlinx.coroutines.l.launch$default(this.c, null, null, floatingActionButtonElevation$animateElevation$2$1$1$10, 3, null);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

