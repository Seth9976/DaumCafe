package androidx.compose.foundation;

import U7.p;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.IntRef;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public final class DefaultDebugIndication.DefaultDebugIndicationInstance extends v implements r {
    public final m o;
    public boolean p;
    public boolean q;
    public boolean r;

    public DefaultDebugIndication.DefaultDebugIndicationInstance(m m0) {
        super();
        this.o = m0;
    }

    public static final boolean access$isFocused$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0) {
        return defaultDebugIndication$DefaultDebugIndicationInstance0.r;
    }

    public static final boolean access$isHovered$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0) {
        return defaultDebugIndication$DefaultDebugIndicationInstance0.q;
    }

    public static final boolean access$isPressed$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0) {
        return defaultDebugIndication$DefaultDebugIndicationInstance0.p;
    }

    public static final void access$setFocused$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0, boolean z) {
        defaultDebugIndication$DefaultDebugIndicationInstance0.r = z;
    }

    public static final void access$setHovered$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0, boolean z) {
        defaultDebugIndication$DefaultDebugIndicationInstance0.q = z;
    }

    public static final void access$setPressed$p(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndication$DefaultDebugIndicationInstance0, boolean z) {
        defaultDebugIndication$DefaultDebugIndicationInstance0.p = z;
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        ((Y)f0).drawContent();
        if(this.p) {
            DrawScope.drawRect-n-J9OG0$default(((Y)f0), b0.copy-wmQWz5c$default(b0.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, ((Y)f0).getSize-NH-jbRc(), 0.0f, null, null, 0, 0x7A, null);
            return;
        }
        if(this.q || this.r) {
            DrawScope.drawRect-n-J9OG0$default(((Y)f0), b0.copy-wmQWz5c$default(b0.Companion.getBlack-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, ((Y)f0).getSize-NH-jbRc(), 0.0f, null, null, 0, 0x7A, null);
        }
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            int label;

            {
                DefaultDebugIndication.DefaultDebugIndicationInstance.this = defaultDebugIndication$DefaultDebugIndicationInstance0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance.onAttach.1(DefaultDebugIndication.DefaultDebugIndicationInstance.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance.onAttach.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
                        Ref.IntRef ref$IntRef2 = new Ref.IntRef();
                        h h0 = DefaultDebugIndication.DefaultDebugIndicationInstance.this.o.getInteractions();
                        C c0 = new C(ref$IntRef0, ref$IntRef1, ref$IntRef2, DefaultDebugIndication.DefaultDebugIndicationInstance.this);
                        this.label = 1;
                        return h0.collect(c0, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }
}

