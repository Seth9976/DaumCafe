package androidx.compose.foundation.gestures;

import O.j;
import T.b;
import T.f;
import T.h;
import U7.p;
import android.view.KeyEvent;
import androidx.compose.animation.k0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.l0;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.G;
import androidx.compose.ui.focus.u;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.c;
import androidx.compose.ui.input.nestedscroll.e;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import g0.A;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

public final class ScrollableNode extends DragGestureNode implements h, u, N0, f1 {
    public final NestedScrollDispatcher A;
    public final L B;
    public final DefaultFlingBehavior C;
    public final ScrollingLogic D;
    public final ScrollableNestedScrollConnection E;
    public final l F;
    public I G;
    public p H;
    public p I;
    public l0 y;
    public E z;

    public ScrollableNode(S s0, l0 l00, E e0, Orientation orientation0, boolean z, boolean z1, o o0, g g0) {
        super(Q.a, z, o0, orientation0);
        this.y = l00;
        this.z = e0;
        NestedScrollDispatcher nestedScrollDispatcher0 = new NestedScrollDispatcher();
        this.A = nestedScrollDispatcher0;
        this.B = (L)this.b(new L(z));
        DefaultFlingBehavior defaultFlingBehavior0 = new DefaultFlingBehavior(k0.splineBasedDecay(Q.d), null, 2, null);
        this.C = defaultFlingBehavior0;
        l0 l01 = this.y;
        E e1 = this.z;
        E e2 = e1 == null ? defaultFlingBehavior0 : e1;
        ScrollingLogic scrollingLogic0 = new ScrollingLogic(s0, l01, e2, orientation0, z1, nestedScrollDispatcher0);
        this.D = scrollingLogic0;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection0 = new ScrollableNestedScrollConnection(scrollingLogic0, z);
        this.E = scrollableNestedScrollConnection0;
        l l0 = (l)this.b(new l(orientation0, scrollingLogic0, z1, g0));
        this.F = l0;
        this.b(c.nestedScrollModifierNode(scrollableNestedScrollConnection0, nestedScrollDispatcher0));
        this.b(G.FocusTargetModifierNode());
        this.b(new BringIntoViewResponderNode(l0));
        this.b(new androidx.compose.foundation.Q(new U7.l() {
            {
                ScrollableNode.this = scrollableNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(N n0) {
                ScrollableNode.access$getContentInViewNode$p(ScrollableNode.this).onFocusBoundsChanged(n0);
            }
        }));
    }

    public static final l access$getContentInViewNode$p(ScrollableNode scrollableNode0) {
        return scrollableNode0.F;
    }

    public static final DefaultFlingBehavior access$getDefaultFlingBehavior$p(ScrollableNode scrollableNode0) {
        return scrollableNode0.C;
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        focusProperties0.setCanFocus(false);
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        if(this.s && (this.H == null || this.I == null)) {
            this.H = new ScrollableNode.setScrollSemanticsActions.1(this);
            this.I = new ScrollableNode.setScrollSemanticsActions.2(this, null);
        }
        p p0 = this.H;
        if(p0 != null) {
            SemanticsPropertiesKt.scrollBy$default(w0, null, p0, 1, null);
        }
        p p1 = this.I;
        if(p1 != null) {
            SemanticsPropertiesKt.scrollByOffset(w0, p1);
        }
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(p p0, d d0) {
        androidx.compose.foundation.gestures.ScrollableNode.drag.2.1 scrollableNode$drag$2$10 = new p(this.D, null) {
            final p $forEachDelta;
            final ScrollingLogic $this_with;
            private Object L$0;
            int label;

            {
                this.$forEachDelta = p0;
                this.$this_with = scrollingLogic0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.ScrollableNode.drag.2.1(this.$forEachDelta, this.$this_with, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(androidx.compose.foundation.gestures.G g0, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollableNode.drag.2.1)this.create(g0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.foundation.gestures.G)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.ScrollableNode.drag.2.1.1 scrollableNode$drag$2$1$10 = new U7.l(this.$this_with) {
                            final androidx.compose.foundation.gestures.G $$this$scroll;
                            final ScrollingLogic $this_with;

                            {
                                this.$$this$scroll = g0;
                                this.$this_with = scrollingLogic0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((s)object0));
                                return kotlin.L.INSTANCE;
                            }

                            public final void invoke(s s0) {
                                long v = this.$this_with.singleAxisOffset-MK-Hz9U(s0.getDelta-F1C5BW0());
                                int v1 = e.Companion.getUserInput-WNlRxjI();
                                ((U)this.$$this$scroll).scrollByWithOverscroll-OzD1aCk(v, v1);
                            }
                        };
                        this.label = 1;
                        return this.$forEachDelta.invoke(scrollableNode$drag$2$1$10, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = this.D.scroll(MutatePriority.UserInput, scrollableNode$drag$2$10, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        O0.observeReads(this, new ScrollableNode.updateDefaultFlingBehavior.1(this));
        this.G = androidx.compose.foundation.gestures.d.platformScrollConfig(this);
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStarted-k-4lQ0M(long v) {
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStopped-TH1AsA0(long v) {
        kotlinx.coroutines.l.launch$default(this.A.getCoroutineScope(), null, null, new p(v, null) {
            final long $velocity;
            int label;

            {
                ScrollableNode.this = scrollableNode0;
                this.$velocity = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.ScrollableNode.onDragStopped.1(ScrollableNode.this, this.$velocity, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollableNode.onDragStopped.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ScrollableNode.this.D.onDragStopped-sF-c-tU(this.$velocity, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    @Override  // T.h
    public boolean onKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        long v2;
        if(this.s) {
            long v = T.g.getKey-ZmokQxo(keyEvent0);
            b b0 = T.c.Companion;
            if((T.c.equals-impl0(v, b0.getPageDown-EK5gGoQ()) || T.c.equals-impl0(T.g.getKey-ZmokQxo(keyEvent0), b0.getPageUp-EK5gGoQ())) && f.equals-impl0(T.g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY()) && !T.g.isCtrlPressed-ZmokQxo(keyEvent0)) {
                l l0 = this.F;
                if(this.D.isVertical()) {
                    int v1 = A.getHeight-impl(l0.getViewportSize-YbymL2g$foundation_release());
                    v2 = j.Offset(0.0f, (T.c.equals-impl0(T.g.getKey-ZmokQxo(keyEvent0), b0.getPageUp-EK5gGoQ()) ? ((float)v1) : -((float)v1)));
                }
                else {
                    int v3 = A.getWidth-impl(l0.getViewportSize-YbymL2g$foundation_release());
                    v2 = j.Offset((T.c.equals-impl0(T.g.getKey-ZmokQxo(keyEvent0), b0.getPageUp-EK5gGoQ()) ? ((float)v3) : -((float)v3)), 0.0f);
                }
                kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(v2, null) {
                    final long $scrollAmount;
                    int label;

                    {
                        ScrollableNode.this = scrollableNode0;
                        this.$scrollAmount = v;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.gestures.ScrollableNode.onKeyEvent.1(ScrollableNode.this, this.$scrollAmount, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.gestures.ScrollableNode.onKeyEvent.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.foundation.gestures.ScrollableNode.onKeyEvent.1.1 scrollableNode$onKeyEvent$1$10 = new p(null) {
                                    final long $scrollAmount;
                                    private Object L$0;
                                    int label;

                                    {
                                        this.$scrollAmount = v;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new androidx.compose.foundation.gestures.ScrollableNode.onKeyEvent.1.1(this.$scrollAmount, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(androidx.compose.foundation.gestures.G g0, d d0) {
                                        return ((androidx.compose.foundation.gestures.ScrollableNode.onKeyEvent.1.1)this.create(g0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((androidx.compose.foundation.gestures.G)object0), ((d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        androidx.compose.foundation.gestures.G g0 = (androidx.compose.foundation.gestures.G)this.L$0;
                                        int v = e.Companion.getUserInput-WNlRxjI();
                                        ((U)g0).scrollBy-OzD1aCk(this.$scrollAmount, v);
                                        return kotlin.L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ScrollableNode.this.D.scroll(MutatePriority.UserInput, scrollableNode$onKeyEvent$1$10, this) == object1 ? object1 : kotlin.L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return kotlin.L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }, 3, null);
                return true;
            }
        }
        return false;
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        O0.observeReads(this, new ScrollableNode.updateDefaultFlingBehavior.1(this));
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onPointerEvent-H0pRuoY(m m0, PointerEventPass pointerEventPass0, long v) {
        List list0 = m0.getChanges();
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            y y0 = (y)list0.get(v3);
            if(((Boolean)this.r.invoke(y0)).booleanValue()) {
                super.onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
                break;
            }
        }
        if(pointerEventPass0 == PointerEventPass.Main && androidx.compose.ui.input.pointer.p.equals-impl0(m0.getType-7fucELk(), androidx.compose.ui.input.pointer.p.Companion.getScroll-7fucELk())) {
            List list1 = m0.getChanges();
            int v4 = list1.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                if(((y)list1.get(v5)).isConsumed()) {
                    return;
                }
            }
            I i0 = this.G;
            kotlin.jvm.internal.A.checkNotNull(i0);
            long v6 = ((androidx.compose.foundation.gestures.c)i0).calculateMouseWheelScroll-8xgXZGE(k.requireDensity(this), m0, v);
            kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new ScrollableNode.processMouseWheelEvent.2.1(this, v6, null), 3, null);
            List list2 = m0.getChanges();
            int v7 = list2.size();
            for(int v2 = 0; v2 < v7; ++v2) {
                ((y)list2.get(v2)).consume();
            }
        }
    }

    @Override  // T.h
    public boolean onPreKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        return false;
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    @Override  // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.D.shouldScrollImmediately();
    }

    public final void update(S s0, Orientation orientation0, l0 l00, boolean z, boolean z1, E e0, o o0, g g0) {
        boolean z2;
        if(this.s == z) {
            z2 = false;
        }
        else {
            this.E.setEnabled(z);
            this.B.update(z);
            z2 = true;
        }
        E e1 = e0 == null ? this.C : e0;
        boolean z3 = this.D.update(s0, orientation0, l00, z1, e1, this.A);
        this.F.update(orientation0, z1, g0);
        this.y = l00;
        this.z = e0;
        this.update(Q.a, z, o0, (this.D.isVertical() ? Orientation.Vertical : Orientation.Horizontal), z3);
        if(z2) {
            this.H = null;
            this.I = null;
            g1.invalidateSemantics(this);
        }
    }
}

