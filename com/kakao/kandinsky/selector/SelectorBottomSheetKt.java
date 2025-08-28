package com.kakao.kandinsky.selector;

import B.e;
import B.j;
import B.k;
import U7.a;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.W0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.z;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001Aw\u0010\t\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002 \b\u0002\u0010\u0005\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00010\u00032 \b\u0002\u0010\u0006\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "onDismiss", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/G;", "topBar", "content", "Lkotlin/Function1;", "bottomBar", "SelectorBottomSheet", "(LU7/a;LU7/r;LU7/r;LU7/q;Landroidx/compose/runtime/o;II)V", "selector_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SelectorBottomSheetKt {
    public static final void SelectorBottomSheet(a a0, r r0, r r1, q q0, o o0, int v, int v1) {
        q q1;
        r r3;
        r r2;
        int v2;
        A.checkNotNullParameter(a0, "onDismiss");
        o o1 = ((s)o0).startRestartGroup(0x9DEACCBC);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(r1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            r r4 = (v1 & 2) == 0 ? r0 : ComposableSingletons.SelectorBottomSheetKt.INSTANCE.getLambda-1$selector_release();
            r r5 = (v1 & 4) == 0 ? r1 : ComposableSingletons.SelectorBottomSheetKt.INSTANCE.getLambda-2$selector_release();
            q q2 = (v1 & 8) == 0 ? q0 : ComposableSingletons.SelectorBottomSheetKt.INSTANCE.getLambda-3$selector_release();
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v3 = ((I)object0).getCoroutineScope();
            SheetState sheetState0 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, ((s)o1), 6, 2);
            ((s)o1).startMovableGroup(0x6355C0B9, ((s)o1).consume(OrientationKt.getLocalOrientation()));
            w w0 = WindowInsetsPadding_androidKt.safeDrawingPadding(w.Companion);
            j j0 = k.RoundedCornerShape-a9UjIt4$default(10.0f, 10.0f, 0.0f, 0.0f, 12, null);
            long v4 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getScrim-0d7_KjU();
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(a0, w0, sheetState0, 0.0f, j0, W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getInverseSurface-0d7_KjU(), 0L, 0.0f, v4, null, null, null, b.rememberComposableLambda(-572890830, true, new q(r4, r5, q2, v3, sheetState0, a0) {
                final q $bottomBar;
                final r $content;
                final V $coroutine;
                final a $onDismiss;
                final SheetState $sheetState;
                final r $topBar;

                {
                    this.$topBar = r0;
                    this.$content = r1;
                    this.$bottomBar = q0;
                    this.$coroutine = v0;
                    this.$sheetState = sheetState0;
                    this.$onDismiss = a0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((G)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(G g0, o o0, int v) {
                    A.checkNotNullParameter(g0, "$this$ModalBottomSheet");
                    if((v & 14) == 0) {
                        v |= (((s)o0).changed(g0) ? 4 : 2);
                    }
                    if((v & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    com.kakao.kandinsky.selector.SelectorBottomSheetKt.SelectorBottomSheet.1.1 selectorBottomSheetKt$SelectorBottomSheet$1$10 = new a(this.$sheetState, this.$onDismiss) {
                        final V $coroutine;
                        final a $onDismiss;
                        final SheetState $sheetState;

                        {
                            this.$coroutine = v0;
                            this.$sheetState = sheetState0;
                            this.$onDismiss = a0;
                            super(0, z.class, "dismiss", "SelectorBottomSheet$dismiss(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/material3/SheetState;Lkotlin/jvm/functions/Function0;)V", 0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            SelectorBottomSheetKt.access$SelectorBottomSheet$dismiss(this.$coroutine, this.$sheetState, this.$onDismiss);
                        }
                    };
                    this.$topBar.invoke(g0, selectorBottomSheetKt$SelectorBottomSheet$1$10, o0, ((int)(v & 14)));
                    com.kakao.kandinsky.selector.SelectorBottomSheetKt.SelectorBottomSheet.1.2 selectorBottomSheetKt$SelectorBottomSheet$1$20 = new a(this.$sheetState, this.$onDismiss) {
                        final V $coroutine;
                        final a $onDismiss;
                        final SheetState $sheetState;

                        {
                            this.$coroutine = v0;
                            this.$sheetState = sheetState0;
                            this.$onDismiss = a0;
                            super(0, z.class, "dismiss", "SelectorBottomSheet$dismiss(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/material3/SheetState;Lkotlin/jvm/functions/Function0;)V", 0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            SelectorBottomSheetKt.access$SelectorBottomSheet$dismiss(this.$coroutine, this.$sheetState, this.$onDismiss);
                        }
                    };
                    this.$content.invoke(g0, selectorBottomSheetKt$SelectorBottomSheet$1$20, o0, ((int)(v & 14)));
                    this.$bottomBar.invoke(g0, o0, ((int)(v & 14)));
                }
            }, ((s)o1), 54), ((s)o1), v2 & 14 | 0x30000000, 0x180, 0xCC8);
            ((s)o1).endMovableGroup();
            r2 = r4;
            r3 = r5;
            q1 = q2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            r2 = r0;
            r3 = r1;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, r2, r3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final q $bottomBar;
                final r $content;
                final a $onDismiss;
                final r $topBar;

                {
                    this.$onDismiss = a0;
                    this.$topBar = r0;
                    this.$content = r1;
                    this.$bottomBar = q0;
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
                    SelectorBottomSheetKt.SelectorBottomSheet(this.$onDismiss, this.$topBar, this.$content, this.$bottomBar, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void SelectorBottomSheet$dismiss(V v0, SheetState sheetState0, a a0) {
        l.launch$default(v0, null, null, new p(sheetState0, null) {
            final SheetState $sheetState;
            int label;

            {
                this.$sheetState = sheetState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.selector.SelectorBottomSheetKt.SelectorBottomSheet.dismiss.1(this.$sheetState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.selector.SelectorBottomSheetKt.SelectorBottomSheet.dismiss.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$sheetState.hide(this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null).invokeOnCompletion(new U7.l(sheetState0, a0) {
            final a $onDismiss;
            final SheetState $sheetState;

            {
                this.$sheetState = sheetState0;
                this.$onDismiss = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(!this.$sheetState.isVisible()) {
                    this.$onDismiss.invoke();
                }
            }
        });
    }

    public static final void access$SelectorBottomSheet$dismiss(V v0, SheetState sheetState0, a a0) {
        SelectorBottomSheetKt.SelectorBottomSheet$dismiss(v0, sheetState0, a0);
    }
}

