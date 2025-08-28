package androidx.compose.ui.window;

import U7.a;
import U7.l;
import U7.p;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager.LayoutParams;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InfiniteAnimationPolicyKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.A;
import g0.e;
import g0.x;
import java.util.UUID;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class AndroidPopup_androidKt {
    public static final Z0 a;

    static {
        AndroidPopup_androidKt.a = CompositionLocalKt.compositionLocalOf$default(null, AndroidPopup_androidKt.LocalPopupTestTag.1.INSTANCE, 1, null);
    }

    public static final void Popup(t t0, a a0, u u0, p p0, o o0, int v, int v1) {
        u u1;
        a a1;
        s s1;
        boolean z;
        int v4;
        String s;
        LayoutDirection layoutDirection0;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-830247068);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(u0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            a a2 = (v1 & 2) == 0 ? a0 : null;
            u u2 = (v1 & 4) == 0 ? u0 : new u(false, false, false, false, 15, null);
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object object1 = ((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            Object object2 = ((s)o1).consume(AndroidPopup_androidKt.a);
            Object object3 = ((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection());
            v v3 = k.rememberCompositionContext(((s)o1), 0);
            a2 a20 = N1.rememberUpdatedState(p0, ((s)o1), v2 >> 9 & 14);
            UUID uUID0 = (UUID)RememberSaveableKt.rememberSaveable(new Object[0], null, null, androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1.INSTANCE, ((s)o1), 0xC00, 6);
            Object object4 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object4 == n0.getEmpty()) {
                layoutDirection0 = (LayoutDirection)object3;
                s = (String)object2;
                v4 = v2;
                PopupLayout popupLayout0 = new PopupLayout(a2, u2, ((String)object2), ((View)object0), ((e)object1), t0, uUID0, null, 0x80, null);
                z = true;
                popupLayout0.setContent(v3, b.composableLambdaInstance(0x4DA88F2F, true, new p(popupLayout0, a20) {
                    final a2 $currentContent$delegate;
                    final PopupLayout $this_apply;

                    {
                        this.$this_apply = popupLayout0;
                        this.$currentContent$delegate = a20;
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
                        w w0 = q.semantics$default(w.Companion, false, androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1.INSTANCE, 1, null);
                        boolean z = ((s)o0).changedInstance(this.$this_apply);
                        PopupLayout popupLayout0 = this.$this_apply;
                        Object object0 = ((s)o0).rememberedValue();
                        if(z || object0 == o.Companion.getEmpty()) {
                            object0 = new l() {
                                final PopupLayout $this_apply;

                                {
                                    this.$this_apply = popupLayout0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke-ozmzZPI(((A)object0).unbox-impl());
                                    return L.INSTANCE;
                                }

                                public final void invoke-ozmzZPI(long v) {
                                    A a0 = A.box-impl(v);
                                    this.$this_apply.setPopupContentSize-fhxjrPA(a0);
                                    this.$this_apply.updatePosition();
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        w w1 = androidx.compose.ui.draw.a.alpha(F0.onSizeChanged(w0, ((l)object0)), (this.$this_apply.getCanCalculatePosition() ? 1.0f : 0.0f));
                        androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(606497925, true, new p() {
                            final a2 $currentContent$delegate;

                            {
                                this.$currentContent$delegate = a20;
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
                                boolean z = !z.A(AndroidPopup_androidKt.access$Popup$lambda$1(this.$currentContent$delegate), o0, 0);
                            }
                        }, ((s)o0), 54);
                        AndroidPopup_androidKt.SimpleStack.1 androidPopup_androidKt$SimpleStack$10 = AndroidPopup_androidKt.SimpleStack.1.INSTANCE;
                        int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w2 = androidx.compose.ui.n.materializeModifier(((s)o0), w1);
                        f f1 = g.Companion;
                        a a1 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a1);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        o o1 = Updater.constructor-impl(((s)o0));
                        Updater.set-impl(o1, androidPopup_androidKt$SimpleStack$10, f1.getSetMeasurePolicy());
                        Updater.set-impl(o1, f0, f1.getSetResolvedCompositionLocals());
                        p p0 = f1.getSetCompositeKeyHash();
                        if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                            z.w(v1, ((s)o1), v1, p0);
                        }
                        a0.invoke(((s)o0), B.e.g(f1, ((s)o1), w2, 6));
                        ((s)o0).endNode();

                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        final class androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1 extends Lambda implements l {
                            public static final androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1 INSTANCE;

                            static {
                                androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1.INSTANCE = new androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1();
                            }

                            public androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupLayout.1.1.1.1() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.popup(w0);
                            }
                        }

                    }
                }));
                s1 = (s)o1;
                s1.updateRememberedValue(popupLayout0);
                object4 = popupLayout0;
            }
            else {
                layoutDirection0 = (LayoutDirection)object3;
                s = (String)object2;
                s1 = (s)o1;
                v4 = v2;
                z = true;
            }
            boolean z1 = s1.changedInstance(((PopupLayout)object4));
            boolean z2 = s1.changed(s);
            boolean z3 = s1.changed(layoutDirection0);
            Object object5 = s1.rememberedValue();
            if((z1 | (v4 & 0x70) == 0x20 | ((v4 & 0x380) == 0x100 ? 1 : 0) | z2 | z3) != 0 || object5 == n0.getEmpty()) {
                object5 = new l(((PopupLayout)object4), a2, u2, s, layoutDirection0) {
                    final LayoutDirection $layoutDirection;
                    final a $onDismissRequest;
                    final PopupLayout $popupLayout;
                    final u $properties;
                    final String $testTag;

                    {
                        this.$popupLayout = popupLayout0;
                        this.$onDismissRequest = a0;
                        this.$properties = u0;
                        this.$testTag = s;
                        this.$layoutDirection = layoutDirection0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$popupLayout.show();
                        this.$popupLayout.updateParameters(this.$onDismissRequest, this.$properties, this.$testTag, this.$layoutDirection);
                        return new c(this.$popupLayout);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s1.updateRememberedValue(object5);
            }
            EffectsKt.DisposableEffect(((PopupLayout)object4), ((l)object5), s1, 0);
            boolean z4 = s1.changedInstance(((PopupLayout)object4));
            boolean z5 = s1.changed(s);
            boolean z6 = s1.changed(layoutDirection0);
            Object object6 = s1.rememberedValue();
            if(((v4 & 0x70) == 0x20 | z4 | ((v4 & 0x380) == 0x100 ? 1 : 0) | z5 | z6) != 0 || object6 == n0.getEmpty()) {
                object6 = new a(((PopupLayout)object4), a2, u2, s, layoutDirection0) {
                    final LayoutDirection $layoutDirection;
                    final a $onDismissRequest;
                    final PopupLayout $popupLayout;
                    final u $properties;
                    final String $testTag;

                    {
                        this.$popupLayout = popupLayout0;
                        this.$onDismissRequest = a0;
                        this.$properties = u0;
                        this.$testTag = s;
                        this.$layoutDirection = layoutDirection0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$popupLayout.updateParameters(this.$onDismissRequest, this.$properties, this.$testTag, this.$layoutDirection);
                    }
                };
                s1.updateRememberedValue(object6);
            }
            EffectsKt.SideEffect(((a)object6), s1, 0);
            boolean z7 = s1.changedInstance(((PopupLayout)object4));
            if((v4 & 14) != 4) {
                z = false;
            }
            Object object7 = s1.rememberedValue();
            if((z | z7) != 0 || object7 == n0.getEmpty()) {
                object7 = new l(((PopupLayout)object4), t0) {
                    final PopupLayout $popupLayout;
                    final t $popupPositionProvider;

                    {
                        this.$popupLayout = popupLayout0;
                        this.$popupPositionProvider = t0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$popupLayout.setPositionProvider(this.$popupPositionProvider);
                        this.$popupLayout.updatePosition();
                        return new d();
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s1.updateRememberedValue(object7);
            }
            EffectsKt.DisposableEffect(t0, ((l)object7), s1, v4 & 14);
            boolean z8 = s1.changedInstance(((PopupLayout)object4));
            Object object8 = s1.rememberedValue();
            if(z8 || object8 == n0.getEmpty()) {
                object8 = new p(((PopupLayout)object4), null) {
                    final PopupLayout $popupLayout;
                    private Object L$0;
                    int label;

                    {
                        this.$popupLayout = popupLayout0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1(this.$popupLayout, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        V v0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                v0 = (V)this.L$0;
                                goto label_9;
                            }
                            case 1: {
                                v0 = (V)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        while(true) {
                            this.$popupLayout.pollForLocationOnScreenChange();
                        label_9:
                            if(!W.isActive(v0)) {
                                break;
                            }
                            this.L$0 = v0;
                            this.label = 1;
                            if(InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1.INSTANCE, this) != object1) {
                                continue;
                            }
                            return object1;
                        }
                        return L.INSTANCE;

                        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        final class androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1 extends Lambda implements l {
                            public static final androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1 INSTANCE;

                            static {
                                androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1.INSTANCE = new androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1();
                            }

                            public androidx.compose.ui.window.AndroidPopup_androidKt.Popup.5.1.1() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                            }
                        }

                    }
                };
                s1.updateRememberedValue(object8);
            }
            EffectsKt.LaunchedEffect(((PopupLayout)object4), ((p)object8), s1, 0);
            androidx.compose.ui.t t1 = w.Companion;
            boolean z9 = s1.changedInstance(((PopupLayout)object4));
            Object object9 = s1.rememberedValue();
            if(z9 || object9 == n0.getEmpty()) {
                object9 = new l(((PopupLayout)object4)) {
                    final PopupLayout $popupLayout;

                    {
                        this.$popupLayout = popupLayout0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((N)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(N n0) {
                        N n1 = n0.getParentLayoutCoordinates();
                        kotlin.jvm.internal.A.checkNotNull(n1);
                        this.$popupLayout.updateParentLayoutCoordinates(n1);
                    }
                };
                s1.updateRememberedValue(object9);
            }
            w w0 = B0.onGloballyPositioned(t1, ((l)object9));
            boolean z10 = s1.changedInstance(((PopupLayout)object4));
            boolean z11 = s1.changed(layoutDirection0);
            Object object10 = s1.rememberedValue();
            if((z10 | z11) != 0 || object10 == n0.getEmpty()) {
                object10 = new AndroidPopup_androidKt.Popup.8.1(((PopupLayout)object4), layoutDirection0);
                s1.updateRememberedValue(object10);
            }
            int v5 = k.getCurrentCompositeKeyHash(s1, 0);
            F f0 = s1.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s1, w0);
            f f1 = g.Companion;
            a a3 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a3);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, ((n0)object10), s1, f0);
            if(s1.getInserting() || !kotlin.jvm.internal.A.areEqual(s1.rememberedValue(), v5)) {
                z.w(v5, s1, v5, p1);
            }
            Updater.set-impl(s1, w1, f1.getSetModifier());
            s1.endNode();
            a1 = a2;
            u1 = u2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            a1 = a0;
            u1 = u0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t0, a1, u1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final a $onDismissRequest;
                final t $popupPositionProvider;
                final u $properties;

                {
                    this.$popupPositionProvider = t0;
                    this.$onDismissRequest = a0;
                    this.$properties = u0;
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
                    AndroidPopup_androidKt.Popup(this.$popupPositionProvider, this.$onDismissRequest, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1 extends Lambda implements a {
            public static final androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1 INSTANCE;

            static {
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1.INSTANCE = new androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1();
            }

            public androidx.compose.ui.window.AndroidPopup_androidKt.Popup.popupId.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final UUID invoke() {
                return UUID.randomUUID();
            }
        }

    }

    public static final void Popup-K5zGePQ(androidx.compose.ui.g g0, long v, a a0, u u0, p p0, o o0, int v1, int v2) {
        u u1;
        a a2;
        long v5;
        androidx.compose.ui.g g1;
        a a1;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x119A1011);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(g0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            v4 = v;
        }
        else if((v1 & 0x30) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x20 : 16);
        }
        else {
            v4 = v;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            a1 = a0;
        }
        else if((v1 & 0x180) == 0) {
            a1 = a0;
            v3 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        else {
            a1 = a0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(u0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            androidx.compose.ui.g g2 = (v2 & 1) == 0 ? g0 : androidx.compose.ui.g.Companion.getTopStart();
            int v6 = 0;
            if((v2 & 2) != 0) {
                v4 = g0.v.IntOffset(0, 0);
            }
            if((v2 & 4) != 0) {
                a1 = null;
            }
            u u2 = (v2 & 8) == 0 ? u0 : new u(false, false, false, false, 15, null);
            if((v3 & 0x70) == 0x20) {
                v6 = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v3 & 14) == 4 ? 1 : 0) | v6) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new androidx.compose.ui.window.a(g2, v4, null);
                ((s)o1).updateRememberedValue(object0);
            }
            AndroidPopup_androidKt.Popup(((androidx.compose.ui.window.a)object0), a1, u2, p0, ((s)o1), v3 >> 3 & 0x1FF0, 0);
            g1 = g2;
            u1 = u2;
            v5 = v4;
            a2 = a1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            g1 = g0;
            v5 = v4;
            a2 = a1;
            u1 = u0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g1, v5, a2, u1, p0, v1, v2) {
                final int $$changed;
                final int $$default;
                final androidx.compose.ui.g $alignment;
                final p $content;
                final long $offset;
                final a $onDismissRequest;
                final u $properties;

                {
                    this.$alignment = g0;
                    this.$offset = v;
                    this.$onDismissRequest = a0;
                    this.$properties = u0;
                    this.$content = p0;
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
                    AndroidPopup_androidKt.Popup-K5zGePQ(this.$alignment, this.$offset, this.$onDismissRequest, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void PopupTestTag(String s, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-498879600);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(AndroidPopup_androidKt.a.provides(s), p0, o1, v1 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, p0, v) {
                final int $$changed;
                final p $content;
                final String $tag;

                {
                    this.$tag = s;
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
                    AndroidPopup_androidKt.PopupTestTag(this.$tag, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final p access$Popup$lambda$1(a2 a20) {
        return (p)a20.getValue();
    }

    public static final int access$createFlags(boolean z, SecureFlagPolicy secureFlagPolicy0, boolean z1) {
        int v = z ? 0x40000 : 0x40008;
        if(secureFlagPolicy0 == SecureFlagPolicy.SecureOn) {
            v |= 0x2000;
        }
        return z1 ? v : v | 0x200;
    }

    public static final int access$flagsWithSecureFlagInherited(u u0, boolean z) {
        if(u0.getInheritSecurePolicy$ui_release() && z) {
            return u0.getFlags$ui_release() | 0x2000;
        }
        return !u0.getInheritSecurePolicy$ui_release() || z ? u0.getFlags$ui_release() : u0.getFlags$ui_release() & 0xFFFFDFFF;
    }

    public static final x access$toIntBounds(Rect rect0) {
        return new x(rect0.left, rect0.top, rect0.right, rect0.bottom);
    }

    public static final Z0 getLocalPopupTestTag() {
        return AndroidPopup_androidKt.a;
    }

    public static final boolean isFlagSecureEnabled(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getRootView().getLayoutParams();
        WindowManager.LayoutParams windowManager$LayoutParams0 = viewGroup$LayoutParams0 instanceof WindowManager.LayoutParams ? ((WindowManager.LayoutParams)viewGroup$LayoutParams0) : null;
        return windowManager$LayoutParams0 != null && (windowManager$LayoutParams0.flags & 0x2000) != 0;
    }

    // 去混淆评级： 低(30)
    public static final boolean isPopupLayout(View view0, String s) {
        return view0 instanceof PopupLayout && (s == null || kotlin.jvm.internal.A.areEqual(s, ((PopupLayout)view0).getTestTag()));
    }

    public static boolean isPopupLayout$default(View view0, String s, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        return AndroidPopup_androidKt.isPopupLayout(view0, s);
    }
}

