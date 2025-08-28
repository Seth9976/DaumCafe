package com.kakao.kandinsky.designsystem.common;

import B.e;
import B.j;
import B.k;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.core.B;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.m0;
import androidx.compose.animation.x;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.snapping.m;
import androidx.compose.foundation.interaction.DragInteractionKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.pager.i;
import androidx.compose.foundation.pager.u;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0001\u0010\u0002\u001A\u0093\u0001\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\u001A\b\u0002\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\b2\u0014\b\u0002\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000B2\u001A\b\u0002\u0010\u000E\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\b2\u001A\b\u0002\u0010\u000F\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\bH\u0007\u00A2\u0006\u0004\b\u0010\u0010\u0011\u001As\u0010\u0017\u001A\u00020\u0000*\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u00152\u001A\b\u0002\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\b2\u0018\u0010\u000E\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\b2\u0018\u0010\u000F\u001A\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\bH\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018\u001Aq\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0019\u001A\u00020\u00052\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\u000B2\u0014\b\u0002\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\u000B2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\u000BH\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001B\u001A\u001B\u0010\u001E\u001A\u00020\u0000*\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\fH\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001F\u001A#\u0010 \u001A\u00020\u0003*\u00020\u00032\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0019\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b \u0010!\u001A+\u0010\"\u001A\u00020\u0003*\u00020\u00032\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0019\u001A\u00020\u0005H\u0002\u00A2\u0006\u0004\b\"\u0010#\"\u0014\u0010%\u001A\u00020$8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010(\u001A\u00020\'8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010)\u00A8\u0006/\u00B2\u0006\f\u0010*\u001A\u00020\t8\nX\u008A\u0084\u0002\u00B2\u0006\u000E\u0010+\u001A\u00020\t8\n@\nX\u008A\u008E\u0002\u00B2\u0006\f\u0010,\u001A\u00020\t8\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010,\u001A\u00020\t8\nX\u008A\u0084\u0002\u00B2\u0006\f\u0010.\u001A\u00020-8\nX\u008A\u0084\u0002"}, d2 = {"Lkotlin/L;", "PreviewItemSlider", "(Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "", "size", "selectedIndex", "Lkotlin/Function2;", "", "onSelected", "Lkotlin/Function1;", "", "getToastMessage", "absoluteSizeContent", "relativeSizeContent", "ItemSlider", "(Landroidx/compose/ui/w;IILU7/p;LU7/l;LU7/r;LU7/r;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/foundation/layout/D;", "Lcom/kakao/kandinsky/designsystem/theme/Orientation;", "orientation", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Pager", "(Landroidx/compose/foundation/layout/D;Lcom/kakao/kandinsky/designsystem/theme/Orientation;Landroidx/compose/foundation/pager/PagerState;LU7/p;LU7/r;LU7/r;Landroidx/compose/runtime/o;II)V", "index", "SliderItemBox", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/designsystem/theme/Orientation;Landroidx/compose/foundation/pager/PagerState;ILU7/l;LU7/q;LU7/q;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/animation/AnimatedVisibilityScope;", "message", "ToastMessage", "(Landroidx/compose/animation/AnimatedVisibilityScope;Ljava/lang/String;Landroidx/compose/runtime/o;I)V", "scaleAnimation", "(Landroidx/compose/ui/w;Landroidx/compose/foundation/pager/PagerState;I)Landroidx/compose/ui/w;", "translationAnimation", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/designsystem/theme/Orientation;Landroidx/compose/foundation/pager/PagerState;I)Landroidx/compose/ui/w;", "Lg0/j;", "ItemWidth", "F", "LB/j;", "ItemShape", "LB/j;", "isDragging", "showToast", "isSelected", "", "alpha", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ItemSliderKt {
    private static final j ItemShape;
    private static final float ItemWidth;

    static {
        ItemSliderKt.ItemWidth = 58.0f;
        ItemSliderKt.ItemShape = k.RoundedCornerShape-0680j_4(16.0f);
    }

    public static final void ItemSlider(w w0, int v, int v1, p p0, l l0, r r0, r r1, o o0, int v2, int v3) {
        p p1;
        r r4;
        l l1;
        w w2;
        r r3;
        r r2;
        w w1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x5A9280A8);
        if((v3 & 1) != 0) {
            v4 = v2 | 6;
            w1 = w0;
        }
        else if((v2 & 14) == 0) {
            w1 = w0;
            v4 = (((s)o1).changed(w1) ? 4 : 2) | v2;
        }
        else {
            w1 = w0;
            v4 = v2;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x70) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x380) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0x1C00) == 0) {
            v4 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((0xE000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            r2 = r0;
        }
        else if((0x70000 & v2) == 0) {
            r2 = r0;
            v4 |= (((s)o1).changedInstance(r2) ? 0x20000 : 0x10000);
        }
        else {
            r2 = r0;
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x380000) == 0) {
            v4 |= (((s)o1).changedInstance(r1) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v4) != 0x92492 || !((s)o1).getSkipping()) {
            if((v3 & 1) != 0) {
                w1 = w.Companion;
            }
            p p2 = (v3 & 8) == 0 ? p0 : com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1.INSTANCE;
            l l2 = (v3 & 16) == 0 ? l0 : com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2.INSTANCE;
            if((v3 & 0x20) != 0) {
                r2 = ComposableSingletons.ItemSliderKt.INSTANCE.getLambda-6$designsystem_release();
            }
            r3 = (v3 & 0x40) == 0 ? r1 : ComposableSingletons.ItemSliderKt.INSTANCE.getLambda-7$designsystem_release();
            Object object0 = ((s)o1).consume(OrientationKt.getLocalOrientation());
            Integer integer0 = v1 >= 0 ? v1 : null;
            int v5 = integer0 == null ? 0 : ((int)integer0);
            ((s)o1).startReplaceGroup(0x6368C75E);
            Object object1 = ((s)o1).rememberedValue();
            if((v4 & 0x70) == 0x20 || object1 == o.Companion.getEmpty()) {
                object1 = new a(v) {
                    final int $size;

                    {
                        this.$size = v;
                        super(0);
                    }

                    public final Integer invoke() {
                        return this.$size;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            PagerState pagerState0 = PagerStateKt.rememberPagerState(v5, 0.0f, ((a)object1), ((s)o1), 0, 2);
            a2 a20 = DragInteractionKt.collectIsDraggedAsState(pagerState0.getInteractionSource(), ((s)o1), 0);
            ((s)o1).startReplaceGroup(0x6368C7C9);
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object2);
            }
            ((s)o1).endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(OrientationKt.byOrientation(w1, com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3.INSTANCE, com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4.INSTANCE), null, false, b.rememberComposableLambda(0x9C570E7E, true, new q(((Orientation)object0), pagerState0, p2, r2, r3, v1, a20, ((D0)object2), l2) {
                final r $absoluteSizeContent;
                final l $getToastMessage;
                final a2 $isDragging$delegate;
                final p $onSelected;
                final Orientation $orientation;
                final PagerState $pagerState;
                final r $relativeSizeContent;
                final int $selectedIndex;
                final D0 $showToast$delegate;

                {
                    this.$orientation = orientation0;
                    this.$pagerState = pagerState0;
                    this.$onSelected = p0;
                    this.$absoluteSizeContent = r0;
                    this.$relativeSizeContent = r1;
                    this.$selectedIndex = v;
                    this.$isDragging$delegate = a20;
                    this.$showToast$delegate = d00;
                    this.$getToastMessage = l0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    A.checkNotNullParameter(d0, "$this$BoxWithConstraints");
                    if((v & 14) == 0) {
                        v |= (((s)o0).changed(d0) ? 4 : 2);
                    }
                    if((v & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    s s0 = (s)o0;
                    s0.startMovableGroup(0x5CA29CF6, this.$orientation);
                    ItemSliderKt.access$Pager(d0, this.$orientation, this.$pagerState, this.$onSelected, this.$absoluteSizeContent, this.$relativeSizeContent, s0, v & 14, 0);
                    s0.endMovableGroup();
                    w w0 = ((E)d0).align(w.Companion, g.Companion.getCenter());
                    x x0 = x.Companion.getNone();
                    androidx.compose.animation.A a0 = androidx.compose.animation.A.Companion.getNone();
                    AnimatedVisibilityKt.AnimatedVisibility(ItemSliderKt.access$ItemSlider$lambda$4(this.$showToast$delegate), w0, x0, a0, null, b.rememberComposableLambda(360169814, true, new q(this.$pagerState) {
                        final l $getToastMessage;
                        final PagerState $pagerState;

                        {
                            this.$getToastMessage = l0;
                            this.$pagerState = pagerState0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
                            A.checkNotNullParameter(animatedVisibilityScope0, "$this$AnimatedVisibility");
                            Integer integer0 = this.$pagerState.getCurrentPage();
                            Object object0 = this.$getToastMessage.invoke(integer0);
                            if(((String)object0).length() <= 0) {
                                object0 = null;
                            }
                            if(((String)object0) != null) {
                                ItemSliderKt.access$ToastMessage(animatedVisibilityScope0, ((String)object0), o0, 8);
                            }
                        }
                    }, s0, 54), s0, 0x30000, 16);
                    BoxKt.Box(androidx.compose.foundation.p.border-xT4_qwU(SizeKt.size-3ABfNKs(((E)d0).align(w.Companion, g.Companion.getCenter()), ItemSliderKt.access$getItemWidth$p()), 1.0f, W0.INSTANCE.getColorScheme(s0, W0.$stable).getOnSurface-0d7_KjU(), ItemSliderKt.access$getItemShape$p()), s0, 0);
                    Integer integer0 = this.$selectedIndex;
                    s0.startReplaceGroup(0x5CA2A0E5);
                    boolean z = s0.changed(this.$pagerState);
                    boolean z1 = s0.changed(this.$selectedIndex);
                    PagerState pagerState0 = this.$pagerState;
                    int v1 = this.$selectedIndex;
                    Object object0 = s0.rememberedValue();
                    if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                        object0 = new p(v1, null) {
                            final PagerState $pagerState;
                            final int $selectedIndex;
                            int label;

                            {
                                this.$pagerState = pagerState0;
                                this.$selectedIndex = v;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.2.1(this.$pagerState, this.$selectedIndex, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        if(!this.$pagerState.isScrollInProgress()) {
                                            int v = this.$pagerState.getTargetPage();
                                            int v1 = this.$selectedIndex;
                                            if(v != v1) {
                                                Integer integer0 = O7.a.boxInt(v1).intValue() >= 0 ? O7.a.boxInt(v1) : null;
                                                this.label = 1;
                                                if(PagerState.animateScrollToPage$default(this.$pagerState, (integer0 == null ? 0 : ((int)integer0)), 0.0f, null, this, 6, null) == object1) {
                                                    return object1;
                                                }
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
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    EffectsKt.LaunchedEffect(integer0, ((p)object0), s0, 0x40);
                    Boolean boolean0 = Boolean.valueOf(ItemSliderKt.access$ItemSlider$lambda$2(this.$isDragging$delegate));
                    Integer integer1 = this.$pagerState.getTargetPage();
                    s0.startReplaceGroup(0x5CA2A1EC);
                    boolean z2 = s0.changed(this.$selectedIndex);
                    boolean z3 = s0.changed(this.$pagerState);
                    boolean z4 = s0.changed(this.$onSelected);
                    boolean z5 = s0.changed(this.$isDragging$delegate);
                    int v2 = this.$selectedIndex;
                    PagerState pagerState1 = this.$pagerState;
                    p p0 = this.$onSelected;
                    a2 a20 = this.$isDragging$delegate;
                    Object object1 = s0.rememberedValue();
                    if((z2 | z3 | z4 | z5) != 0 || object1 == o.Companion.getEmpty()) {
                        object1 = new p(pagerState1, p0, a20, null) {
                            final a2 $isDragging$delegate;
                            final p $onSelected;
                            final PagerState $pagerState;
                            final int $selectedIndex;
                            int label;

                            {
                                this.$selectedIndex = v;
                                this.$pagerState = pagerState0;
                                this.$onSelected = p0;
                                this.$isDragging$delegate = a20;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.3.1(this.$selectedIndex, this.$pagerState, this.$onSelected, this.$isDragging$delegate, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                int v = this.$pagerState.getTargetPage();
                                if(this.$selectedIndex != v) {
                                    Boolean boolean0 = O7.a.boxBoolean(ItemSliderKt.access$ItemSlider$lambda$2(this.$isDragging$delegate));
                                    Integer integer0 = O7.a.boxInt(this.$pagerState.getTargetPage());
                                    this.$onSelected.invoke(boolean0, integer0);
                                }
                                return L.INSTANCE;
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    EffectsKt.LaunchedEffect(boolean0, integer1, ((p)object1), s0, 0x200);
                    Boolean boolean1 = Boolean.valueOf(this.$pagerState.isScrollInProgress());
                    s0.startReplaceGroup(0x5CA2A2BD);
                    boolean z6 = s0.changed(this.$pagerState);
                    PagerState pagerState2 = this.$pagerState;
                    D0 d00 = this.$showToast$delegate;
                    Object object2 = s0.rememberedValue();
                    if(z6 || object2 == o.Companion.getEmpty()) {
                        object2 = new p(d00, null) {
                            final PagerState $pagerState;
                            final D0 $showToast$delegate;
                            private Object L$0;
                            int label;

                            {
                                this.$pagerState = pagerState0;
                                this.$showToast$delegate = d00;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.4.1(this.$pagerState, this.$showToast$delegate, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.5.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                V v1;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        if(this.$pagerState.isScrollInProgress()) {
                                            ItemSliderKt.access$ItemSlider$lambda$5(this.$showToast$delegate, true);
                                            return L.INSTANCE;
                                        }
                                        this.L$0 = v0;
                                        this.label = 1;
                                        if(DelayKt.delay(300L, this) == object1) {
                                            return object1;
                                        }
                                        v1 = v0;
                                        break;
                                    }
                                    case 1: {
                                        v1 = (V)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                W.ensureActive(v1);
                                ItemSliderKt.access$ItemSlider$lambda$5(this.$showToast$delegate, false);
                                return L.INSTANCE;
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    EffectsKt.LaunchedEffect(boolean1, ((p)object2), s0, 0x40);
                }
            }, ((s)o1), 54), ((s)o1), 0xC00, 6);
            l1 = l2;
            w2 = w1;
            r4 = r2;
            p1 = p2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            r3 = r1;
            w2 = w1;
            l1 = l0;
            r4 = r2;
            p1 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w2, v, v1, p1, l1, r4, r3, v2, v3) {
                final int $$changed;
                final int $$default;
                final r $absoluteSizeContent;
                final l $getToastMessage;
                final w $modifier;
                final p $onSelected;
                final r $relativeSizeContent;
                final int $selectedIndex;
                final int $size;

                {
                    this.$modifier = w0;
                    this.$size = v;
                    this.$selectedIndex = v1;
                    this.$onSelected = p0;
                    this.$getToastMessage = l0;
                    this.$absoluteSizeContent = r0;
                    this.$relativeSizeContent = r1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ItemSliderKt.ItemSlider(this.$modifier, this.$size, this.$selectedIndex, this.$onSelected, this.$getToastMessage, this.$absoluteSizeContent, this.$relativeSizeContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1 extends Lambda implements p {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, int v) {
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final String invoke(int v) {
                return "";
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.3() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(-346303827);
                w w1 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w0, 78.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ItemSlider.4() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0xDD41524C);
                w w1 = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w0, 78.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    private static final boolean ItemSlider$lambda$2(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    private static final boolean ItemSlider$lambda$4(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    private static final void ItemSlider$lambda$5(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    private static final void Pager(D d0, Orientation orientation0, PagerState pagerState0, p p0, r r0, r r1, o o0, int v, int v1) {
        p p1;
        int v5;
        p p3;
        int v2;
        o o1 = ((s)o0).startRestartGroup(909518196);
        if((v1 & 0x80000000) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(orientation0) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(pagerState0) ? 0x100 : 0x80);
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((0xE000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((0x70000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(r1) ? 0x20000 : 0x10000);
        }
        if((0x5B6DB & v2) != 74898 || !((s)o1).getSkipping()) {
            p p2 = (v1 & 4) == 0 ? p0 : com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1.INSTANCE;
            ((s)o1).startReplaceGroup(0x1F13AACA);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = MovableContentKt.movableContentOf(b.composableLambdaInstance(703338187, true, new U7.s(pagerState0, p2, r0, r1) {
                    final r $absoluteSizeContent;
                    final p $onSelected;
                    final PagerState $pagerState;
                    final r $relativeSizeContent;

                    {
                        this.$pagerState = pagerState0;
                        this.$onSelected = p0;
                        this.$absoluteSizeContent = r0;
                        this.$relativeSizeContent = r1;
                        super(5);
                    }

                    @Override  // U7.s
                    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                        this.invoke(((Orientation)object0), ((Boolean)object1).booleanValue(), ((Number)object2).intValue(), ((o)object3), ((Number)object4).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(Orientation orientation0, boolean z, int v, o o0, int v1) {
                        PagerState pagerState1;
                        A.checkNotNullParameter(orientation0, "orientation");
                        int v2 = (v1 & 14) == 0 ? (((s)o0).changed(orientation0) ? 4 : 2) | v1 : v1;
                        if((v1 & 0x70) == 0) {
                            v2 |= (((s)o0).changed(z) ? 0x20 : 16);
                        }
                        if((v1 & 0x380) == 0) {
                            v2 |= (((s)o0).changed(v) ? 0x100 : 0x80);
                        }
                        if((v2 & 5851) == 1170 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        t t0 = w.Companion;
                        w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
                        PagerState pagerState0 = this.$pagerState;
                        p p0 = this.$onSelected;
                        r r0 = this.$absoluteSizeContent;
                        r r1 = this.$relativeSizeContent;
                        androidx.compose.ui.d d0 = g.Companion;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                        int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            androidx.compose.runtime.k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a0);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        o o1 = Updater.constructor-impl(((s)o0));
                        p p1 = z.e(f1, o1, n00, o1, f0);
                        if(((s)o1).getInserting()) {
                            pagerState1 = pagerState0;
                            z.w(v3, ((s)o1), v3, p1);
                        }
                        else {
                            pagerState1 = pagerState0;
                            if(!A.areEqual(((s)o1).rememberedValue(), v3)) {
                                z.w(v3, ((s)o1), v3, p1);
                            }
                        }
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        w w2 = BoxScopeInstance.INSTANCE.align(t0, d0.getCenter());
                        ((s)o0).startReplaceGroup(0xE84D4FBA);
                        boolean z1 = ((s)o0).changed(p0);
                        Object object0 = ((s)o0).rememberedValue();
                        if(z1 || object0 == o.Companion.getEmpty()) {
                            object0 = new l() {
                                final p $onSelected;

                                {
                                    this.$onSelected = p0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Number)object0).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(int v) {
                                    this.$onSelected.invoke(Boolean.FALSE, v);
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        ItemSliderKt.access$SliderItemBox(w2, orientation0, pagerState1, v, ((l)object0), b.rememberComposableLambda(-1460935407, true, new q(z, v) {
                            final r $absoluteSizeContent;
                            final int $index;
                            final boolean $isSelected;

                            {
                                this.$absoluteSizeContent = r0;
                                this.$isSelected = z;
                                this.$index = v;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((Number)object0).intValue(), ((o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(int v, o o0, int v1) {
                                if((v1 & 81) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                this.$absoluteSizeContent.invoke(Boolean.valueOf(this.$isSelected), this.$index, o0, 0);
                            }
                        }, ((s)o0), 54), b.rememberComposableLambda(0x78F97DF0, true, new q(z, v) {
                            final int $index;
                            final boolean $isSelected;
                            final r $relativeSizeContent;

                            {
                                this.$relativeSizeContent = r0;
                                this.$isSelected = z;
                                this.$index = v;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((Number)object0).intValue(), ((o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(int v, o o0, int v1) {
                                if((v1 & 81) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                this.$relativeSizeContent.invoke(Boolean.valueOf(this.$isSelected), this.$index, o0, 0);
                            }
                        }, ((s)o0), 54), ((s)o0), v2 << 3 & 0x70 | 0x1B0000 | v2 << 3 & 0x1C00, 0);
                        ((s)o0).endNode();
                    }
                }));
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            androidx.compose.animation.core.z z0 = m0.rememberSplineBasedDecay(((s)o1), 0);
            ((s)o1).startReplaceGroup(0x1F13AE25);
            Object object1 = ((s)o1).rememberedValue();
            if((v2 & 0x380) == 0x100 || object1 == n0.getEmpty()) {
                object1 = new m(pagerState0, z0) {
                    final androidx.compose.animation.core.z $decay;
                    final PagerState $pagerState;
                    private final float flingThreshold;

                    {
                        this.$pagerState = pagerState0;
                        this.$decay = z0;
                        super();
                        this.flingThreshold = 0.5f;
                    }

                    @Override  // androidx.compose.foundation.gestures.snapping.m
                    public float calculateApproachOffset(float f, float f1) {
                        float f2 = B.calculateTargetValue(this.$decay, 0.0f, f);
                        if(Math.abs(f2 / this.getPageSizeWithSpacing()) < this.flingThreshold) {
                            return 0.0f;
                        }
                        float f3 = (float)this.$pagerState.getCurrentPage();
                        float f4 = this.$pagerState.getCurrentPageOffsetFraction();
                        float f5 = this.getPageSizeWithSpacing() * (f4 + f3);
                        float f6 = (float)this.$pagerState.getPageCount();
                        float f7 = this.getPageSizeWithSpacing() * f6 - f5;
                        if(f2 >= f7) {
                            return f7;
                        }
                        return f2 <= -f5 ? -f5 : f2 - (f5 + f2) % this.getPageSizeWithSpacing();
                    }

                    @Override  // androidx.compose.foundation.gestures.snapping.m
                    public float calculateSnapOffset(float f) {
                        float f1 = this.$pagerState.getCurrentPageOffsetFraction();
                        return this.getPageSizeWithSpacing() * -f1;
                    }

                    public final float getFlingThreshold() {
                        return this.flingThreshold;
                    }

                    public final float getPageSizeWithSpacing() {
                        int v = ((androidx.compose.foundation.pager.t)this.$pagerState.getLayoutInfo()).getPageSize();
                        return (float)(((androidx.compose.foundation.pager.t)this.$pagerState.getLayoutInfo()).getPageSpacing() + v);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            androidx.compose.foundation.gestures.V v3 = androidx.compose.foundation.gestures.snapping.l.rememberSnapFlingBehavior(((com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.snapLayoutInfoProvider.1.1)object1), ((s)o1), 0);
            if(orientation0 == Orientation.Portrait) {
                ((s)o1).startReplaceGroup(0x1F13B3B4);
                float f = ((E)d0).getMaxWidth-D9Ej5fM();
                float f1 = 4.0f * ItemSliderKt.ItemWidth + f;
                w w0 = SizeKt.requiredWidth-3ABfNKs(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), f1);
                i i0 = new i(ItemSliderKt.ItemWidth, null);
                O0 o00 = PaddingKt.PaddingValues-YgX7TsA$default(f1 / 2.0f - ItemSliderKt.ItemWidth / 2.0f, 0.0f, 2, null);
                androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xAF05B817, true, new r(((U7.s)object0), orientation0, pagerState0) {
                    final U7.s $movableContent;
                    final Orientation $orientation;
                    final PagerState $pagerState;

                    {
                        this.$movableContent = s0;
                        this.$orientation = orientation0;
                        this.$pagerState = pagerState0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((u)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(u u0, int v, o o0, int v1) {
                        A.checkNotNullParameter(u0, "$this$HorizontalPager");
                        ((s)o0).startReplaceGroup(0x9AF8C089);
                        PagerState pagerState0 = this.$pagerState;
                        Object object0 = ((s)o0).rememberedValue();
                        if(object0 == o.Companion.getEmpty()) {
                            object0 = N1.derivedStateOf(new a(pagerState0) {
                                final int $index;
                                final PagerState $pagerState;

                                {
                                    this.$index = v;
                                    this.$pagerState = pagerState0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    int v = this.$pagerState.getCurrentPage();
                                    return this.$index == v;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            });
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        Boolean boolean0 = Boolean.valueOf(com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.2.invoke$lambda$1(((a2)object0)));
                        this.$movableContent.invoke(this.$orientation, boolean0, v, ((s)o0), ((int)(v1 << 3 & 0x380 | 0xC00)));
                    }

                    private static final boolean invoke$lambda$1(a2 a20) {
                        return ((Boolean)a20.getValue()).booleanValue();
                    }
                }, ((s)o1), 54);
                p3 = p2;
                PagerKt.HorizontalPager-oI3XNZo(pagerState0, w0, o00, i0, 5, 0.0f, g.Companion.getCenterVertically(), v3, false, false, null, null, null, a0, ((s)o1), v2 >> 6 & 14 | 0x186000, 0xC00, 0x1F20);
            }
            else {
                p3 = p2;
                ((s)o1).startReplaceGroup(0x1F13B687);
                float f2 = ((E)d0).getMaxHeight-D9Ej5fM();
                float f3 = ItemSliderKt.ItemWidth;
                float f4 = 4.0f * f3 + f2;
                t t0 = w.Companion;
                w w1 = w0.graphicsLayer-Ap8cVGQ$default(t0, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFD, null);
                androidx.compose.ui.d d1 = g.Companion;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d1.getTopStart(), false);
                int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
                F f5 = ((s)o1).getCurrentCompositionLocalMap();
                w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
                f f6 = androidx.compose.ui.node.g.Companion;
                a a1 = f6.getConstructor();
                if(((s)o1).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)o1).startReusableNode();
                if(((s)o1).getInserting()) {
                    ((s)o1).createNode(a1);
                }
                else {
                    ((s)o1).useNode();
                }
                o o2 = Updater.constructor-impl(((s)o1));
                p p4 = z.e(f6, o2, n00, o2, f5);
                if(((s)o2).getInserting()) {
                    v5 = v2;
                    z.w(v4, ((s)o2), v4, p4);
                }
                else {
                    v5 = v2;
                    if(!A.areEqual(((s)o2).rememberedValue(), v4)) {
                        z.w(v4, ((s)o2), v4, p4);
                    }
                }
                Updater.set-impl(((s)o2), w2, f6.getSetModifier());
                w w3 = SizeKt.requiredHeight-3ABfNKs(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), f4);
                i i1 = new i(f3, null);
                PagerKt.VerticalPager-oI3XNZo(pagerState0, w3, PaddingKt.PaddingValues-YgX7TsA$default(0.0f, f4 / 2.0f - f3 / 2.0f, 1, null), i1, 5, 0.0f, d1.getCenterHorizontally(), v3, false, false, null, null, null, b.rememberComposableLambda(0xD62FBF7A, true, new r(pagerState0, ((U7.s)object0), orientation0) {
                    final U7.s $movableContent;
                    final Orientation $orientation;
                    final PagerState $pagerState;

                    {
                        this.$pagerState = pagerState0;
                        this.$movableContent = s0;
                        this.$orientation = orientation0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((u)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(u u0, int v, o o0, int v1) {
                        A.checkNotNullParameter(u0, "$this$VerticalPager");
                        ((s)o0).startReplaceGroup(0x8605E4F3);
                        PagerState pagerState0 = this.$pagerState;
                        Object object0 = ((s)o0).rememberedValue();
                        if(object0 == o.Companion.getEmpty()) {
                            object0 = N1.derivedStateOf(new a(pagerState0) {
                                final int $index;
                                final PagerState $pagerState;

                                {
                                    this.$index = v;
                                    this.$pagerState = pagerState0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    int v = this.$pagerState.getCurrentPage();
                                    return this.$index == v;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            });
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        w w0 = w0.graphicsLayer-Ap8cVGQ$default(w.Companion, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFD, null);
                        U7.s s0 = this.$movableContent;
                        Orientation orientation0 = this.$orientation;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o0), 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            androidx.compose.runtime.k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a0);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        o o1 = Updater.constructor-impl(((s)o0));
                        p p0 = z.e(f1, o1, n00, o1, f0);
                        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                            z.w(v2, ((s)o1), v2, p0);
                        }
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        s0.invoke(orientation0, Boolean.valueOf(com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.3.1.invoke$lambda$1(((a2)object0))), v, ((s)o0), ((int)(v1 << 3 & 0x380 | 0xC00)));
                        ((s)o0).endNode();
                    }

                    private static final boolean invoke$lambda$1(a2 a20) {
                        return ((Boolean)a20.getValue()).booleanValue();
                    }
                }, ((s)o1), 54), ((s)o1), v5 >> 6 & 14 | 0x186000, 0xC00, 0x1F20);
                ((s)o1).endNode();
            }
            ((s)o1).endReplaceGroup();
            p1 = p3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p1 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, orientation0, pagerState0, p1, r0, r1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $absoluteSizeContent;
                final p $onSelected;
                final Orientation $orientation;
                final PagerState $pagerState;
                final r $relativeSizeContent;
                final D $this_Pager;

                {
                    this.$this_Pager = d0;
                    this.$orientation = orientation0;
                    this.$pagerState = pagerState0;
                    this.$onSelected = p0;
                    this.$absoluteSizeContent = r0;
                    this.$relativeSizeContent = r1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ItemSliderKt.access$Pager(this.$this_Pager, this.$orientation, this.$pagerState, this.$onSelected, this.$absoluteSizeContent, this.$relativeSizeContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1 extends Lambda implements p {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.Pager.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z, int v) {
            }
        }

    }

    private static final void PreviewItemSlider(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x666FEEE8);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.ItemSliderKt.INSTANCE.getLambda-5$designsystem_release(), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ItemSliderKt.access$PreviewItemSlider(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void SliderItemBox(w w0, Orientation orientation0, PagerState pagerState0, int v, l l0, q q0, q q1, o o0, int v1, int v2) {
        q q3;
        q q2;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-2072453992);
        if((v2 & 1) == 0) {
            v3 = (v1 & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x70) == 0) {
            v3 |= (((s)o1).changed(orientation0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x380) == 0) {
            v3 |= (((s)o1).changed(pagerState0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0x1C00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0xE000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x70000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x380000) == 0) {
            v3 |= (((s)o1).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v3) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            q q4 = (v2 & 0x20) == 0 ? q0 : ComposableSingletons.ItemSliderKt.INSTANCE.getLambda-8$designsystem_release();
            q q5 = (v2 & 0x40) == 0 ? q1 : ComposableSingletons.ItemSliderKt.INSTANCE.getLambda-9$designsystem_release();
            w w3 = ItemSliderKt.translationAnimation(w2, orientation0, pagerState0, v);
            j j0 = ItemSliderKt.ItemShape;
            w w4 = SizeKt.size-3ABfNKs(androidx.compose.ui.draw.f.clip(w3, j0), ItemSliderKt.ItemWidth);
            s s0 = (s)o1;
            s0.startReplaceGroup(0x910990E2);
            Object object0 = s0.rememberedValue();
            if((((0xE000 & v3) == 0x4000 ? 1 : 0) | ((v3 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new a(l0, v) {
                    final int $index;
                    final l $onSelected;

                    {
                        this.$onSelected = l0;
                        this.$index = v;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onSelected.invoke(this.$index);
                    }
                };
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            w w5 = ClickableKt.clickable-XHw0xAI$default(w4, false, null, null, ((a)object0), 7, null);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w6 = androidx.compose.ui.n.materializeModifier(s0, w5);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            w w7 = androidx.compose.ui.draw.f.clip(ItemSliderKt.scaleAnimation(SizeKt.fillMaxSize$default(w2, 0.0f, 1, null), pagerState0, v), j0);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w8 = androidx.compose.ui.n.materializeModifier(s0, w7);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            int v6 = v3 >> 9 & 14;
            q5.invoke(e.g(f1, s0, w8, v), s0, ((int)(v3 >> 15 & 0x70 | v6)));
            s0.endNode();
            q4.invoke(v, s0, ((int)(v6 | v3 >> 12 & 0x70)));
            s0.endNode();
            w1 = w2;
            q3 = q4;
            q2 = q5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            q2 = q1;
            q3 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, orientation0, pagerState0, v, l0, q3, q2, v1, v2) {
                final int $$changed;
                final int $$default;
                final q $absoluteSizeContent;
                final int $index;
                final w $modifier;
                final l $onSelected;
                final Orientation $orientation;
                final PagerState $pagerState;
                final q $relativeSizeContent;

                {
                    this.$modifier = w0;
                    this.$orientation = orientation0;
                    this.$pagerState = pagerState0;
                    this.$index = v;
                    this.$onSelected = l0;
                    this.$absoluteSizeContent = q0;
                    this.$relativeSizeContent = q1;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ItemSliderKt.access$SliderItemBox(this.$modifier, this.$orientation, this.$pagerState, this.$index, this.$onSelected, this.$absoluteSizeContent, this.$relativeSizeContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void ToastMessage(AnimatedVisibilityScope animatedVisibilityScope0, String s, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x30055F8A);
        Transition transition0 = animatedVisibilityScope0.getTransition();
        com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1 itemSliderKt$ToastMessage$$inlined$animateFloat$10 = com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1.INSTANCE;
        F0 f00 = H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE);
        EnterExitState enterExitState0 = (EnterExitState)transition0.getCurrentState();
        ((s)o1).startReplaceGroup(0xBC032B71);
        float f = 1.0f;
        ((s)o1).endReplaceGroup();
        Float float0 = (float)(enterExitState0 == EnterExitState.Visible ? 1.0f : 0.0f);
        EnterExitState enterExitState1 = (EnterExitState)transition0.getTargetState();
        ((s)o1).startReplaceGroup(0xBC032B71);
        if(enterExitState1 != EnterExitState.Visible) {
            f = 0.0f;
        }
        ((s)o1).endReplaceGroup();
        a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f, ((H)itemSliderKt$ToastMessage$$inlined$animateFloat$10.invoke(transition0.getSegment(), ((s)o1), 0)), f00, "slider toast alpha animation", ((s)o1), 0x30000);
        w w0 = SizeKt.height-3ABfNKs(androidx.compose.ui.draw.a.alpha(OrientationKt.byOrientation(w.Companion, com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1.INSTANCE, com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.INSTANCE), ItemSliderKt.ToastMessage$lambda$13(a20)), 32.0f);
        W0 w00 = W0.INSTANCE;
        int v1 = W0.$stable;
        w w1 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU(w0, b0.copy-wmQWz5c$default(w00.getColorScheme(((s)o1), v1).getTertiaryContainer-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), k.RoundedCornerShape-0680j_4(12.0f)), 16.0f, 0.0f, 2, null);
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
        F f1 = ((s)o1).getCurrentCompositionLocalMap();
        w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
        f f2 = androidx.compose.ui.node.g.Companion;
        a a0 = f2.getConstructor();
        if(((s)o1).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)o1).startReusableNode();
        if(((s)o1).getInserting()) {
            ((s)o1).createNode(a0);
        }
        else {
            ((s)o1).useNode();
        }
        o o2 = Updater.constructor-impl(((s)o1));
        p p0 = z.e(f2, o2, n00, o2, f1);
        if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
            z.w(v2, ((s)o2), v2, p0);
        }
        Updater.set-impl(((s)o2), w2, f2.getSetModifier());
        k0 k00 = w00.getTypography(((s)o1), v1).getBodySmall();
        TextKt.Text--4IGK_g(s, null, w00.getColorScheme(((s)o1), v1).getOnTertiaryContainer-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), v >> 3 & 14, 0, 0xFFFA);
        ((s)o1).endNode();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(animatedVisibilityScope0, s, v) {
                final int $$changed;
                final String $message;
                final AnimatedVisibilityScope $this_ToastMessage;

                {
                    this.$this_ToastMessage = animatedVisibilityScope0;
                    this.$message = s;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ItemSliderKt.access$ToastMessage(this.$this_ToastMessage, this.$message, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage..inlined.animateFloat.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xE0E066C0);
                l0 l00 = androidx.compose.animation.core.f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x700473B);
                w w1 = OffsetKt.offset-VpY3zN4$default(w0, 0.0f, -55.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2();
            }

            public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(-2014206340);
                w w1 = androidx.compose.ui.draw.i.drawWithContent(OffsetKt.offset-VpY3zN4$default(w0, -40.0f, 0.0f, 2, null), com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1.INSTANCE);
                ((s)o0).endReplaceGroup();
                return w1;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                final class com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1 extends Lambda implements l {
                    public static final com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1 INSTANCE;

                    static {
                        com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1();
                    }

                    public com.kakao.kandinsky.designsystem.common.ItemSliderKt.ToastMessage.2.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                        A.checkNotNullParameter(f0, "$this$drawWithContent");
                        Y y0 = (Y)f0;
                        float f1 = O.r.getWidth-impl(y0.getSize-NH-jbRc());
                        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-f1 / 2.0f, 0.0f);
                        try {
                            y0.drawContent();
                        }
                        catch(Throwable throwable0) {
                            ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-(-f1 / 2.0f), -0.0f);
                            throw throwable0;
                        }
                        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-(-f1 / 2.0f), -0.0f);
                    }
                }

            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    private static final float ToastMessage$lambda$13(a2 a20) {
        return ((Number)a20.getValue()).floatValue();
    }

    public static final boolean access$ItemSlider$lambda$2(a2 a20) {
        return ItemSliderKt.ItemSlider$lambda$2(a20);
    }

    public static final boolean access$ItemSlider$lambda$4(D0 d00) {
        return ItemSliderKt.ItemSlider$lambda$4(d00);
    }

    public static final void access$ItemSlider$lambda$5(D0 d00, boolean z) {
        ItemSliderKt.ItemSlider$lambda$5(d00, z);
    }

    public static final void access$Pager(D d0, Orientation orientation0, PagerState pagerState0, p p0, r r0, r r1, o o0, int v, int v1) {
        ItemSliderKt.Pager(d0, orientation0, pagerState0, p0, r0, r1, o0, v, v1);
    }

    public static final void access$PreviewItemSlider(o o0, int v) {
        ItemSliderKt.PreviewItemSlider(o0, v);
    }

    public static final void access$SliderItemBox(w w0, Orientation orientation0, PagerState pagerState0, int v, l l0, q q0, q q1, o o0, int v1, int v2) {
        ItemSliderKt.SliderItemBox(w0, orientation0, pagerState0, v, l0, q0, q1, o0, v1, v2);
    }

    public static final void access$ToastMessage(AnimatedVisibilityScope animatedVisibilityScope0, String s, o o0, int v) {
        ItemSliderKt.ToastMessage(animatedVisibilityScope0, s, o0, v);
    }

    public static final j access$getItemShape$p() {
        return ItemSliderKt.ItemShape;
    }

    public static final float access$getItemWidth$p() {
        return ItemSliderKt.ItemWidth;
    }

    private static final w scaleAnimation(w w0, PagerState pagerState0, int v) {
        return w0.graphicsLayer(w0, new l(pagerState0, v) {
            final int $index;
            final PagerState $pagerState;

            {
                this.$pagerState = pagerState0;
                this.$index = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                A.checkNotNullParameter(x00, "$this$graphicsLayer");
                int v = this.$pagerState.getCurrentPage();
                ((q1)x00).setScaleX(i0.b.lerp(0.8f, 1.0f, 1.0f - Z7.B.coerceIn(Math.abs(this.$pagerState.getCurrentPageOffsetFraction() + ((float)(v - this.$index))), 0.0f, 1.0f)));
                ((q1)x00).setScaleY(((q1)x00).getScaleX());
            }
        });
    }

    private static final w translationAnimation(w w0, Orientation orientation0, PagerState pagerState0, int v) {
        return w0.graphicsLayer(w0, new l(pagerState0, v, orientation0) {
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
            public final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] arr_v = new int[Orientation.values().length];
                    try {
                        arr_v[Orientation.Portrait.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[Orientation.Landscape.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                }
            }

            final int $index;
            final Orientation $orientation;
            final PagerState $pagerState;

            {
                this.$pagerState = pagerState0;
                this.$index = v;
                this.$orientation = orientation0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                float f1;
                A.checkNotNullParameter(x00, "$this$graphicsLayer");
                int v = this.$pagerState.getCurrentPage();
                float f = this.$pagerState.getCurrentPageOffsetFraction() + ((float)(v - this.$index));
                if(Float.compare(Math.abs(f), 1.0f) < 0) {
                    f1 = 5.0f * f;
                }
                else if(Float.compare(f, 0.0f) < 0) {
                    f1 = (f + 1.0f) * 11.0f - 5.0f;
                }
                else {
                    f1 = f > 0.0f ? (f - 1.0f) * 11.0f + 5.0f : 0.0f;
                }
                float f2 = ((q1)x00).toPx-0680j_4(f1);
                switch(WhenMappings.$EnumSwitchMapping$0[this.$orientation.ordinal()]) {
                    case 1: {
                        ((q1)x00).setTranslationX(f2);
                        return;
                    }
                    case 2: {
                        ((q1)x00).setTranslationY(-f2);
                    }
                }
            }
        });
    }
}

