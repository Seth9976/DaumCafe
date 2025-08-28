package androidx.compose.material3;

import B.e;
import G.V;
import G.W;
import G.l;
import G.v;
import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.foundation.text.z;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.A;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.DelayKt;

public final class SearchBarDefaults {
    public static final int $stable;
    public static final SearchBarDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        SearchBarDefaults.INSTANCE = new SearchBarDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        float f = l.INSTANCE.getLevel0-D9Ej5fM();
        SearchBarDefaults.a = f;
        SearchBarDefaults.b = l.INSTANCE.getLevel0-D9Ej5fM();
        SearchBarDefaults.c = f;
        SearchBarDefaults.d = V.INSTANCE.getContainerHeight-D9Ej5fM();
    }

    public final void InputField(String s, U7.l l0, U7.l l1, boolean z, U7.l l2, w w0, boolean z1, p p0, p p1, p p2, TextFieldColors textFieldColors0, o o0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        o o3;
        TextFieldColors textFieldColors1;
        p p5;
        p p4;
        p p3;
        boolean z2;
        w w1;
        o o5;
        o o4;
        TextFieldColors textFieldColors2;
        p p8;
        p p7;
        p p6;
        boolean z3;
        w w2;
        int v5;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x5682199F);
        int v3 = 2;
        if((v2 & 1) == 0) {
            v4 = (v & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v4 = v | 6;
        }
        if((v2 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v4 |= (((s)o2).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v4 |= (((s)o2).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v4 |= (((s)o2).changed(z1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((0x6000000 & v) == 0) {
            v4 |= (((s)o2).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v4 |= (((s)o2).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        if((v1 & 6) == 0) {
            if((v2 & 0x400) == 0 && ((s)o2).changed(textFieldColors0)) {
                v3 = 4;
            }
            v5 = v1 | v3;
        }
        else {
            v5 = v1;
        }
        if((v2 & 0x800) != 0) {
            v5 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v5 |= (((s)o2).changed(o0) ? 0x20 : 16);
        }
        if((v2 & 0x1000) != 0) {
            v5 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v5 |= (((s)o2).changed(this) ? 0x100 : 0x80);
        }
        if((306783379 & v4) != 306783378 || (v5 & 0x93) != 0x92 || !((s)o2).getSkipping()) {
            s s1 = (s)o2;
            s1.startDefaults();
            if((v & 1) == 0 || s1.getDefaultsInvalid()) {
                w w3 = (v2 & 0x20) == 0 ? w0 : w.Companion;
                boolean z4 = (v2 & 0x40) == 0 ? z1 : true;
                p p9 = (v2 & 0x80) == 0 ? p0 : null;
                p p10 = (v2 & 0x100) == 0 ? p1 : null;
                p p11 = (v2 & 0x200) == 0 ? p2 : null;
                textFieldColors2 = (0x400 & v2) == 0 ? textFieldColors0 : this.inputFieldColors-ITpI4ow(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, s1, 0, v5 << 6 & 0xE000, 0x3FFF);
                if((v2 & 0x800) == 0) {
                    o4 = o0;
                    p7 = p10;
                    w2 = w3;
                    p8 = p11;
                    z3 = z4;
                    p6 = p9;
                }
                else {
                    p7 = p10;
                    w2 = w3;
                    p8 = p11;
                    z3 = z4;
                    p6 = p9;
                    o4 = null;
                }
            }
            else {
                s1.skipToGroupEnd();
                w2 = w0;
                z3 = z1;
                p6 = p0;
                p7 = p1;
                p8 = p2;
                textFieldColors2 = textFieldColors0;
                o4 = o0;
            }
            s1.endDefaults();
            s1.startReplaceGroup(0xECE66B20);
            if(o4 == null) {
                Object object0 = s1.rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    s1.updateRememberedValue(object0);
                }
                o5 = (o)object0;
            }
            else {
                o5 = o4;
            }
            s1.endReplaceGroup();
            boolean z5 = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o5, s1, 0).getValue()).booleanValue();
            Object object1 = s1.rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = new FocusRequester();
                s1.updateRememberedValue(object1);
            }
            m m0 = (m)s1.consume(CompositionLocalsKt.getLocalFocusManager());
            String s2 = P.getString-2EP1pXo(G1.m3c_search_bar_search, s1, 0);
            String s3 = P.getString-2EP1pXo(G1.m3c_suggestions_available, s1, 0);
            long v6 = ((k0)s1.consume(TextKt.getLocalTextStyle())).getColor-0d7_KjU();
            if(v6 == 16L) {
                v6 = textFieldColors2.textColor-XeAY9LY$material3_release(z3, false, z5);
            }
            w w4 = A.focusRequester(SizeKt.sizeIn-qDBjuR0$default(w2, SearchBar_androidKt.getSearchBarMinWidth(), SearchBarDefaults.d, SearchBar_androidKt.access$getSearchBarMaxWidth$p(), 0.0f, 8, null), ((FocusRequester)object1));
            Object object2 = s1.rememberedValue();
            if((v4 & 0xE000) == 0x4000 || object2 == n0.getEmpty()) {
                object2 = new U7.l() {
                    final U7.l $onExpandedChange;

                    {
                        this.$onExpandedChange = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((D)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(D d0) {
                        if(d0.isFocused()) {
                            this.$onExpandedChange.invoke(Boolean.TRUE);
                        }
                    }
                };
                s1.updateRememberedValue(object2);
            }
            w w5 = b.onFocusChanged(w4, ((U7.l)object2));
            boolean z6 = s1.changed(s2);
            boolean z7 = s1.changed(s3);
            Object object3 = s1.rememberedValue();
            if(((v4 & 0x1C00) == 0x800 | z6 | z7) != 0 || object3 == n0.getEmpty()) {
                object3 = new U7.l(z, s3, ((FocusRequester)object1)) {
                    final boolean $expanded;
                    final FocusRequester $focusRequester;
                    final String $searchSemantics;
                    final String $suggestionsAvailableSemantics;

                    {
                        this.$searchSemantics = s;
                        this.$expanded = z;
                        this.$suggestionsAvailableSemantics = s1;
                        this.$focusRequester = focusRequester0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setContentDescription(w0, this.$searchSemantics);
                        if(this.$expanded) {
                            SemanticsPropertiesKt.setStateDescription(w0, this.$suggestionsAvailableSemantics);
                        }
                        SemanticsPropertiesKt.onClick$default(w0, null, new a() {
                            final FocusRequester $focusRequester;

                            {
                                this.$focusRequester = focusRequester0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                this.$focusRequester.requestFocus();
                                return true;
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }, 1, null);
                    }
                };
                s1.updateRememberedValue(object3);
            }
            w w6 = q.semantics$default(w5, false, ((U7.l)object3), 1, null);
            k0 k00 = ((k0)s1.consume(TextKt.getLocalTextStyle())).merge(new k0(v6, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
            x1 x10 = new x1(textFieldColors2.cursorColor-vNxB06k$material3_release(false), null);
            androidx.compose.foundation.text.D d0 = new androidx.compose.foundation.text.D(0, null, 0, t.Companion.getSearch-eUduSuo(), null, null, null, 0x77, null);
            Object object4 = s1.rememberedValue();
            if((((v4 & 0x380) == 0x100 ? 1 : 0) | ((v4 & 14) == 4 ? 1 : 0)) != 0 || object4 == n0.getEmpty()) {
                object4 = new U7.l(s) {
                    final U7.l $onSearch;
                    final String $query;

                    {
                        this.$onSearch = l0;
                        this.$query = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((z)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(z z0) {
                        this.$onSearch.invoke(this.$query);
                    }
                };
                s1.updateRememberedValue(object4);
            }
            BasicTextFieldKt.BasicTextField(s, l0, w6, z3, false, k00, d0, new B(null, null, null, null, ((U7.l)object4), null, 0x2F, null), true, 0, 0, null, null, o5, x10, androidx.compose.runtime.internal.b.rememberComposableLambda(-2029278807, true, new U7.q(z3, o5, p6, p7, p8, textFieldColors2) {
                final TextFieldColors $colors;
                final boolean $enabled;
                final o $interactionSource;
                final p $leadingIcon;
                final p $placeholder;
                final String $query;
                final p $trailingIcon;

                {
                    this.$query = s;
                    this.$enabled = z;
                    this.$interactionSource = o0;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$colors = textFieldColors0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((p)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(p p0, androidx.compose.runtime.o o0, int v) {
                    int v1 = (v & 6) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
                    if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    ((s)o0).startReplaceGroup(-1102017390);
                    androidx.compose.runtime.internal.a a0 = this.$leadingIcon == null ? null : androidx.compose.runtime.internal.b.rememberComposableLambda(-1401341985, true, new p() {
                        final p $leading;

                        {
                            this.$leading = p0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = OffsetKt.offset-VpY3zN4$default(w.Companion, SearchBar_androidKt.access$getSearchBarIconOffsetX$p(), 0.0f, 2, null);
                            p p0 = this.$leading;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            a a0 = f1.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                k.invalidApplier();
                            }
                            ((s)o0).startReusableNode();
                            if(((s)o0).getInserting()) {
                                ((s)o0).createNode(a0);
                            }
                            else {
                                ((s)o0).useNode();
                            }
                            androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                            p p1 = com.google.common.base.z.e(f1, o1, n00, o1, f0);
                            if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                                com.google.common.base.z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, ((s)o0), 54);
                    ((s)o0).endReplaceGroup();
                    ((s)o0).startReplaceGroup(-1102010155);
                    androidx.compose.runtime.internal.a a1 = this.$trailingIcon == null ? null : androidx.compose.runtime.internal.b.rememberComposableLambda(907752083, true, new p() {
                        final p $trailing;

                        {
                            this.$trailing = p0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = OffsetKt.offset-VpY3zN4$default(w.Companion, -SearchBar_androidKt.access$getSearchBarIconOffsetX$p(), 0.0f, 2, null);
                            p p0 = this.$trailing;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            a a0 = f1.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                k.invalidApplier();
                            }
                            ((s)o0).startReusableNode();
                            if(((s)o0).getInserting()) {
                                ((s)o0).createNode(a0);
                            }
                            else {
                                ((s)o0).useNode();
                            }
                            androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                            p p1 = com.google.common.base.z.e(f1, o1, n00, o1, f0);
                            if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                                com.google.common.base.z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, ((s)o0), 54);
                    ((s)o0).endReplaceGroup();
                    w1 w10 = SearchBarDefaults.INSTANCE.getInputFieldShape(((s)o0), 6);
                    O0 o00 = TextFieldDefaults.contentPaddingWithoutLabel-a9UjIt4$default(TextFieldDefaults.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    TextFieldDefaults.INSTANCE.DecorationBox(this.$query, p0, this.$enabled, true, androidx.compose.ui.text.input.k0.Companion.getNone(), this.$interactionSource, false, null, this.$placeholder, a0, a1, null, null, null, w10, this.$colors, o00, T.INSTANCE.getLambda-1$material3_release(), ((s)o0), v1 << 3 & 0x70 | 0x6C00, 0x6C00000, 0x38C0);
                }
            }, s1, 54), s1, 0x6180000 | v4 & 14 | v4 & 0x70 | v4 >> 9 & 0x1C00, 0x30000, 0x1E10);
            boolean z8 = !z && z5;
            Boolean boolean0 = Boolean.valueOf(z);
            boolean z9 = s1.changed(z8);
            boolean z10 = s1.changedInstance(m0);
            Object object5 = s1.rememberedValue();
            if((z9 | z10) != 0 || object5 == n0.getEmpty()) {
                object5 = new p(m0, null) {
                    final m $focusManager;
                    final boolean $shouldClearFocus;
                    int label;

                    {
                        this.$shouldClearFocus = z;
                        this.$focusManager = m0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.SearchBarDefaults.InputField.5.1(this.$shouldClearFocus, this.$focusManager, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                    }

                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                        return ((androidx.compose.material3.SearchBarDefaults.InputField.5.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(this.$shouldClearFocus) {
                                    this.label = 1;
                                    if(DelayKt.delay(100L, this) == object1) {
                                        return object1;
                                    }
                                    m.clearFocus$default(this.$focusManager, false, 1, null);
                                    return L.INSTANCE;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                m.clearFocus$default(this.$focusManager, false, 1, null);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                s1.updateRememberedValue(object5);
            }
            EffectsKt.LaunchedEffect(boolean0, ((p)object5), s1, v4 >> 9 & 14);
            w1 = w2;
            p3 = p6;
            z2 = z3;
            p4 = p7;
            p5 = p8;
            o3 = o4;
            textFieldColors1 = textFieldColors2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            p3 = p0;
            p4 = p1;
            p5 = p2;
            textFieldColors1 = textFieldColors0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, l1, z, l2, w1, z2, p3, p4, p5, textFieldColors1, o3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final boolean $expanded;
                final o $interactionSource;
                final p $leadingIcon;
                final w $modifier;
                final U7.l $onExpandedChange;
                final U7.l $onQueryChange;
                final U7.l $onSearch;
                final p $placeholder;
                final String $query;
                final SearchBarDefaults $tmp7_rcvr;
                final p $trailingIcon;

                {
                    this.$tmp7_rcvr = searchBarDefaults0;
                    this.$query = s;
                    this.$onQueryChange = l0;
                    this.$onSearch = l1;
                    this.$expanded = z;
                    this.$onExpandedChange = l2;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$colors = textFieldColors0;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp7_rcvr.InputField(this.$query, this.$onQueryChange, this.$onSearch, this.$expanded, this.$onExpandedChange, this.$modifier, this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public final S1 colors-Klgx-Pg(long v, long v1, TextFieldColors textFieldColors0, androidx.compose.runtime.o o0, int v2, int v3) {
        long v4 = (v3 & 1) == 0 ? v : I.getValue(V.INSTANCE.getContainerColor(), o0, 6);
        long v5 = (v3 & 2) == 0 ? v1 : I.getValue(W.INSTANCE.getDividerColor(), o0, 6);
        return (v3 & 4) == 0 ? new S1(v4, v5, textFieldColors0, null) : new S1(v4, v5, this.inputFieldColors-ITpI4ow(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, o0, 0, v2 << 3 & 0xE000, 0x3FFF), null);
    }

    public final S1 colors-dgg9oW8(long v, long v1, androidx.compose.runtime.o o0, int v2, int v3) {
        long v4 = (v3 & 1) == 0 ? v : I.getValue(V.INSTANCE.getContainerColor(), o0, 6);
        return (v3 & 2) == 0 ? new S1(v4, v1, this.inputFieldColors-ITpI4ow(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, o0, 0, v2 << 6 & 0xE000, 0x3FFF), null) : new S1(v4, I.getValue(W.INSTANCE.getDividerColor(), o0, 6), this.inputFieldColors-ITpI4ow(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, o0, 0, v2 << 6 & 0xE000, 0x3FFF), null);
    }

    public final w1 getDockedShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(W.INSTANCE.getDockedContainerShape(), o0, 6);
    }

    public final float getElevation-D9Ej5fM() {
        return SearchBarDefaults.c;
    }

    @kotlin.f
    public static void getElevation-D9Ej5fM$annotations() {
    }

    public final w1 getFullScreenShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(W.INSTANCE.getFullScreenContainerShape(), o0, 6);
    }

    public final float getInputFieldHeight-D9Ej5fM() {
        return SearchBarDefaults.d;
    }

    public final w1 getInputFieldShape(androidx.compose.runtime.o o0, int v) {
        return f2.getValue(V.INSTANCE.getContainerShape(), o0, 6);
    }

    public final float getShadowElevation-D9Ej5fM() {
        return SearchBarDefaults.b;
    }

    public final float getTonalElevation-D9Ej5fM() {
        return SearchBarDefaults.a;
    }

    public final p1 getWindowInsets(androidx.compose.runtime.o o0, int v) {
        return androidx.compose.foundation.layout.w1.getStatusBars(p1.Companion, o0, 6);
    }

    @kotlin.f
    public final TextFieldColors inputFieldColors--u-KgnY(long v, long v1, long v2, androidx.compose.foundation.text.selection.W w0, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, androidx.compose.runtime.o o0, int v11, int v12, int v13) {
        long v14 = (v13 & 1) == 0 ? v : I.getValue(V.INSTANCE.getInputTextColor(), o0, 6);
        long v15 = (v13 & 2) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledInputColor(), o0, 6), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v16 = (v13 & 4) == 0 ? v2 : I.getValue(v.INSTANCE.getCaretColor(), o0, 6);
        androidx.compose.foundation.text.selection.W w1 = (v13 & 8) == 0 ? w0 : ((androidx.compose.foundation.text.selection.W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v17 = (v13 & 16) == 0 ? v3 : I.getValue(V.INSTANCE.getLeadingIconColor(), o0, 6);
        long v18 = (v13 & 0x20) == 0 ? v4 : I.getValue(V.INSTANCE.getLeadingIconColor(), o0, 6);
        long v19 = (v13 & 0x40) == 0 ? v5 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledLeadingIconColor(), o0, 6), v.INSTANCE.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v20 = (v13 & 0x80) == 0 ? v6 : I.getValue(V.INSTANCE.getTrailingIconColor(), o0, 6);
        long v21 = (v13 & 0x100) == 0 ? v7 : I.getValue(V.INSTANCE.getTrailingIconColor(), o0, 6);
        long v22 = (v13 & 0x200) == 0 ? v8 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledTrailingIconColor(), o0, 6), v.INSTANCE.getDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v23 = (v13 & 0x400) == 0 ? v9 : I.getValue(V.INSTANCE.getSupportingTextColor(), o0, 6);
        return (v13 & 0x800) == 0 ? this.inputFieldColors-ITpI4ow(v14, v14, v15, v16, w1, v17, v18, v19, v20, v21, v22, v23, v23, v10, o0, v11 & 14 | v11 << 3 & 0x70 | v11 << 3 & 0x380 | v11 << 3 & 0x1C00 | v11 << 3 & 0xE000 | v11 << 3 & 0x70000 | v11 << 3 & 0x380000 | v11 << 3 & 0x1C00000 | v11 << 3 & 0xE000000 | v11 << 3 & 0x70000000, v11 >> 27 & 14 | v12 << 3 & 0x70 | v12 << 6 & 0x380 | v12 << 6 & 0x1C00 | v12 << 6 & 0xE000, 0) : this.inputFieldColors-ITpI4ow(v14, v14, v15, v16, w1, v17, v18, v19, v20, v21, v22, v23, v23, b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledInputColor(), o0, 6), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), o0, v11 & 14 | v11 << 3 & 0x70 | v11 << 3 & 0x380 | v11 << 3 & 0x1C00 | v11 << 3 & 0xE000 | v11 << 3 & 0x70000 | v11 << 3 & 0x380000 | v11 << 3 & 0x1C00000 | v11 << 3 & 0xE000000 | v11 << 3 & 0x70000000, v11 >> 27 & 14 | v12 << 3 & 0x70 | v12 << 6 & 0x380 | v12 << 6 & 0x1C00 | v12 << 6 & 0xE000, 0);
    }

    public final TextFieldColors inputFieldColors-ITpI4ow(long v, long v1, long v2, long v3, androidx.compose.foundation.text.selection.W w0, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, androidx.compose.runtime.o o0, int v13, int v14, int v15) {
        long v16 = (v15 & 1) == 0 ? v : I.getValue(V.INSTANCE.getInputTextColor(), o0, 6);
        long v17 = (v15 & 2) == 0 ? v1 : I.getValue(V.INSTANCE.getInputTextColor(), o0, 6);
        long v18 = (v15 & 4) == 0 ? v2 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledInputColor(), o0, 6), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v19 = (v15 & 8) == 0 ? v3 : I.getValue(v.INSTANCE.getCaretColor(), o0, 6);
        androidx.compose.foundation.text.selection.W w1 = (v15 & 16) == 0 ? w0 : ((androidx.compose.foundation.text.selection.W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v20 = (v15 & 0x20) == 0 ? v4 : I.getValue(V.INSTANCE.getLeadingIconColor(), o0, 6);
        long v21 = (v15 & 0x40) == 0 ? v5 : I.getValue(V.INSTANCE.getLeadingIconColor(), o0, 6);
        long v22 = (v15 & 0x80) == 0 ? v6 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledLeadingIconColor(), o0, 6), v.INSTANCE.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v23 = (v15 & 0x100) == 0 ? v7 : I.getValue(V.INSTANCE.getTrailingIconColor(), o0, 6);
        long v24 = (v15 & 0x200) == 0 ? v8 : I.getValue(V.INSTANCE.getTrailingIconColor(), o0, 6);
        long v25 = (v15 & 0x400) == 0 ? v9 : b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledTrailingIconColor(), o0, 6), v.INSTANCE.getDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v26 = (v15 & 0x800) == 0 ? v10 : I.getValue(V.INSTANCE.getSupportingTextColor(), o0, 6);
        long v27 = (v15 & 0x1000) == 0 ? v11 : I.getValue(V.INSTANCE.getSupportingTextColor(), o0, 6);
        if((v15 & 0x2000) != 0) {
            long v28 = b0.copy-wmQWz5c$default(I.getValue(v.INSTANCE.getDisabledInputColor(), o0, 6), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
            return TextFieldDefaults.INSTANCE.colors-0hiis_0(v16, v17, v18, 0L, 0L, 0L, 0L, 0L, v19, 0L, w1, 0L, 0L, 0L, 0L, v20, v21, v22, 0L, v23, v24, v25, 0L, 0L, 0L, 0L, 0L, v26, v27, v28, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, o0, v13 & 0x3FE | v13 << 15 & 0xE000000, v13 >> 12 & 14 | 0x70000 & v13 | 0x380000 & v13 | v13 & 0x1C00000 | v13 << 3 & 0x70000000, v13 >> 27 & 14 | v14 << 3 & 0x70 | v14 << 18 & 0x1C00000 | v14 << 18 & 0xE000000 | v14 << 18 & 0x70000000, 0, 0xC00, 1204058872, 0xFFF);
        }
        return TextFieldDefaults.INSTANCE.colors-0hiis_0(v16, v17, v18, 0L, 0L, 0L, 0L, 0L, v19, 0L, w1, 0L, 0L, 0L, 0L, v20, v21, v22, 0L, v23, v24, v25, 0L, 0L, 0L, 0L, 0L, v26, v27, v12, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, o0, v13 & 0x3FE | v13 << 15 & 0xE000000, v13 >> 12 & 14 | 0x70000 & v13 | 0x380000 & v13 | v13 & 0x1C00000 | v13 << 3 & 0x70000000, v13 >> 27 & 14 | v14 << 3 & 0x70 | v14 << 18 & 0x1C00000 | v14 << 18 & 0xE000000 | v14 << 18 & 0x70000000, 0, 0xC00, 1204058872, 0xFFF);
    }
}

