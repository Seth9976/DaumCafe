package androidx.compose.foundation;

import T.c;
import T.g;
import T.h;
import U7.p;
import android.view.KeyEvent;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.r;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.m;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.w;
import g0.B;
import g0.u;
import java.util.LinkedHashMap;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public abstract class AbstractClickableNode extends m implements h, f, c1, f1, k1 {
    public static final int $stable;
    public r A;
    public i B;
    public final LinkedHashMap C;
    public long D;
    public o E;
    public boolean F;
    public final a G;
    public static final a TraverseKey;
    public o q;
    public Y r;
    public String s;
    public l t;
    public boolean u;
    public U7.a v;
    public final J w;
    public final FocusableNode x;
    public T y;
    public j z;

    static {
        AbstractClickableNode.TraverseKey = new a(null);
        AbstractClickableNode.$stable = 8;
    }

    public AbstractClickableNode(o o0, Y y0, boolean z, String s, l l0, U7.a a0, s s1) {
        super();
        this.q = o0;
        this.r = y0;
        this.s = s;
        this.t = l0;
        this.u = z;
        this.v = a0;
        this.w = new J();
        this.x = new FocusableNode(this.q);
        this.C = new LinkedHashMap();
        this.D = O.i.Companion.getZero-F1C5BW0();
        this.E = this.q;
        this.F = this.q == null && this.r != null;
        this.G = AbstractClickableNode.TraverseKey;
    }

    public static final boolean access$delayPressInteraction(AbstractClickableNode abstractClickableNode0) {
        abstractClickableNode0.getClass();
        return ClickableKt.hasScrollableContainer(abstractClickableNode0) || v.isComposeRootInScrollableContainer(abstractClickableNode0);
    }

    public static final void access$emitHoverEnter(AbstractClickableNode abstractClickableNode0) {
        if(abstractClickableNode0.B == null) {
            i i0 = new i();
            o o0 = abstractClickableNode0.q;
            if(o0 != null) {
                kotlinx.coroutines.l.launch$default(abstractClickableNode0.getCoroutineScope(), null, null, new AbstractClickableNode.emitHoverEnter.1.1(o0, i0, null), 3, null);
            }
            abstractClickableNode0.B = i0;
        }
    }

    public static final void access$emitHoverExit(AbstractClickableNode abstractClickableNode0) {
        i i0 = abstractClickableNode0.B;
        if(i0 != null) {
            androidx.compose.foundation.interaction.j j0 = new androidx.compose.foundation.interaction.j(i0);
            o o0 = abstractClickableNode0.q;
            if(o0 != null) {
                kotlinx.coroutines.l.launch$default(abstractClickableNode0.getCoroutineScope(), null, null, new AbstractClickableNode.emitHoverExit.1.1.1(o0, j0, null), 3, null);
            }
            abstractClickableNode0.B = null;
        }
    }

    public static final r access$getPressInteraction$p(AbstractClickableNode abstractClickableNode0) {
        return abstractClickableNode0.A;
    }

    public static final void access$setPressInteraction$p(AbstractClickableNode abstractClickableNode0, r r0) {
        abstractClickableNode0.A = r0;
    }

    public void applyAdditionalSemantics(w w0) {
    }

    @Override  // androidx.compose.ui.node.f1
    public final void applySemantics(w w0) {
        l l0 = this.t;
        if(l0 != null) {
            A.checkNotNull(l0);
            SemanticsPropertiesKt.setRole-kuIjeqM(w0, l0.unbox-impl());
        }
        SemanticsPropertiesKt.onClick(w0, this.s, new U7.a() {
            {
                AbstractClickableNode.this = abstractClickableNode0;
                super(0);
            }

            public final Boolean invoke() {
                AbstractClickableNode.this.v.invoke();
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        if(this.u) {
            this.x.applySemantics(w0);
        }
        else {
            SemanticsPropertiesKt.disabled(w0);
        }
        this.applyAdditionalSemantics(w0);
    }

    public abstract Object clickPointerInput(H arg1, d arg2);

    public final void e() {
        o o0 = this.q;
        LinkedHashMap linkedHashMap0 = this.C;
        if(o0 != null) {
            r r0 = this.A;
            if(r0 != null) {
                o0.tryEmit(new q(r0));
            }
            i i0 = this.B;
            if(i0 != null) {
                o0.tryEmit(new androidx.compose.foundation.interaction.j(i0));
            }
            for(Object object0: linkedHashMap0.values()) {
                o0.tryEmit(new q(((r)object0)));
            }
        }
        this.A = null;
        this.B = null;
        linkedHashMap0.clear();
    }

    public final void f() {
        if(this.z != null) {
            return;
        }
        Y y0 = this.r;
        if(y0 != null) {
            if(this.q == null) {
                this.q = n.MutableInteractionSource();
            }
            this.x.update(this.q);
            o o0 = this.q;
            A.checkNotNull(o0);
            j j0 = y0.create(o0);
            this.b(j0);
            this.z = j0;
        }
    }

    public final void g(o o0, Y y0, boolean z, String s, l l0, U7.a a0) {
        int v1;
        boolean z1 = false;
        int v = 1;
        if(A.areEqual(this.E, o0)) {
            v1 = 0;
        }
        else {
            this.e();
            this.E = o0;
            this.q = o0;
            v1 = 1;
        }
        if(!A.areEqual(this.r, y0)) {
            this.r = y0;
            v1 = 1;
        }
        FocusableNode focusableNode0 = this.x;
        if(this.u != z) {
            J j0 = this.w;
            if(z) {
                this.b(j0);
                this.b(focusableNode0);
            }
            else {
                this.c(j0);
                this.c(focusableNode0);
                this.e();
            }
            g1.invalidateSemantics(this);
            this.u = z;
        }
        if(!A.areEqual(this.s, s)) {
            this.s = s;
            g1.invalidateSemantics(this);
        }
        if(!A.areEqual(this.t, l0)) {
            this.t = l0;
            g1.invalidateSemantics(this);
        }
        this.v = a0;
        o o1 = this.E;
        if(this.F == (o1 == null && this.r != null)) {
            v = v1;
        }
        else {
            if(o1 == null && this.r != null) {
                z1 = true;
            }
            this.F = z1;
            if(z1 || this.z != null) {
                v = v1;
            }
        }
        if(v != 0) {
            j j1 = this.z;
            if(j1 != null || !this.F) {
                if(j1 != null) {
                    this.c(j1);
                }
                this.z = null;
                this.f();
            }
        }
        focusableNode0.update(this.q);
    }

    @Override  // androidx.compose.ui.v
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return this.G;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.v
    public final void onAttach() {
        if(!this.F) {
            this.f();
        }
        if(this.u) {
            this.b(this.w);
            this.b(this.x);
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public final void onCancelPointerInput() {
        o o0 = this.q;
        if(o0 != null) {
            i i0 = this.B;
            if(i0 != null) {
                o0.tryEmit(new androidx.compose.foundation.interaction.j(i0));
            }
        }
        this.B = null;
        T t0 = this.y;
        if(t0 != null) {
            ((SuspendingPointerInputModifierNodeImpl)t0).onCancelPointerInput();
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public final void onDetach() {
        this.e();
        if(this.E == null) {
            this.q = null;
        }
        j j0 = this.z;
        if(j0 != null) {
            this.c(j0);
        }
        this.z = null;
    }

    @Override  // androidx.compose.ui.focus.f
    public final void onFocusEvent(D d0) {
        if(d0.isFocused()) {
            this.f();
        }
        if(this.u) {
            this.x.onFocusEvent(d0);
        }
    }

    @Override  // T.h
    public final boolean onKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        this.f();
        LinkedHashMap linkedHashMap0 = this.C;
        if(this.u && v.isPress-ZmokQxo(keyEvent0)) {
            if(!linkedHashMap0.containsKey(c.box-impl(g.getKey-ZmokQxo(keyEvent0)))) {
                r r0 = new r(this.D, null);
                linkedHashMap0.put(c.box-impl(g.getKey-ZmokQxo(keyEvent0)), r0);
                if(this.q != null) {
                    kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(r0, null) {
                        final r $press;
                        int label;

                        {
                            AbstractClickableNode.this = abstractClickableNode0;
                            this.$press = r0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.compose.foundation.AbstractClickableNode.onKeyEvent.1(AbstractClickableNode.this, this.$press, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.foundation.AbstractClickableNode.onKeyEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    o o0 = AbstractClickableNode.this.q;
                                    if(o0 != null) {
                                        this.label = 1;
                                        if(o0.emit(this.$press, this) == object1) {
                                            return object1;
                                        }
                                    }
                                    return L.INSTANCE;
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
                return true;
            }
        }
        else if(this.u && v.isClick-ZmokQxo(keyEvent0)) {
            r r1 = (r)linkedHashMap0.remove(c.box-impl(g.getKey-ZmokQxo(keyEvent0)));
            if(r1 != null && this.q != null) {
                kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(r1, null) {
                    final r $it;
                    int label;

                    {
                        AbstractClickableNode.this = abstractClickableNode0;
                        this.$it = r0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.AbstractClickableNode.onKeyEvent.2.1(AbstractClickableNode.this, this.$it, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.AbstractClickableNode.onKeyEvent.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                o o0 = AbstractClickableNode.this.q;
                                if(o0 != null) {
                                    androidx.compose.foundation.interaction.s s0 = new androidx.compose.foundation.interaction.s(this.$it);
                                    this.label = 1;
                                    if(o0.emit(s0, this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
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
            this.v.invoke();
            return true;
        }
        return false;
    }

    @Override  // androidx.compose.ui.node.c1
    public final void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        long v1 = B.getCenter-ozmzZPI(v);
        this.D = O.j.Offset(u.getX-impl(v1), u.getY-impl(v1));
        this.f();
        if(this.u && pointerEventPass0 == PointerEventPass.Main) {
            int v2 = m0.getType-7fucELk();
            androidx.compose.ui.input.pointer.o o0 = androidx.compose.ui.input.pointer.p.Companion;
            if(androidx.compose.ui.input.pointer.p.equals-impl0(v2, o0.getEnter-7fucELk())) {
                kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                    int label;

                    {
                        AbstractClickableNode.this = abstractClickableNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.AbstractClickableNode.onPointerEvent.1(AbstractClickableNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.AbstractClickableNode.onPointerEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        AbstractClickableNode.access$emitHoverEnter(AbstractClickableNode.this);
                        return L.INSTANCE;
                    }
                }, 3, null);
            }
            else if(androidx.compose.ui.input.pointer.p.equals-impl0(v2, o0.getExit-7fucELk())) {
                kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                    int label;

                    {
                        AbstractClickableNode.this = abstractClickableNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.AbstractClickableNode.onPointerEvent.2(AbstractClickableNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.AbstractClickableNode.onPointerEvent.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        AbstractClickableNode.access$emitHoverExit(AbstractClickableNode.this);
                        return L.INSTANCE;
                    }
                }, 3, null);
            }
        }
        if(this.y == null) {
            this.y = (T)this.b(Q.SuspendingPointerInputModifierNode(new p(null) {
                private Object L$0;
                int label;

                {
                    AbstractClickableNode.this = abstractClickableNode0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.AbstractClickableNode.onPointerEvent.3(AbstractClickableNode.this, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(H h0, d d0) {
                    return ((androidx.compose.foundation.AbstractClickableNode.onPointerEvent.3)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((H)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            this.label = 1;
                            return AbstractClickableNode.this.clickPointerInput(((H)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
            }));
        }
        T t0 = this.y;
        if(t0 != null) {
            ((SuspendingPointerInputModifierNodeImpl)t0).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
        }
    }

    @Override  // T.h
    public final boolean onPreKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        return false;
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }
}

