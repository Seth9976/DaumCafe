package androidx.compose.foundation.text.selection;

import O.i;
import R.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.LongPressTextDragObserverKt;
import androidx.compose.foundation.text.P;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;

public abstract class SelectionContainerKt {
    public static final void DisableSelection(p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x1407EC36);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(K.getLocalSelectionRegistrar().provides(null), p0, o1, v1 << 3 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, v) {
                final int $$changed;
                final p $content;

                {
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SelectionContainerKt.DisableSelection(this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SelectionContainer(w w0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xBFE532B0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((D0)object0).getValue();
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new l(((D0)object0)) {
                    final D0 $selection$delegate;

                    {
                        this.$selection$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.foundation.text.selection.o)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.text.selection.o o0) {
                        SelectionContainerKt.access$SelectionContainer$lambda$2(this.$selection$delegate, o0);
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            SelectionContainerKt.SelectionContainer(w0, ((androidx.compose.foundation.text.selection.o)object1), ((l)object2), p0, ((s)o1), v2 & 14 | 0x180 | v2 << 6 & 0x1C00, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$content = p0;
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
                    SelectionContainerKt.SelectionContainer(this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SelectionContainer(w w0, androidx.compose.foundation.text.selection.o o0, l l0, p p0, o o1, int v, int v1) {
        int v2;
        o o2 = ((s)o1).startRestartGroup(2078139907);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o2).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            SelectionRegistrarImpl selectionRegistrarImpl0 = (SelectionRegistrarImpl)RememberSaveableKt.rememberSaveable(new Object[0], SelectionRegistrarImpl.Companion.getSaver(), null, androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1.INSTANCE, o2, 0xC00, 4);
            Object object0 = ((s)o2).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new SelectionManager(selectionRegistrarImpl0);
                ((s)o2).updateRememberedValue(object0);
            }
            ((SelectionManager)object0).setHapticFeedBack(((a)((s)o2).consume(CompositionLocalsKt.getLocalHapticFeedback())));
            ((SelectionManager)object0).setClipboardManager(((x0)((s)o2).consume(CompositionLocalsKt.getLocalClipboardManager())));
            ((SelectionManager)object0).setTextToolbar(((s1)((s)o2).consume(CompositionLocalsKt.getLocalTextToolbar())));
            ((SelectionManager)object0).setOnSelectionChange(l0);
            ((SelectionManager)object0).setSelection(o0);
            ContextMenu_androidKt.ContextMenuArea(((SelectionManager)object0), b.rememberComposableLambda(-123806316, true, new p(selectionRegistrarImpl0, w0, ((SelectionManager)object0), p0) {
                final p $children;
                final SelectionManager $manager;
                final w $modifier;
                final SelectionRegistrarImpl $registrarImpl;

                {
                    this.$registrarImpl = selectionRegistrarImpl0;
                    this.$modifier = w0;
                    this.$manager = selectionManager0;
                    this.$children = p0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    CompositionLocalKt.CompositionLocalProvider(K.getLocalSelectionRegistrar().provides(this.$registrarImpl), b.rememberComposableLambda(0x37C17254, true, new p(this.$manager, this.$children) {
                        final p $children;
                        final SelectionManager $manager;
                        final w $modifier;

                        {
                            this.$modifier = w0;
                            this.$manager = selectionManager0;
                            this.$children = p0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = this.$manager.getModifier();
                            SimpleLayoutKt.SimpleLayout(this.$modifier.then(w0), b.rememberComposableLambda(0x51F9571E, true, new p(this.$manager) {
                                final p $children;
                                final SelectionManager $manager;

                                {
                                    this.$children = p0;
                                    this.$manager = selectionManager0;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((o)object0), ((Number)object1).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(o o0, int v) {
                                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    this.$children.invoke(o0, 0);
                                    if(this.$manager.isInTouchMode() && this.$manager.getHasFocus() && !this.$manager.isTriviallyCollapsedSelection$foundation_release()) {
                                        ((s)o0).startReplaceGroup(0xCB6A46BD);
                                        androidx.compose.foundation.text.selection.o o1 = this.$manager.getSelection();
                                        if(o1 == null) {
                                            ((s)o0).startReplaceGroup(0xCB6ADE77);
                                        }
                                        else {
                                            ((s)o0).startReplaceGroup(-882188680);
                                            SelectionManager selectionManager0 = this.$manager;
                                            ((s)o0).startReplaceGroup(0x592480C2);
                                            List list0 = h0.listOf(new Boolean[]{Boolean.TRUE, Boolean.FALSE});
                                            int v2 = list0.size();
                                            for(int v1 = 0; v1 < v2; ++v1) {
                                                boolean z = ((Boolean)list0.get(v1)).booleanValue();
                                                boolean z1 = ((s)o0).changed(z);
                                                Object object0 = ((s)o0).rememberedValue();
                                                if(z1 || object0 == o.Companion.getEmpty()) {
                                                    object0 = selectionManager0.handleDragObserver(z);
                                                    ((s)o0).updateRememberedValue(object0);
                                                }
                                                boolean z2 = ((s)o0).changed(z);
                                                Object object1 = ((s)o0).rememberedValue();
                                                if(z2 || object1 == o.Companion.getEmpty()) {
                                                    androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.3.1.1.1.1.positionProvider.1.1 selectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$10 = z ? new U7.a() {
                                                        final SelectionManager $manager;

                                                        {
                                                            this.$manager = selectionManager0;
                                                            super(0);
                                                        }

                                                        @Override  // U7.a
                                                        public Object invoke() {
                                                            return i.box-impl(this.invoke-F1C5BW0());
                                                        }

                                                        public final long invoke-F1C5BW0() {
                                                            i i0 = this.$manager.getStartHandlePosition-_m7T9-E();
                                                            return i0 == null ? i.Companion.getUnspecified-F1C5BW0() : i0.unbox-impl();
                                                        }
                                                    } : new U7.a() {
                                                        final SelectionManager $manager;

                                                        {
                                                            this.$manager = selectionManager0;
                                                            super(0);
                                                        }

                                                        @Override  // U7.a
                                                        public Object invoke() {
                                                            return i.box-impl(this.invoke-F1C5BW0());
                                                        }

                                                        public final long invoke-F1C5BW0() {
                                                            i i0 = this.$manager.getEndHandlePosition-_m7T9-E();
                                                            return i0 == null ? i.Companion.getUnspecified-F1C5BW0() : i0.unbox-impl();
                                                        }
                                                    };
                                                    object1 = selectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$10;
                                                    ((s)o0).updateRememberedValue(object1);
                                                }
                                                ResolvedTextDirection resolvedTextDirection0 = z ? o1.getStart().getDirection() : o1.getEnd().getDirection();
                                                androidx.compose.foundation.text.selection.w w0 = new androidx.compose.foundation.text.selection.w(((U7.a)object1));
                                                boolean z3 = o1.getHandlesCrossed();
                                                t t0 = w.Companion;
                                                boolean z4 = ((s)o0).changedInstance(((P)object0));
                                                Object object2 = ((s)o0).rememberedValue();
                                                if(z4 || object2 == o.Companion.getEmpty()) {
                                                    object2 = new p(null) {
                                                        final P $observer;
                                                        private Object L$0;
                                                        int label;

                                                        {
                                                            this.$observer = p0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            d d1 = new androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.3.1.1.1.1.1.1(this.$observer, d0);
                                                            d1.L$0 = object0;
                                                            return d1;
                                                        }

                                                        public final Object invoke(H h0, d d0) {
                                                            return ((androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.3.1.1.1.1.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                                                                    r.throwOnFailure(object0);
                                                                    this.label = 1;
                                                                    return LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(((H)this.L$0), this.$observer, this) == object1 ? object1 : L.INSTANCE;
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
                                                    ((s)o0).updateRememberedValue(object2);
                                                }
                                                AndroidSelectionHandles_androidKt.SelectionHandle-pzduO1o(w0, z, resolvedTextDirection0, z3, 0L, Q.pointerInput(t0, ((P)object0), ((p)object2)), ((s)o0), 0, 16);
                                            }
                                            ((s)o0).endReplaceGroup();
                                        }
                                        ((s)o0).endReplaceGroup();
                                        ((s)o0).endReplaceGroup();
                                        return;
                                    }
                                    ((s)o0).startReplaceGroup(0xCB80F247);
                                    ((s)o0).endReplaceGroup();
                                }
                            }, o0, 54), o0, 0x30, 0);
                        }
                    }, o0, 54), o0, a1.$stable | 0x30);
                }
            }, ((s)o2), 54), ((s)o2), 0x30);
            boolean z = ((s)o2).changedInstance(((SelectionManager)object0));
            Object object1 = ((s)o2).rememberedValue();
            if(z || object1 == n0.getEmpty()) {
                object1 = new l(((SelectionManager)object0)) {
                    final SelectionManager $manager;

                    {
                        this.$manager = selectionManager0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        return new v(this.$manager);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((s)o2).updateRememberedValue(object1);
            }
            EffectsKt.DisposableEffect(((SelectionManager)object0), ((l)object1), ((s)o2), 0);
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, o0, l0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $children;
                final w $modifier;
                final l $onSelectionChange;
                final androidx.compose.foundation.text.selection.o $selection;

                {
                    this.$modifier = w0;
                    this.$selection = o0;
                    this.$onSelectionChange = l0;
                    this.$children = p0;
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
                    SelectionContainerKt.SelectionContainer(this.$modifier, this.$selection, this.$onSelectionChange, this.$children, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1 INSTANCE;

            static {
                androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1.INSTANCE = new androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1();
            }

            public androidx.compose.foundation.text.selection.SelectionContainerKt.SelectionContainer.registrarImpl.1() {
                super(0);
            }

            public final SelectionRegistrarImpl invoke() {
                return new SelectionRegistrarImpl();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final void access$SelectionContainer$lambda$2(D0 d00, androidx.compose.foundation.text.selection.o o0) {
        d00.setValue(o0);
    }
}

