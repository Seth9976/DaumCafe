package androidx.compose.foundation.text;

import U7.l;
import U7.p;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.text.input.d;
import androidx.compose.foundation.text.input.f;
import androidx.compose.foundation.text.input.g;
import androidx.compose.foundation.text.input.n;
import androidx.compose.foundation.text.input.u;
import androidx.compose.foundation.text.input.x;
import androidx.compose.foundation.text.input.y;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class BasicSecureTextFieldKt {
    public static final void BasicSecureTextField-Jb9bMDk(u u0, w w0, boolean z, d d0, k0 k00, D d1, g g0, p p0, o o0, P p1, n n0, int v, char c, androidx.compose.runtime.o o1, int v1, int v2, int v3) {
        int v10;
        int v9;
        n n1;
        P p3;
        o o3;
        p p2;
        g g1;
        D d3;
        k0 k01;
        d d2;
        boolean z1;
        w w1;
        P p5;
        int v11;
        int v8;
        int v7;
        int v6;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1399310985);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o2).changed(u0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        int v5 = 0x100;
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(d0) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(k00) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o2).changed(d1) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(g0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o2).changed(p1) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v6 = (v2 & 6) == 0 ? v2 | (((v2 & 8) == 0 ? ((s)o2).changed(n0) : ((s)o2).changedInstance(n0)) ? 4 : 2) : v2;
        }
        else {
            v6 = v2 | 6;
        }
        if((v3 & 0x800) == 0) {
            if((v2 & 0x30) == 0) {
                v7 = v3 & 0x800;
                v6 |= (((s)o2).changed(v) ? 0x20 : 16);
            }
            else {
                v7 = v3 & 0x800;
            }
            v8 = v6;
        }
        else {
            v7 = v3 & 0x800;
            v8 = v6 | 0x30;
        }
        if((v3 & 0x1000) != 0) {
            v8 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            if(!((s)o2).changed(c)) {
                v5 = 0x80;
            }
            v8 |= v5;
        }
        if((306783379 & v4) != 306783378 || (v8 & 0x93) != 0x92 || !((s)o2).getSkipping()) {
            w w2 = (v3 & 2) == 0 ? w0 : w.Companion;
            boolean z2 = (v3 & 4) == 0 ? z : true;
            d2 = (v3 & 8) == 0 ? d0 : null;
            k0 k02 = (v3 & 16) == 0 ? k00 : k0.Companion.getDefault();
            D d4 = (v3 & 0x20) == 0 ? d1 : D.Companion.getSecureTextField$foundation_release();
            g g2 = (v3 & 0x40) == 0 ? g0 : null;
            p p4 = (v3 & 0x80) == 0 ? p0 : null;
            o o4 = (v3 & 0x100) == 0 ? o0 : null;
            if((v3 & 0x200) == 0) {
                v11 = v3 & 0x1000;
                p5 = p1;
            }
            else {
                v11 = v3 & 0x1000;
                p5 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
            }
            n n2 = (v3 & 0x400) == 0 ? n0 : null;
            int v12 = v7 == 0 ? v : y.Companion.getRevealLastTyped-vTwcZD0();
            int v13 = v11 == 0 ? c : 0x2022;
            a2 a20 = N1.rememberUpdatedState(Character.valueOf(((char)v13)), o2, v8 >> 6 & 14);
            Object object0 = ((s)o2).rememberedValue();
            androidx.compose.runtime.n n3 = androidx.compose.runtime.o.Companion;
            if(object0 == n3.getEmpty()) {
                object0 = new SecureTextFieldController(a20);
                ((s)o2).updateRememberedValue(object0);
            }
            boolean z3 = ((s)o2).changedInstance(((SecureTextFieldController)object0));
            Object object1 = ((s)o2).rememberedValue();
            if(z3 || object1 == n3.getEmpty()) {
                object1 = new p(((SecureTextFieldController)object0), null) {
                    final SecureTextFieldController $secureTextFieldController;
                    int label;

                    {
                        this.$secureTextFieldController = secureTextFieldController0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.1.1(this.$secureTextFieldController, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$secureTextFieldController.observeHideEvents(this) == object1 ? object1 : L.INSTANCE;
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
                ((s)o2).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(((SecureTextFieldController)object0), ((p)object1), ((s)o2), 0);
            x x0 = y.Companion;
            boolean z4 = y.equals-impl0(v12, x0.getRevealLastTyped-vTwcZD0());
            Boolean boolean0 = Boolean.valueOf(z4);
            boolean z5 = ((s)o2).changed(z4);
            boolean z6 = ((s)o2).changedInstance(((SecureTextFieldController)object0));
            Object object2 = ((s)o2).rememberedValue();
            if((z5 | z6) != 0 || object2 == n3.getEmpty()) {
                object2 = new p(z4, ((SecureTextFieldController)object0), null) {
                    final boolean $revealLastTypedEnabled;
                    final SecureTextFieldController $secureTextFieldController;
                    int label;

                    {
                        this.$revealLastTypedEnabled = z;
                        this.$secureTextFieldController = secureTextFieldController0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.2.1(this.$revealLastTypedEnabled, this.$secureTextFieldController, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(!this.$revealLastTypedEnabled) {
                            this.$secureTextFieldController.getPasswordInputTransformation().hide();
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o2).updateRememberedValue(object2);
            }
            boolean z7 = false;
            EffectsKt.LaunchedEffect(boolean0, ((p)object2), ((s)o2), 0);
            if((v8 & 0x70) == 0x20) {
                z7 = true;
            }
            Object object3 = ((s)o2).rememberedValue();
            if(z7 || object3 == n3.getEmpty()) {
                if(y.equals-impl0(v12, x0.getRevealLastTyped-vTwcZD0())) {
                    object3 = ((SecureTextFieldController)object0).getCodepointTransformation();
                }
                else if(y.equals-impl0(v12, x0.getHidden-vTwcZD0())) {
                    object3 = new androidx.compose.foundation.text.a(a20, 0);
                }
                else {
                    object3 = null;
                }
                ((s)o2).updateRememberedValue(object3);
            }
            w w3 = q.semantics(w2, true, androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.INSTANCE);
            w w4 = z4 ? ((SecureTextFieldController)object0).getFocusChangeModifier() : w.Companion;
            BasicSecureTextFieldKt.a(b.rememberComposableLambda(2023988909, true, new p(u0, w3.then(w4), z2, z4, d2, ((SecureTextFieldController)object0), k02, d4, g2, p4, o4, p5, ((androidx.compose.foundation.text.input.internal.p)object3), n2) {
                final androidx.compose.foundation.text.input.internal.p $codepointTransformation;
                final P $cursorBrush;
                final n $decorator;
                final boolean $enabled;
                final d $inputTransformation;
                final o $interactionSource;
                final D $keyboardOptions;
                final g $onKeyboardAction;
                final p $onTextLayout;
                final boolean $revealLastTypedEnabled;
                final SecureTextFieldController $secureTextFieldController;
                final w $secureTextFieldModifier;
                final u $state;
                final k0 $textStyle;

                {
                    this.$state = u0;
                    this.$secureTextFieldModifier = w0;
                    this.$enabled = z;
                    this.$revealLastTypedEnabled = z1;
                    this.$inputTransformation = d0;
                    this.$secureTextFieldController = secureTextFieldController0;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d1;
                    this.$onTextLayout = p0;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p1;
                    this.$codepointTransformation = p2;
                    this.$decorator = n0;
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
                    d d0 = this.$revealLastTypedEnabled ? BasicSecureTextFieldKt.access$then(this.$inputTransformation, this.$secureTextFieldController.getPasswordInputTransformation()) : this.$inputTransformation;
                    BasicTextFieldKt.BasicTextField(this.$state, this.$secureTextFieldModifier, this.$enabled, false, d0, this.$textStyle, this.$keyboardOptions, null, androidx.compose.foundation.text.input.q.INSTANCE, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$codepointTransformation, null, this.$decorator, null, true, o0, 0x6000C00, 0x180000, 0xA000);
                }
            }, ((s)o2), 54), ((s)o2), 6);
            n1 = n2;
            k01 = k02;
            d3 = d4;
            z1 = z2;
            v9 = v12;
            p2 = p4;
            v10 = v13;
            p3 = p5;
            o3 = o4;
            g1 = g2;
            w1 = w2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            d2 = d0;
            k01 = k00;
            d3 = d1;
            g1 = g0;
            p2 = p0;
            o3 = o0;
            p3 = p1;
            n1 = n0;
            v9 = v;
            v10 = c;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, w1, z1, d2, k01, d3, g1, p2, o3, p3, n1, v9, ((char)v10), v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final n $decorator;
                final boolean $enabled;
                final d $inputTransformation;
                final o $interactionSource;
                final D $keyboardOptions;
                final w $modifier;
                final g $onKeyboardAction;
                final p $onTextLayout;
                final u $state;
                final char $textObfuscationCharacter;
                final int $textObfuscationMode;
                final k0 $textStyle;

                {
                    this.$state = u0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$inputTransformation = d0;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d1;
                    this.$onTextLayout = p0;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p1;
                    this.$decorator = n0;
                    this.$textObfuscationMode = v;
                    this.$textObfuscationCharacter = c;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicSecureTextFieldKt.BasicSecureTextField-Jb9bMDk(this.$state, this.$modifier, this.$enabled, this.$inputTransformation, this.$textStyle, this.$keyboardOptions, null, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$decorator, this.$textObfuscationMode, this.$textObfuscationCharacter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.INSTANCE = new androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1();
            }

            public androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.password(w0);
                SemanticsPropertiesKt.copyText$default(w0, null, androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1.INSTANCE, 1, null);
                SemanticsPropertiesKt.cutText$default(w0, null, androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2.INSTANCE, 1, null);

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1 extends Lambda implements U7.a {
                    public static final androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1 INSTANCE;

                    static {
                        androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1.INSTANCE = new androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1();
                    }

                    public androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.1() {
                        super(0);
                    }

                    public final Boolean invoke() {
                        return false;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }


                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2 extends Lambda implements U7.a {
                    public static final androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2 INSTANCE;

                    static {
                        androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2.INSTANCE = new androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2();
                    }

                    public androidx.compose.foundation.text.BasicSecureTextFieldKt.BasicSecureTextField.secureTextFieldModifier.1.2() {
                        super(0);
                    }

                    public final Boolean invoke() {
                        return false;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }

            }
        }

    }

    public static final void a(p p0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(-1085555050);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            s1 s10 = (s1)((s)o1).consume(CompositionLocalsKt.getLocalTextToolbar());
            boolean z = ((s)o1).changed(s10);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new androidx.compose.foundation.text.b(s10);
                ((s)o1).updateRememberedValue(object0);
            }
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalTextToolbar().provides(((androidx.compose.foundation.text.b)object0)), b.rememberComposableLambda(0xA9A4C356, true, new BasicSecureTextFieldKt.DisableCutCopy.1(p0), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BasicSecureTextFieldKt.DisableCutCopy.2(p0, v));
        }
    }

    public static final void access$DisableCutCopy(p p0, androidx.compose.runtime.o o0, int v) {
        BasicSecureTextFieldKt.a(p0, o0, v);
    }

    public static final d access$then(d d0, d d1) {
        if(d0 == null) {
            return d1;
        }
        return d1 == null ? d0 : f.then(d0, d1);
    }
}

