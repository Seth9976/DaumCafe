package androidx.compose.foundation.text;

import O.j;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.T;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.input.pointer.t;
import androidx.compose.ui.input.pointer.u;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.l0;
import androidx.compose.ui.platform.u1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.b0;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.r;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public final class TextLinkScope {
    public static final int $stable = 8;
    public final i a;
    public final D0 b;
    public i c;
    public final SnapshotStateList d;

    public TextLinkScope(i i0) {
        super();
        this.a = i0;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
        e e0 = new e(i0);
        List list0 = i0.getLinkAnnotations(0, i0.length());
        int v1 = list0.size();
        for(int v = 0; v < v1; ++v) {
            g g0 = (g)list0.get(v);
            b0 b00 = ((r)g0.getItem()).getStyles();
            if(b00 != null) {
                S s0 = b00.getStyle();
                if(s0 != null) {
                    e0.addStyle(s0, g0.getStart(), g0.getEnd());
                }
            }
        }
        this.c = e0.toAnnotatedString();
        this.d = N1.mutableStateListOf();
    }

    public final void LinksComposables(o o0, int v) {
        List list1;
        o o1 = ((s)o0).startRestartGroup(0x44D294DA);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            u1 u10 = (u1)s0.consume(CompositionLocalsKt.getLocalUriHandler());
            List list0 = this.c.getLinkAnnotations(0, this.c.length());
            int v2 = list0.size();
            int v3 = 0;
            while(v3 < v2) {
                g g0 = (g)list0.get(v3);
                if(g0.getStart() == g0.getEnd()) {
                    list1 = list0;
                    s0.startReplaceGroup(1388179022);
                }
                else {
                    s0.startReplaceGroup(0x52959B10);
                    Object object0 = s0.rememberedValue();
                    n n0 = o.Companion;
                    if(object0 == n0.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        s0.updateRememberedValue(object0);
                    }
                    TextLinkScope.clipLink.1 textLinkScope$clipLink$10 = new TextLinkScope.clipLink.1(this, g0);
                    list1 = list0;
                    w w0 = q.semantics$default(u.pointerHoverIcon$default(T.hoverable$default(w0.graphicsLayer(w.Companion, textLinkScope$clipLink$10).then(new m0(new f0(this, g0))), ((androidx.compose.foundation.interaction.o)object0), false, 2, null), t.Companion.getHand(), false, 2, null), false, androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1.INSTANCE, 1, null);
                    boolean z = s0.changedInstance(this);
                    boolean z1 = s0.changed(g0);
                    boolean z2 = s0.changedInstance(u10);
                    Object object1 = s0.rememberedValue();
                    if((z | z1 | z2) != 0 || object1 == n0.getEmpty()) {
                        object1 = new a(g0, u10) {
                            final g $range;
                            final u1 $uriHandler;

                            {
                                TextLinkScope.this = textLinkScope0;
                                this.$range = g0;
                                this.$uriHandler = u10;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                TextLinkScope.access$handleLink(TextLinkScope.this, ((r)this.$range.getItem()), this.$uriHandler);
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    S s1 = null;
                    BoxKt.Box(ClickableKt.combinedClickable-XVZzFYc$default(w0, ((androidx.compose.foundation.interaction.o)object0), null, false, null, null, null, null, null, ((a)object1), 0xFC, null), s0, 0);
                    if(i0.access$isNullOrEmpty(((r)g0.getItem()).getStyles())) {
                        s0.startReplaceGroup(0x52BDB80E);
                    }
                    else {
                        s0.startReplaceGroup(1386296950);
                        Object object2 = s0.rememberedValue();
                        if(object2 == n0.getEmpty()) {
                            object2 = new F();
                            s0.updateRememberedValue(object2);
                        }
                        Object object3 = s0.rememberedValue();
                        if(object3 == n0.getEmpty()) {
                            object3 = new p(((androidx.compose.foundation.interaction.o)object0), null) {
                                final androidx.compose.foundation.interaction.o $interactionSource;
                                final F $linkStateObserver;
                                int label;

                                {
                                    this.$linkStateObserver = f0;
                                    this.$interactionSource = o0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.3.1(this.$linkStateObserver, this.$interactionSource, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            this.label = 1;
                                            return this.$linkStateObserver.collectInteractionsForLinks(this.$interactionSource, this) == object1 ? object1 : L.INSTANCE;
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
                            s0.updateRememberedValue(object3);
                        }
                        EffectsKt.LaunchedEffect(((androidx.compose.foundation.interaction.o)object0), ((p)object3), s0, 6);
                        Boolean boolean0 = Boolean.valueOf(((F)object2).isHovered());
                        Boolean boolean1 = Boolean.valueOf(((F)object2).isFocused());
                        Boolean boolean2 = Boolean.valueOf(((F)object2).isPressed());
                        b0 b00 = ((r)g0.getItem()).getStyles();
                        S s2 = b00 == null ? null : b00.getStyle();
                        b0 b01 = ((r)g0.getItem()).getStyles();
                        S s3 = b01 == null ? null : b01.getFocusedStyle();
                        b0 b02 = ((r)g0.getItem()).getStyles();
                        S s4 = b02 == null ? null : b02.getHoveredStyle();
                        b0 b03 = ((r)g0.getItem()).getStyles();
                        if(b03 != null) {
                            s1 = b03.getPressedStyle();
                        }
                        Object[] arr_object = {boolean0, boolean1, boolean2, s2, s3, s4, s1};
                        boolean z3 = s0.changedInstance(this);
                        boolean z4 = s0.changed(g0);
                        Object object4 = s0.rememberedValue();
                        if((z3 | z4) != 0 || object4 == n0.getEmpty()) {
                            object4 = new l(g0, ((F)object2)) {
                                final F $linkStateObserver;
                                final g $range;

                                {
                                    TextLinkScope.this = textLinkScope0;
                                    this.$range = g0;
                                    this.$linkStateObserver = f0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((androidx.compose.foundation.text.L)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.text.L l0) {
                                    S s4;
                                    S s2;
                                    TextLinkScope textLinkScope0 = TextLinkScope.this;
                                    b0 b00 = ((r)this.$range.getItem()).getStyles();
                                    S s0 = null;
                                    S s1 = b00 == null ? null : b00.getStyle();
                                    if(this.$linkStateObserver.isFocused()) {
                                        b0 b01 = ((r)this.$range.getItem()).getStyles();
                                        s2 = b01 == null ? null : b01.getFocusedStyle();
                                    }
                                    else {
                                        s2 = null;
                                    }
                                    S s3 = TextLinkScope.access$mergeOrUse(textLinkScope0, s1, s2);
                                    if(this.$linkStateObserver.isHovered()) {
                                        b0 b02 = ((r)this.$range.getItem()).getStyles();
                                        s4 = b02 == null ? null : b02.getHoveredStyle();
                                    }
                                    else {
                                        s4 = null;
                                    }
                                    S s5 = TextLinkScope.access$mergeOrUse(textLinkScope0, s3, s4);
                                    if(this.$linkStateObserver.isPressed()) {
                                        b0 b03 = ((r)this.$range.getItem()).getStyles();
                                        if(b03 != null) {
                                            s0 = b03.getPressedStyle();
                                        }
                                    }
                                    S s6 = TextLinkScope.access$mergeOrUse(textLinkScope0, s5, s0);
                                    if(s6 != null) {
                                        l0.replaceStyle(s6, this.$range.getStart(), this.$range.getEnd());
                                    }
                                }
                            };
                            s0.updateRememberedValue(object4);
                        }
                        this.a(arr_object, ((l)object4), s0, v1 << 6 & 0x380);
                    }
                    s0.endReplaceGroup();
                }
                s0.endReplaceGroup();
                ++v3;
                list0 = list1;
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        androidx.compose.runtime.u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(v) {
                final int $$changed;
                final TextLinkScope $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = textLinkScope0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.LinksComposables(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1 INSTANCE;

            static {
                androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1.INSTANCE = new androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1();
            }

            public androidx.compose.foundation.text.TextLinkScope.LinksComposables.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.invisibleToUser(w0);
            }
        }

    }

    public final void a(Object[] arr_object, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-2083052099);
        int v1 = (v & 0x30) == 0 ? (((s)o1).changedInstance(l0) ? 0x20 : 16) | v : v;
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(this) ? 0x100 : 0x80);
        }
        ((s)o1).startMovableGroup(-416630839, ((int)arr_object.length));
        for(int v2 = 0; v2 < arr_object.length; ++v2) {
            v1 |= (((s)o1).changedInstance(arr_object[v2]) ? 4 : 0);
        }
        ((s)o1).endMovableGroup();
        if((v1 & 14) == 0) {
            v1 |= 2;
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            K k0 = new K(2);
            k0.add(l0);
            k0.addSpread(arr_object);
            Object[] arr_object1 = k0.toArray(new Object[k0.size()]);
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new TextLinkScope.StyleAnnotation.1.1(this, l0);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(arr_object1, ((l)object0), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        androidx.compose.runtime.u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TextLinkScope.StyleAnnotation.2(this, arr_object, l0, v));
        }
    }

    public static final void access$StyleAnnotation(TextLinkScope textLinkScope0, Object[] arr_object, l l0, o o0, int v) {
        textLinkScope0.a(arr_object, l0, o0, v);
    }

    public static final void access$handleLink(TextLinkScope textLinkScope0, r r0, u1 u10) {
        textLinkScope0.getClass();
        if(r0 instanceof androidx.compose.ui.text.q) {
            r0.getLinkInteractionListener();
            try {
                ((l0)u10).openUri(((androidx.compose.ui.text.q)r0).getUrl());
            }
            catch(IllegalArgumentException unused_ex) {
            }
        }
        else if(r0 instanceof androidx.compose.ui.text.p) {
            r0.getLinkInteractionListener();
        }
    }

    public static final S access$mergeOrUse(TextLinkScope textLinkScope0, S s0, S s1) {
        textLinkScope0.getClass();
        if(s0 != null) {
            S s2 = s0.merge(s1);
            return s2 == null ? s1 : s2;
        }
        return s1;
    }

    public static final w1 access$shapeForRange(TextLinkScope textLinkScope0, g g0) {
        androidx.compose.ui.graphics.r r0;
        if(((Boolean)textLinkScope0.getShouldMeasureLinks().invoke()).booleanValue()) {
            a0 a00 = textLinkScope0.getTextLayoutResult();
            if(a00 == null) {
                r0 = null;
            }
            else {
                g g1 = TextLinkScope.b(g0, a00);
                if(g1 == null) {
                    r0 = null;
                }
                else {
                    U0 u00 = a00.getPathForRange(g1.getStart(), g1.getEnd());
                    O.l l0 = a00.getBoundingBox(g1.getStart());
                    O.l l1 = a00.getBoundingBox(g1.getEnd() - 1);
                    float f = a00.getLineForOffset(g1.getStart()) == a00.getLineForOffset(g1.getEnd() - 1) ? Math.min(l1.getLeft(), l0.getLeft()) : 0.0f;
                    r0 = (androidx.compose.ui.graphics.r)u00;
                    r0.translate-k-4lQ0M(O.i.unaryMinus-F1C5BW0(j.Offset(f, l0.getTop())));
                }
            }
        }
        else {
            r0 = null;
        }
        return r0 != null ? new h0(r0) : null;
    }

    public final i applyAnnotators$foundation_release() {
        i i0;
        SnapshotStateList snapshotStateList0 = this.d;
        if(snapshotStateList0.isEmpty()) {
            i0 = this.c;
        }
        else {
            e e0 = new e(0, 1, null);
            e0.append(this.a);
            androidx.compose.foundation.text.L l0 = new androidx.compose.foundation.text.L(e0);
            int v1 = snapshotStateList0.size();
            for(int v = 0; v < v1; ++v) {
                ((l)snapshotStateList0.get(v)).invoke(l0);
            }
            i0 = e0.toAnnotatedString();
        }
        this.c = i0;
        return i0;
    }

    public static g b(g g0, a0 a00) {
        int v = a0.getLineEnd$default(a00, a00.getLineCount() - 1, false, 2, null);
        return g0.getStart() >= v ? null : g.copy$default(g0, null, 0, Math.min(g0.getEnd(), v), null, 11, null);
    }

    public final i getInitialText$foundation_release() {
        return this.a;
    }

    public final a getShouldMeasureLinks() {
        return new a() {
            {
                TextLinkScope.this = textLinkScope0;
                super(0);
            }

            public final Boolean invoke() {
                i i0 = TextLinkScope.this.getText$foundation_release();
                a0 a00 = TextLinkScope.this.getTextLayoutResult();
                if(a00 != null) {
                    Z z0 = a00.getLayoutInput();
                    return z0 == null ? Boolean.valueOf(A.areEqual(i0, null)) : Boolean.valueOf(A.areEqual(i0, z0.getText()));
                }
                return Boolean.valueOf(A.areEqual(i0, null));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
    }

    public final i getText$foundation_release() {
        return this.c;
    }

    public final a0 getTextLayoutResult() {
        return (a0)this.b.getValue();
    }

    public final void setText$foundation_release(i i0) {
        this.c = i0;
    }

    public final void setTextLayoutResult(a0 a00) {
        this.b.setValue(a00);
    }
}

