package androidx.compose.material3;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.w;
import com.google.common.base.z;
import i0.a;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "children", "invoke", "(LU7/p;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnackbarHostKt.FadeInFadeOutWithScale.1.1 extends Lambda implements q {
    final p2 $current;
    final p2 $key;
    final List $keys;
    final E0 $state;

    public SnackbarHostKt.FadeInFadeOutWithScale.1.1(p2 p20, p2 p21, List list0, E0 e00) {
        this.$key = p20;
        this.$current = p21;
        this.$keys = list0;
        this.$state = e00;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((p)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(p p0, o o0, int v) {
        int v1 = (v & 6) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
        if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        boolean z = A.areEqual(this.$key, this.$current);
        int v2 = z && a.fastFilterNotNull(this.$keys).size() != 1 ? 75 : 0;
        androidx.compose.animation.core.E0 e00 = f.tween((z ? 150 : 75), v2, G.getLinearEasing());
        s s0 = (s)o0;
        boolean z1 = s0.changed(this.$key);
        boolean z2 = s0.changedInstance(this.$state);
        p2 p20 = this.$key;
        E0 e01 = this.$state;
        Object object0 = s0.rememberedValue();
        if((z1 | z2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.a(e01) {
                final p2 $key;
                final E0 $state;

                {
                    this.$key = p20;
                    this.$state = e00;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    if(!A.areEqual(this.$key, this.$state.getCurrent())) {
                        n0.removeAll(this.$state.getItems(), new l() {
                            final p2 $key;

                            {
                                this.$key = p20;
                                super(1);
                            }

                            public final Boolean invoke(D0 d00) {
                                return Boolean.valueOf(A.areEqual(d00.getKey(), this.$key));
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((D0)object0));
                            }
                        });
                        b1 b10 = this.$state.getScope();
                        if(b10 != null) {
                            ((RecomposeScopeImpl)b10).invalidate();
                        }
                    }
                }
            };
            s0.updateRememberedValue(object0);
        }
        a2 a20 = SnackbarHostKt.access$animatedOpacity(e00, z, ((U7.a)object0), s0, 0, 0);
        a2 a21 = SnackbarHostKt.access$animatedScale(f.tween((z ? 150 : 75), v2, G.getFastOutSlowInEasing()), z, s0, 0);
        float f = ((Number)a21.getValue()).floatValue();
        float f1 = ((Number)a21.getValue()).floatValue();
        float f2 = ((Number)a20.getValue()).floatValue();
        w w0 = w0.graphicsLayer-Ap8cVGQ$default(w.Companion, f, f1, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFF8, null);
        boolean z3 = s0.changed(this.$key);
        p2 p21 = this.$key;
        Object object1 = s0.rememberedValue();
        if(z3 || object1 == o.Companion.getEmpty()) {
            object1 = new l() {
                final p2 $key;

                {
                    this.$key = p20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.semantics.w w0) {
                    SemanticsPropertiesKt.setLiveRegion-hR3wRGc(w0, h.Companion.getPolite-0phEisY());
                    SemanticsPropertiesKt.dismiss$default(w0, null, new U7.a() {
                        final p2 $key;

                        {
                            this.$key = p20;
                            super(0);
                        }

                        public final Boolean invoke() {
                            ((s2)this.$key).dismiss();
                            return true;
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    }, 1, null);
                }
            };
            s0.updateRememberedValue(object1);
        }
        w w1 = androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object1), 1, null);
        androidx.compose.ui.layout.n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
        F f3 = s0.getCurrentCompositionLocalMap();
        w w2 = n.materializeModifier(s0, w1);
        androidx.compose.ui.node.f f4 = androidx.compose.ui.node.g.Companion;
        U7.a a0 = f4.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f4, s0, n00, s0, f3);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p1);
        }
        Updater.set-impl(s0, w2, f4.getSetModifier());
        p0.invoke(s0, ((int)(v1 & 14)));
        s0.endNode();
    }
}

