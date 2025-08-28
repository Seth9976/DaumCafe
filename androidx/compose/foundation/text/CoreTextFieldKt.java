package androidx.compose.foundation.text;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.b;
import androidx.compose.foundation.relocation.c;
import androidx.compose.foundation.text.input.internal.V;
import androidx.compose.foundation.text.input.internal.W;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.foundation.text.selection.x;
import androidx.compose.foundation.text.selection.y;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.u;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.R1;
import androidx.compose.ui.platform.T1;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.f;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.input.v;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.h;

public abstract class CoreTextFieldKt {
    public static final void CoreTextField(Y y0, l l0, w w0, k0 k00, androidx.compose.ui.text.input.k0 k01, l l1, o o0, P p0, boolean z, int v, int v1, v v2, B b0, boolean z1, boolean z2, q q0, androidx.compose.runtime.o o1, int v3, int v4, int v5) {
        q q1;
        boolean z5;
        boolean z4;
        B b1;
        v v17;
        int v16;
        int v15;
        boolean z3;
        P p1;
        o o3;
        l l2;
        androidx.compose.ui.text.input.k0 k03;
        k0 k02;
        w w1;
        int v33;
        int v32;
        w w6;
        int v31;
        int v30;
        int v29;
        v v28;
        o o5;
        R1 r12;
        int v21;
        int v20;
        q q2;
        boolean z8;
        boolean z7;
        B b2;
        v v19;
        int v18;
        boolean z6;
        P p2;
        o o4;
        l l3;
        androidx.compose.ui.text.input.k0 k05;
        k0 k04;
        w w2;
        v v24;
        P p3;
        int v22;
        int v14;
        int v13;
        int v12;
        int v10;
        int v6;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-958708118);
        if((v5 & 1) == 0) {
            v6 = (v3 & 6) == 0 ? (((s)o2).changed(y0) ? 4 : 2) | v3 : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v6 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v6 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v6 |= (((s)o2).changed(k00) ? 0x800 : 0x400);
        }
        int v8 = 0x2000;
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v6 |= (((s)o2).changed(k01) ? 0x4000 : 0x2000);
        }
        int v9 = 0x10000;
        if((v5 & 0x20) != 0) {
            v6 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v6 |= (((s)o2).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v6 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v6 |= (((s)o2).changed(p0) ? 0x800000 : 0x400000);
        }
        if((v5 & 0x100) != 0) {
            v6 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v6 |= (((s)o2).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v6 |= (((s)o2).changed(v) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 0x400) == 0) {
            v10 = (v4 & 6) == 0 ? v4 | (((s)o2).changed(v1) ? 4 : 2) : v4;
        }
        else {
            v10 = v4 | 6;
        }
        if((v4 & 0x30) == 0) {
            v10 |= ((v5 & 0x800) != 0 || !((s)o2).changed(v2) ? 16 : 0x20);
        }
        int v11 = v10;
        if((v5 & 0x1000) != 0) {
            v11 |= 0x180;
            v12 = v5 & 0x1000;
        }
        else if((v4 & 0x180) == 0) {
            v12 = v5 & 0x1000;
            v11 |= (((s)o2).changed(b0) ? 0x100 : 0x80);
        }
        else {
            v12 = v5 & 0x1000;
        }
        if((v5 & 0x2000) != 0) {
            v11 |= 0xC00;
            v13 = v5 & 0x2000;
        }
        else if((v4 & 0xC00) == 0) {
            v13 = v5 & 0x2000;
            if(((s)o2).changed(z1)) {
                v7 = 0x800;
            }
            v11 |= v7;
        }
        else {
            v13 = v5 & 0x2000;
        }
        if((v5 & 0x4000) != 0) {
            v11 |= 0x6000;
            v14 = v5 & 0x4000;
        }
        else if((v4 & 0x6000) == 0) {
            v14 = v5 & 0x4000;
            if(((s)o2).changed(z2)) {
                v8 = 0x4000;
            }
            v11 |= v8;
        }
        else {
            v14 = v5 & 0x4000;
        }
        if((0x8000 & v5) != 0) {
            v11 |= 0x30000;
        }
        else if((v4 & 0x30000) == 0) {
            if(((s)o2).changedInstance(q0)) {
                v9 = 0x20000;
            }
            v11 |= v9;
        }
        if((306783379 & v6) != 306783378 || (74899 & v11) != 74898 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v5 & 4) == 0 ? w0 : w.Companion;
                k0 k06 = (v5 & 8) == 0 ? k00 : k0.Companion.getDefault();
                androidx.compose.ui.text.input.k0 k07 = (v5 & 16) == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
                l l4 = (v5 & 0x20) == 0 ? l1 : androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1.INSTANCE;
                if((v5 & 0x80) == 0) {
                    v22 = 0x8000 & v5;
                    p3 = p0;
                }
                else {
                    v22 = 0x8000 & v5;
                    p3 = new x1(b0.Companion.getUnspecified-0d7_KjU(), null);
                }
                boolean z9 = (v5 & 0x100) == 0 ? z : true;
                int v23 = (v5 & 0x400) == 0 ? v1 : 1;
                if((v5 & 0x800) == 0) {
                    v24 = v2;
                }
                else {
                    v24 = v.Companion.getDefault();
                    v11 &= 0xFFFFFF8F;
                }
                B b3 = v12 == 0 ? b0 : B.Companion.getDefault();
                boolean z10 = v13 == 0 ? z1 : true;
                boolean z11 = v14 == 0 ? z2 : false;
                if(v22 == 0) {
                    q2 = q0;
                    p2 = p3;
                    z6 = z9;
                    l3 = l4;
                    v18 = v23;
                    k04 = k06;
                    v20 = v11;
                    v19 = v24;
                    b2 = b3;
                    z7 = z10;
                    z8 = z11;
                }
                else {
                    p2 = p3;
                    z6 = z9;
                    l3 = l4;
                    v18 = v23;
                    k04 = k06;
                    v20 = v11;
                    v19 = v24;
                    b2 = b3;
                    z7 = z10;
                    z8 = z11;
                    q2 = i.INSTANCE.getLambda-1$foundation_release();
                }
                o4 = (v5 & 0x40) == 0 ? o0 : null;
                w2 = w3;
                v21 = (v5 & 0x200) == 0 ? v : 0x7FFFFFFF;
                k05 = k07;
            }
            else {
                s0.skipToGroupEnd();
                if((v5 & 0x800) != 0) {
                    v11 &= 0xFFFFFF8F;
                }
                w2 = w0;
                k04 = k00;
                k05 = k01;
                l3 = l1;
                o4 = o0;
                p2 = p0;
                z6 = z;
                v18 = v1;
                v19 = v2;
                b2 = b0;
                z7 = z1;
                z8 = z2;
                q2 = q0;
                v20 = v11;
                v21 = v;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new FocusRequester();
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = W.createLegacyPlatformTextInputServiceAdapter();
                s0.updateRememberedValue(object1);
            }
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new a0(((V)object1));
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.consume(CompositionLocalsKt.getLocalDensity());
            androidx.compose.ui.text.font.s s1 = (androidx.compose.ui.text.font.s)s0.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
            long v25 = ((androidx.compose.foundation.text.selection.W)s0.consume(X.getLocalTextSelectionColors())).getBackgroundColor-0d7_KjU();
            m m0 = (m)s0.consume(CompositionLocalsKt.getLocalFocusManager());
            R1 r10 = (R1)s0.consume(CompositionLocalsKt.getLocalWindowInfo());
            r1 r11 = (r1)s0.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
            Orientation orientation0 = v21 != 1 || z6 || !v19.getSingleLine() ? Orientation.Vertical : Orientation.Horizontal;
            Object[] arr_object = {orientation0};
            androidx.compose.runtime.saveable.i i0 = androidx.compose.foundation.text.a0.Companion.getSaver();
            boolean z12 = s0.changed(orientation0);
            Object object4 = s0.rememberedValue();
            if(z12) {
                r12 = r10;
                object4 = new a(orientation0) {
                    final Orientation $orientation;

                    {
                        this.$orientation = orientation0;
                        super(0);
                    }

                    public final androidx.compose.foundation.text.a0 invoke() {
                        return new androidx.compose.foundation.text.a0(this.$orientation, 0.0f, 2, null);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object4);
            }
            else {
                r12 = r10;
                if(object4 == n0.getEmpty()) {
                    object4 = new a(orientation0) {
                        final Orientation $orientation;

                        {
                            this.$orientation = orientation0;
                            super(0);
                        }

                        public final androidx.compose.foundation.text.a0 invoke() {
                            return new androidx.compose.foundation.text.a0(this.$orientation, 0.0f, 2, null);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    s0.updateRememberedValue(object4);
                }
            }
            Object object5 = RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((a)object4), s0, 0, 4);
            Object object6 = s0.rememberedValue();
            if((((v6 & 0xE000) == 0x4000 ? 1 : 0) | ((v6 & 14) == 4 ? 1 : 0)) != 0 || object6 == n0.getEmpty()) {
                i0 i00 = t0.filterWithValidation(k05, y0.getAnnotatedString());
                h0 h00 = y0.getComposition-MzsxiRA();
                if(h00 == null) {
                    o5 = o4;
                    object6 = i00;
                }
                else {
                    o5 = o4;
                    object6 = Q.Companion.applyCompositionDecoration-72CqOWE(h00.unbox-impl(), i00);
                    if(object6 == null) {
                        object6 = i00;
                    }
                }
                s0.updateRememberedValue(object6);
            }
            else {
                o5 = o4;
            }
            androidx.compose.ui.text.i i1 = ((i0)object6).getText();
            M m1 = ((i0)object6).getOffsetMapping();
            b1 b10 = k.getCurrentRecomposeScope(s0, 0);
            boolean z13 = s0.changed(r11);
            Object object7 = s0.rememberedValue();
            if(z13 || object7 == n0.getEmpty()) {
                object7 = new LegacyTextFieldState(new N(i1, k04, 0, 0, z6, 0, ((e)object3), s1, null, 300, null), b10, r11);
                s0.updateRememberedValue(object7);
            }
            LegacyTextFieldState legacyTextFieldState0 = (LegacyTextFieldState)object7;
            legacyTextFieldState0.update-fnh65Uc(y0.getAnnotatedString(), i1, k04, z6, ((e)object3), s1, l0, b2, m0, v25);
            legacyTextFieldState0.getProcessor().reset(y0, legacyTextFieldState0.getInputSession());
            Object object8 = s0.rememberedValue();
            if(object8 == n0.getEmpty()) {
                object8 = new p0(0, 1, null);
                s0.updateRememberedValue(object8);
            }
            p0.snapshotIfNeeded$default(((p0)object8), y0, 0L, 2, null);
            Object object9 = s0.rememberedValue();
            if(object9 == n0.getEmpty()) {
                object9 = new TextFieldSelectionManager(((p0)object8));
                s0.updateRememberedValue(object9);
            }
            TextFieldSelectionManager textFieldSelectionManager0 = (TextFieldSelectionManager)object9;
            textFieldSelectionManager0.setOffsetMapping$foundation_release(m1);
            textFieldSelectionManager0.setVisualTransformation$foundation_release(k05);
            textFieldSelectionManager0.setOnValueChange$foundation_release(legacyTextFieldState0.getOnValueChange());
            textFieldSelectionManager0.setState$foundation_release(legacyTextFieldState0);
            textFieldSelectionManager0.setValue$foundation_release(y0);
            textFieldSelectionManager0.setClipboardManager$foundation_release(((x0)s0.consume(CompositionLocalsKt.getLocalClipboardManager())));
            textFieldSelectionManager0.setTextToolbar(((s1)s0.consume(CompositionLocalsKt.getLocalTextToolbar())));
            textFieldSelectionManager0.setHapticFeedBack(((R.a)s0.consume(CompositionLocalsKt.getLocalHapticFeedback())));
            textFieldSelectionManager0.setFocusRequester(((FocusRequester)object0));
            textFieldSelectionManager0.setEditable(!z8);
            textFieldSelectionManager0.setEnabled(z7);
            Object object10 = s0.rememberedValue();
            if(object10 == n0.getEmpty()) {
                object10 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            kotlinx.coroutines.V v26 = ((I)object10).getCoroutineScope();
            Object object11 = s0.rememberedValue();
            if(object11 == n0.getEmpty()) {
                object11 = c.BringIntoViewRequester();
                s0.updateRememberedValue(object11);
            }
            w w4 = w.Companion;
            boolean z14 = s0.changedInstance(legacyTextFieldState0);
            boolean z15 = s0.changedInstance(((a0)object2));
            int v27 = v20 & 0x70 ^ 0x30;
            if(v27 > 0x20) {
                v28 = v19;
                if(s0.changed(v28)) {
                    v29 = v20;
                    v30 = v20 & 0xE000;
                    v31 = 1;
                }
                else {
                    v30 = v20 & 0xE000;
                    v29 = v20;
                    v31 = (v20 & 0x30) == 0x20 ? 1 : 0;
                }
            }
            else {
                v28 = v19;
                v30 = v20 & 0xE000;
                v29 = v20;
                v31 = (v20 & 0x30) == 0x20 ? 1 : 0;
            }
            boolean z16 = s0.changedInstance(m1);
            boolean z17 = s0.changedInstance(v26);
            boolean z18 = s0.changedInstance(((b)object11));
            boolean z19 = s0.changedInstance(textFieldSelectionManager0);
            Object object12 = s0.rememberedValue();
            if((v31 | (((v20 & 0xE000) == 0x4000 ? 1 : 0) | (z14 | (v20 & 0x1C00) == 0x800) | z15 | ((v6 & 14) == 4 ? 1 : 0)) | z16 | z17 | z18 | z19) != 0 || object12 == n0.getEmpty()) {
                object12 = new l(legacyTextFieldState0, z7, z8, ((a0)object2), y0, v28, m1, textFieldSelectionManager0, v26, ((b)object11)) {
                    final b $bringIntoViewRequester;
                    final kotlinx.coroutines.V $coroutineScope;
                    final boolean $enabled;
                    final v $imeOptions;
                    final TextFieldSelectionManager $manager;
                    final M $offsetMapping;
                    final boolean $readOnly;
                    final LegacyTextFieldState $state;
                    final a0 $textInputService;
                    final Y $value;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$enabled = z;
                        this.$readOnly = z1;
                        this.$textInputService = a00;
                        this.$value = y0;
                        this.$imeOptions = v0;
                        this.$offsetMapping = m0;
                        this.$manager = textFieldSelectionManager0;
                        this.$coroutineScope = v1;
                        this.$bringIntoViewRequester = b0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((D)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(D d0) {
                        if(this.$state.getHasFocus() == d0.isFocused()) {
                            return;
                        }
                        boolean z = d0.isFocused();
                        this.$state.setHasFocus(z);
                        if(!this.$state.getHasFocus() || !this.$enabled || this.$readOnly) {
                            CoreTextFieldKt.access$endInputSession(this.$state);
                        }
                        else {
                            CoreTextFieldKt.access$startInputSession(this.$textInputService, this.$state, this.$value, this.$imeOptions, this.$offsetMapping);
                        }
                        if(d0.isFocused()) {
                            d0 d00 = this.$state.getLayoutResult();
                            if(d00 != null) {
                                androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.focusModifier.1.1.1.1 coreTextFieldKt$CoreTextField$focusModifier$1$1$1$10 = new p(this.$value, this.$state, d00, this.$offsetMapping, null) {
                                    final b $bringIntoViewRequester;
                                    final d0 $layoutResult;
                                    final M $offsetMapping;
                                    final LegacyTextFieldState $state;
                                    final Y $value;
                                    int label;

                                    {
                                        this.$bringIntoViewRequester = b0;
                                        this.$value = y0;
                                        this.$state = legacyTextFieldState0;
                                        this.$layoutResult = d00;
                                        this.$offsetMapping = m0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.focusModifier.1.1.1.1(this.$bringIntoViewRequester, this.$value, this.$state, this.$layoutResult, this.$offsetMapping, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                                    }

                                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                                        return ((androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.focusModifier.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                return CoreTextFieldKt.bringSelectionEndIntoView(this.$bringIntoViewRequester, this.$value, this.$state.getTextDelegate(), this.$layoutResult.getValue(), this.$offsetMapping, this) == object1 ? object1 : L.INSTANCE;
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
                                kotlinx.coroutines.l.launch$default(this.$coroutineScope, null, null, coreTextFieldKt$CoreTextField$focusModifier$1$1$1$10, 3, null);
                            }
                        }
                        if(!d0.isFocused()) {
                            TextFieldSelectionManager.deselect-_kEHs6E$foundation_release$default(this.$manager, null, 1, null);
                        }
                    }
                };
                s0.updateRememberedValue(object12);
            }
            w w5 = T.textFieldFocusModifier(w4, z7, ((FocusRequester)object0), o5, ((l)object12));
            a2 a20 = N1.rememberUpdatedState(Boolean.valueOf(z7 && !z8), s0, 0);
            L l5 = L.INSTANCE;
            boolean z20 = s0.changed(a20);
            boolean z21 = s0.changedInstance(legacyTextFieldState0);
            boolean z22 = s0.changedInstance(((a0)object2));
            boolean z23 = s0.changedInstance(textFieldSelectionManager0);
            if(v27 <= 0x20 || !s0.changed(v28)) {
                w6 = w5;
                v32 = (v29 & 0x30) == 0x20 ? 1 : 0;
            }
            else {
                w6 = w5;
                v32 = 1;
            }
            Object object13 = s0.rememberedValue();
            if((z20 | z21 | z22 | z23 | v32) != 0 || object13 == n0.getEmpty()) {
                object13 = new p(legacyTextFieldState0, a20, ((a0)object2), textFieldSelectionManager0, v28, null) {
                    final v $imeOptions;
                    final TextFieldSelectionManager $manager;
                    final LegacyTextFieldState $state;
                    final a0 $textInputService;
                    final a2 $writeable$delegate;
                    int label;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$writeable$delegate = a20;
                        this.$textInputService = a00;
                        this.$manager = textFieldSelectionManager0;
                        this.$imeOptions = v0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.2.1(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                    }

                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                        return ((androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                try {
                                    h h0 = N1.snapshotFlow(new a() {
                                        final a2 $writeable$delegate;

                                        {
                                            this.$writeable$delegate = a20;
                                            super(0);
                                        }

                                        public final Boolean invoke() {
                                            return Boolean.valueOf(CoreTextFieldKt.access$CoreTextField$lambda$11(this.$writeable$delegate));
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    });
                                    j j0 = new j(this.$state, this.$textInputService, this.$manager, this.$imeOptions);
                                    this.label = 1;
                                    if(h0.collect(j0, this) == object1) {
                                        return object1;
                                    label_9:
                                        r.throwOnFailure(object0);
                                    }
                                    break;
                                }
                                catch(Throwable throwable0) {
                                    CoreTextFieldKt.access$endInputSession(this.$state);
                                    throw throwable0;
                                }
                            }
                            case 1: {
                                goto label_9;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        CoreTextFieldKt.access$endInputSession(this.$state);
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object13);
            }
            EffectsKt.LaunchedEffect(l5, ((p)object13), s0, 6);
            boolean z24 = s0.changedInstance(legacyTextFieldState0);
            Object object14 = s0.rememberedValue();
            if(z24 || object14 == n0.getEmpty()) {
                object14 = new l(legacyTextFieldState0) {
                    final LegacyTextFieldState $state;

                    {
                        this.$state = legacyTextFieldState0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        this.$state.setInTouchMode(z);
                    }
                };
                s0.updateRememberedValue(object14);
            }
            w w7 = SelectionGesturesKt.updateSelectionTouchMode(w4, ((l)object14));
            boolean z25 = s0.changedInstance(legacyTextFieldState0);
            boolean z26 = s0.changedInstance(m1);
            boolean z27 = s0.changedInstance(textFieldSelectionManager0);
            Object object15 = s0.rememberedValue();
            if((z25 | v30 == 0x4000 | ((v20 & 0x1C00) == 0x800 ? 1 : 0) | z26 | z27) != 0 || object15 == n0.getEmpty()) {
                object15 = new l(legacyTextFieldState0, ((FocusRequester)object0), z8, z7, textFieldSelectionManager0, m1) {
                    final boolean $enabled;
                    final FocusRequester $focusRequester;
                    final TextFieldSelectionManager $manager;
                    final M $offsetMapping;
                    final boolean $readOnly;
                    final LegacyTextFieldState $state;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$focusRequester = focusRequester0;
                        this.$readOnly = z;
                        this.$enabled = z1;
                        this.$manager = textFieldSelectionManager0;
                        this.$offsetMapping = m0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-k-4lQ0M(long v) {
                        CoreTextFieldKt.access$tapToFocus(this.$state, this.$focusRequester, !this.$readOnly);
                        if(this.$state.getHasFocus() && this.$enabled) {
                            if(this.$state.getHandleState() == HandleState.Selection) {
                                O.i i0 = O.i.box-impl(v);
                                this.$manager.deselect-_kEHs6E$foundation_release(i0);
                            }
                            else {
                                d0 d00 = this.$state.getLayoutResult();
                                if(d00 != null) {
                                    LegacyTextFieldState legacyTextFieldState0 = this.$state;
                                    Q.Companion.setCursorOffset-ULxng0E$foundation_release(v, d00, legacyTextFieldState0.getProcessor(), this.$offsetMapping, legacyTextFieldState0.getOnValueChange());
                                    if(legacyTextFieldState0.getTextDelegate().getText().length() > 0) {
                                        legacyTextFieldState0.setHandleState(HandleState.Cursor);
                                    }
                                }
                            }
                        }
                    }
                };
                s0.updateRememberedValue(object15);
            }
            w w8 = u.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(w7, o5, z7, ((l)object15)), textFieldSelectionManager0.getMouseSelectionObserver$foundation_release(), textFieldSelectionManager0.getTouchSelectionObserver$foundation_release()), j0.getTextPointerIcon(), false, 2, null);
            boolean z28 = s0.changedInstance(legacyTextFieldState0);
            boolean z29 = s0.changedInstance(m1);
            Object object16 = s0.rememberedValue();
            if((z28 | (v6 & 14) == 4 | z29) != 0 || object16 == n0.getEmpty()) {
                v33 = v30;
                object16 = new l(legacyTextFieldState0, y0, m1) {
                    final M $offsetMapping;
                    final LegacyTextFieldState $state;
                    final Y $value;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$value = y0;
                        this.$offsetMapping = m0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        d0 d00 = this.$state.getLayoutResult();
                        if(d00 != null) {
                            androidx.compose.ui.graphics.T t0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getCanvas();
                            long v = this.$state.getSelectionPreviewHighlightRange-d9O1mEE();
                            long v1 = this.$state.getDeletionPreviewHighlightRange-d9O1mEE();
                            Q0 q00 = this.$state.getHighlightPaint();
                            long v2 = this.$state.getSelectionBackgroundColor-0d7_KjU();
                            Q.Companion.draw-Q1vqE60$foundation_release(t0, this.$value, v, v1, this.$offsetMapping, d00.getValue(), q00, v2);
                        }
                    }
                };
                s0.updateRememberedValue(object16);
            }
            else {
                v33 = v30;
            }
            w w9 = androidx.compose.ui.draw.i.drawBehind(w4, ((l)object16));
            boolean z30 = s0.changedInstance(legacyTextFieldState0);
            boolean z31 = s0.changed(r12);
            boolean z32 = s0.changedInstance(textFieldSelectionManager0);
            boolean z33 = s0.changedInstance(m1);
            Object object17 = s0.rememberedValue();
            if(((v20 & 0x1C00) == 0x800 | z30 | z31 | z32 | ((v6 & 14) == 4 ? 1 : 0) | z33) != 0 || object17 == n0.getEmpty()) {
                object17 = new l(legacyTextFieldState0, z7, r12, textFieldSelectionManager0, y0, m1) {
                    final boolean $enabled;
                    final TextFieldSelectionManager $manager;
                    final M $offsetMapping;
                    final LegacyTextFieldState $state;
                    final Y $value;
                    final R1 $windowInfo;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$enabled = z;
                        this.$windowInfo = r10;
                        this.$manager = textFieldSelectionManager0;
                        this.$value = y0;
                        this.$offsetMapping = m0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.layout.N)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.layout.N n0) {
                        this.$state.setLayoutCoordinates(n0);
                        d0 d00 = this.$state.getLayoutResult();
                        if(d00 != null) {
                            d00.setInnerTextFieldCoordinates(n0);
                        }
                        if(this.$enabled) {
                            if(this.$state.getHandleState() == HandleState.Selection) {
                                if(!this.$state.getShowFloatingToolbar() || !((T1)this.$windowInfo).isWindowFocused()) {
                                    this.$manager.hideSelectionToolbar$foundation_release();
                                }
                                else {
                                    this.$manager.showSelectionToolbar$foundation_release();
                                }
                                boolean z = TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this.$manager, true);
                                this.$state.setShowSelectionHandleStart(z);
                                boolean z1 = TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this.$manager, false);
                                this.$state.setShowSelectionHandleEnd(z1);
                                this.$state.setShowCursorHandle(h0.getCollapsed-impl(this.$value.getSelection-d9O1mEE()));
                            }
                            else if(this.$state.getHandleState() == HandleState.Cursor) {
                                boolean z2 = TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this.$manager, true);
                                this.$state.setShowCursorHandle(z2);
                            }
                            CoreTextFieldKt.access$notifyFocusedRect(this.$state, this.$value, this.$offsetMapping);
                            d0 d01 = this.$state.getLayoutResult();
                            if(d01 != null) {
                                Y y0 = this.$value;
                                M m0 = this.$offsetMapping;
                                androidx.compose.ui.text.input.h0 h00 = this.$state.getInputSession();
                                if(h00 != null && this.$state.getHasFocus()) {
                                    Q.Companion.updateTextLayoutResult$foundation_release(h00, y0, m0, d01);
                                }
                            }
                        }
                    }
                };
                s0.updateRememberedValue(object17);
            }
            w w10 = B0.onGloballyPositioned(w4, ((l)object17));
            boolean z34 = s0.changedInstance(((i0)object6));
            boolean z35 = s0.changed(k05 instanceof androidx.compose.ui.text.input.P);
            boolean z36 = s0.changedInstance(legacyTextFieldState0);
            boolean z37 = s0.changedInstance(m1);
            boolean z38 = s0.changedInstance(textFieldSelectionManager0);
            int v34 = (v27 <= 0x20 || !s0.changed(v28)) && (v29 & 0x30) != 0x20 ? 0 : 1;
            Object object18 = s0.rememberedValue();
            if(((v33 == 0x4000 ? 1 : 0) | (((v20 & 0x1C00) == 0x800 ? 1 : 0) | (z34 | (v6 & 14) == 4) | z35) | z36 | z37 | z38 | v34) != 0 || object18 == n0.getEmpty()) {
                object18 = new l(((i0)object6), y0, z7, k05 instanceof androidx.compose.ui.text.input.P, z8, v28, legacyTextFieldState0, m1, textFieldSelectionManager0, ((FocusRequester)object0)) {
                    final boolean $enabled;
                    final FocusRequester $focusRequester;
                    final v $imeOptions;
                    final boolean $isPassword;
                    final TextFieldSelectionManager $manager;
                    final M $offsetMapping;
                    final boolean $readOnly;
                    final LegacyTextFieldState $state;
                    final i0 $transformedText;
                    final Y $value;

                    {
                        this.$transformedText = i00;
                        this.$value = y0;
                        this.$enabled = z;
                        this.$isPassword = z1;
                        this.$readOnly = z2;
                        this.$imeOptions = v0;
                        this.$state = legacyTextFieldState0;
                        this.$offsetMapping = m0;
                        this.$manager = textFieldSelectionManager0;
                        this.$focusRequester = focusRequester0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setEditableText(w0, this.$transformedText.getText());
                        SemanticsPropertiesKt.setTextSelectionRange-FDrldGo(w0, this.$value.getSelection-d9O1mEE());
                        if(!this.$enabled) {
                            SemanticsPropertiesKt.disabled(w0);
                        }
                        if(this.$isPassword) {
                            SemanticsPropertiesKt.password(w0);
                        }
                        boolean z = this.$enabled && !this.$readOnly;
                        SemanticsPropertiesKt.setEditable(w0, z);
                        SemanticsPropertiesKt.getTextLayoutResult$default(w0, null, new l() {
                            final LegacyTextFieldState $state;

                            {
                                this.$state = legacyTextFieldState0;
                                super(1);
                            }

                            public final Boolean invoke(List list0) {
                                if(this.$state.getLayoutResult() != null) {
                                    d0 d00 = this.$state.getLayoutResult();
                                    A.checkNotNull(d00);
                                    list0.add(d00.getValue());
                                    return true;
                                }
                                return false;
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((List)object0));
                            }
                        }, 1, null);
                        if(z) {
                            SemanticsPropertiesKt.setText$default(w0, null, new l(w0) {
                                final LegacyTextFieldState $state;
                                final androidx.compose.ui.semantics.w $this_semantics;

                                {
                                    this.$state = legacyTextFieldState0;
                                    this.$this_semantics = w0;
                                    super(1);
                                }

                                public final Boolean invoke(androidx.compose.ui.text.i i0) {
                                    L l0;
                                    androidx.compose.ui.text.input.h0 h00 = this.$state.getInputSession();
                                    if(h00 == null) {
                                        l0 = null;
                                    }
                                    else {
                                        List list0 = kotlin.collections.h0.listOf(new androidx.compose.ui.text.input.i[]{new f(), new androidx.compose.ui.text.input.b(i0, 1)});
                                        Q.Companion.onEditCommand$foundation_release(list0, this.$state.getProcessor(), this.$state.getOnValueChange(), h00);
                                        l0 = L.INSTANCE;
                                    }
                                    if(l0 == null) {
                                        Y y0 = new Y(i0.getText(), androidx.compose.ui.text.i0.TextRange(i0.getText().length()), null, 4, null);
                                        this.$state.getOnValueChange().invoke(y0);
                                    }
                                    return true;
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return this.invoke(((androidx.compose.ui.text.i)object0));
                                }
                            }, 1, null);
                            SemanticsPropertiesKt.insertTextAtCursor$default(w0, null, new l(this.$enabled, this.$state, w0, this.$value) {
                                final boolean $enabled;
                                final boolean $readOnly;
                                final LegacyTextFieldState $state;
                                final androidx.compose.ui.semantics.w $this_semantics;
                                final Y $value;

                                {
                                    this.$readOnly = z;
                                    this.$enabled = z1;
                                    this.$state = legacyTextFieldState0;
                                    this.$this_semantics = w0;
                                    this.$value = y0;
                                    super(1);
                                }

                                public final Boolean invoke(androidx.compose.ui.text.i i0) {
                                    L l0;
                                    if(!this.$readOnly && this.$enabled) {
                                        androidx.compose.ui.text.input.h0 h00 = this.$state.getInputSession();
                                        if(h00 == null) {
                                            l0 = null;
                                        }
                                        else {
                                            List list0 = kotlin.collections.h0.listOf(new androidx.compose.ui.text.input.i[]{new androidx.compose.ui.text.input.o(), new androidx.compose.ui.text.input.b(i0, 1)});
                                            Q.Companion.onEditCommand$foundation_release(list0, this.$state.getProcessor(), this.$state.getOnValueChange(), h00);
                                            l0 = L.INSTANCE;
                                        }
                                        if(l0 == null) {
                                            Y y0 = new Y(kotlin.text.T.replaceRange(this.$value.getText(), h0.getStart-impl(this.$value.getSelection-d9O1mEE()), h0.getEnd-impl(this.$value.getSelection-d9O1mEE()), i0).toString(), androidx.compose.ui.text.i0.TextRange(i0.length() + h0.getStart-impl(this.$value.getSelection-d9O1mEE())), null, 4, null);
                                            this.$state.getOnValueChange().invoke(y0);
                                        }
                                        return true;
                                    }
                                    return false;
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return this.invoke(((androidx.compose.ui.text.i)object0));
                                }
                            }, 1, null);
                        }
                        SemanticsPropertiesKt.setSelection$default(w0, null, new q(this.$enabled, this.$value, this.$manager, this.$state) {
                            final boolean $enabled;
                            final TextFieldSelectionManager $manager;
                            final M $offsetMapping;
                            final LegacyTextFieldState $state;
                            final Y $value;

                            {
                                this.$offsetMapping = m0;
                                this.$enabled = z;
                                this.$value = y0;
                                this.$manager = textFieldSelectionManager0;
                                this.$state = legacyTextFieldState0;
                                super(3);
                            }

                            public final Boolean invoke(int v, int v1, boolean z) {
                                if(!z) {
                                    v = this.$offsetMapping.transformedToOriginal(v);
                                }
                                if(!z) {
                                    v1 = this.$offsetMapping.transformedToOriginal(v1);
                                }
                                if(this.$enabled && (v != h0.getStart-impl(this.$value.getSelection-d9O1mEE()) || v1 != h0.getEnd-impl(this.$value.getSelection-d9O1mEE()))) {
                                    if(Math.min(v, v1) >= 0 && Math.max(v, v1) <= this.$value.getAnnotatedString().length()) {
                                        if(z || v == v1) {
                                            this.$manager.exitSelectionMode$foundation_release();
                                        }
                                        else {
                                            TextFieldSelectionManager.enterSelectionMode$foundation_release$default(this.$manager, false, 1, null);
                                        }
                                        long v2 = androidx.compose.ui.text.i0.TextRange(v, v1);
                                        Y y0 = new Y(this.$value.getAnnotatedString(), v2, null, 4, null);
                                        this.$state.getOnValueChange().invoke(y0);
                                        return true;
                                    }
                                    this.$manager.exitSelectionMode$foundation_release();
                                }
                                return false;
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((Boolean)object2).booleanValue());
                            }
                        }, 1, null);
                        androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.semanticsModifier.1.1.5 coreTextFieldKt$CoreTextField$semanticsModifier$1$1$50 = new a(this.$imeOptions) {
                            final v $imeOptions;
                            final LegacyTextFieldState $state;

                            {
                                this.$state = legacyTextFieldState0;
                                this.$imeOptions = v0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                t t0 = t.box-impl(this.$imeOptions.getImeAction-eUduSuo());
                                this.$state.getOnImeActionPerformed().invoke(t0);
                                return true;
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        };
                        SemanticsPropertiesKt.onImeAction-9UiTYpY$default(w0, this.$imeOptions.getImeAction-eUduSuo(), null, coreTextFieldKt$CoreTextField$semanticsModifier$1$1$50, 2, null);
                        SemanticsPropertiesKt.onClick$default(w0, null, new a(this.$focusRequester, this.$readOnly) {
                            final FocusRequester $focusRequester;
                            final boolean $readOnly;
                            final LegacyTextFieldState $state;

                            {
                                this.$state = legacyTextFieldState0;
                                this.$focusRequester = focusRequester0;
                                this.$readOnly = z;
                                super(0);
                            }

                            public final Boolean invoke() {
                                CoreTextFieldKt.access$tapToFocus(this.$state, this.$focusRequester, !this.$readOnly);
                                return true;
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.onLongClick$default(w0, null, new a() {
                            final TextFieldSelectionManager $manager;

                            {
                                this.$manager = textFieldSelectionManager0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                TextFieldSelectionManager.enterSelectionMode$foundation_release$default(this.$manager, false, 1, null);
                                return true;
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }, 1, null);
                        if(!h0.getCollapsed-impl(this.$value.getSelection-d9O1mEE()) && !this.$isPassword) {
                            SemanticsPropertiesKt.copyText$default(w0, null, new a() {
                                final TextFieldSelectionManager $manager;

                                {
                                    this.$manager = textFieldSelectionManager0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    TextFieldSelectionManager.copy$foundation_release$default(this.$manager, false, 1, null);
                                    return true;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            }, 1, null);
                            if(this.$enabled && !this.$readOnly) {
                                SemanticsPropertiesKt.cutText$default(w0, null, new a() {
                                    final TextFieldSelectionManager $manager;

                                    {
                                        this.$manager = textFieldSelectionManager0;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        this.$manager.cut$foundation_release();
                                        return true;
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                }, 1, null);
                            }
                        }
                        if(this.$enabled && !this.$readOnly) {
                            SemanticsPropertiesKt.pasteText$default(w0, null, new a() {
                                final TextFieldSelectionManager $manager;

                                {
                                    this.$manager = textFieldSelectionManager0;
                                    super(0);
                                }

                                public final Boolean invoke() {
                                    this.$manager.paste$foundation_release();
                                    return true;
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            }, 1, null);
                        }
                    }
                };
                s0.updateRememberedValue(object18);
            }
            w w11 = androidx.compose.ui.semantics.q.semantics(w4, true, ((l)object18));
            w w12 = TextFieldCursorKt.cursor(w4, legacyTextFieldState0, y0, m1, p2, z7 && !z8 && ((T1)r12).isWindowFocused() && !legacyTextFieldState0.hasHighlight());
            boolean z39 = s0.changedInstance(textFieldSelectionManager0);
            Object object19 = s0.rememberedValue();
            if(z39 || object19 == n0.getEmpty()) {
                object19 = new l(textFieldSelectionManager0) {
                    final TextFieldSelectionManager $manager;

                    {
                        this.$manager = textFieldSelectionManager0;
                        super(1);
                    }

                    public final androidx.compose.runtime.Y invoke(androidx.compose.runtime.a0 a00) {
                        return new androidx.compose.foundation.text.k(this.$manager);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((androidx.compose.runtime.a0)object0));
                    }
                };
                s0.updateRememberedValue(object19);
            }
            EffectsKt.DisposableEffect(textFieldSelectionManager0, ((l)object19), s0, 0);
            boolean z40 = s0.changedInstance(legacyTextFieldState0);
            boolean z41 = s0.changedInstance(((a0)object2));
            int v35 = (v27 <= 0x20 || !s0.changed(v28)) && (v29 & 0x30) != 0x20 ? 0 : 1;
            Object object20 = s0.rememberedValue();
            if((((v6 & 14) == 4 ? 1 : 0) | (z40 | z41) | v35) != 0 || object20 == n0.getEmpty()) {
                object20 = new l(legacyTextFieldState0, ((a0)object2), y0, v28) {
                    final v $imeOptions;
                    final LegacyTextFieldState $state;
                    final a0 $textInputService;
                    final Y $value;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$textInputService = a00;
                        this.$value = y0;
                        this.$imeOptions = v0;
                        super(1);
                    }

                    public final androidx.compose.runtime.Y invoke(androidx.compose.runtime.a0 a00) {
                        if(this.$state.getHasFocus()) {
                            androidx.compose.ui.text.input.h0 h00 = Q.Companion.restartInput$foundation_release(this.$textInputService, this.$value, this.$state.getProcessor(), this.$imeOptions, this.$state.getOnValueChange(), this.$state.getOnImeActionPerformed());
                            this.$state.setInputSession(h00);
                        }
                        return new androidx.compose.foundation.text.l();
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((androidx.compose.runtime.a0)object0));
                    }
                };
                s0.updateRememberedValue(object20);
            }
            EffectsKt.DisposableEffect(v28, ((l)object20), s0, v29 >> 3 & 14);
            w w13 = TextFieldKeyInputKt.textFieldKeyInput-2WJ9YEU(w4, legacyTextFieldState0, textFieldSelectionManager0, y0, legacyTextFieldState0.getOnValueChange(), !z8, v21 == 1, m1, ((p0)object8), v28.getImeAction-eUduSuo());
            boolean z42 = ((Boolean)a20.getValue()).booleanValue();
            boolean z43 = s0.changedInstance(legacyTextFieldState0);
            boolean z44 = v27 > 0x20 && s0.changed(v28) || (v29 & 0x30) == 0x20;
            boolean z45 = s0.changedInstance(((V)object1));
            Object object21 = s0.rememberedValue();
            if((z43 | z44 | z45) != 0 || object21 == n0.getEmpty()) {
                object21 = new a(legacyTextFieldState0, ((FocusRequester)object0), v28, ((V)object1)) {
                    final FocusRequester $focusRequester;
                    final v $imeOptions;
                    final V $legacyTextInputServiceAdapter;
                    final LegacyTextFieldState $state;

                    {
                        this.$state = legacyTextFieldState0;
                        this.$focusRequester = focusRequester0;
                        this.$imeOptions = v0;
                        this.$legacyTextInputServiceAdapter = v1;
                        super(0);
                    }

                    public final Boolean invoke() {
                        if(!this.$state.getHasFocus()) {
                            this.$focusRequester.requestFocus();
                        }
                        if(!C.equals-impl0(this.$imeOptions.getKeyboardType-PjHm6EE(), C.Companion.getPassword-PjHm6EE()) && !C.equals-impl0(this.$imeOptions.getKeyboardType-PjHm6EE(), C.Companion.getNumberPassword-PjHm6EE())) {
                            this.$legacyTextInputServiceAdapter.startStylusHandwriting();
                        }
                        return true;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object21);
            }
            w w14 = androidx.compose.foundation.text.handwriting.a.stylusHandwriting(w4, z42, ((a)object21));
            w w15 = B0.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(androidx.compose.ui.input.key.a.onPreviewKeyEvent(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(androidx.compose.foundation.text.input.internal.Q.legacyTextInputAdapter(w2, ((V)object1), legacyTextFieldState0, textFieldSelectionManager0).then(w14).then(w6), legacyTextFieldState0, m0), new CoreTextFieldKt.previewKeyEventToDeselectOnBack.1(legacyTextFieldState0, textFieldSelectionManager0)).then(w13), ((androidx.compose.foundation.text.a0)object5), o5, z7).then(w8).then(w11), new l(legacyTextFieldState0) {
                final LegacyTextFieldState $state;

                {
                    this.$state = legacyTextFieldState0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.layout.N)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.layout.N n0) {
                    d0 d00 = this.$state.getLayoutResult();
                    if(d00 != null) {
                        d00.setDecorationBoxCoordinates(n0);
                    }
                }
            });
            boolean z46 = z7 && legacyTextFieldState0.getHasFocus() && legacyTextFieldState0.isInTouchMode() && ((T1)r12).isWindowFocused();
            if(z46) {
                w4 = TextFieldSelectionManager_androidKt.textFieldMagnifier(w4, textFieldSelectionManager0);
            }
            CoreTextFieldKt.a(w15, textFieldSelectionManager0, androidx.compose.runtime.internal.b.rememberComposableLambda(0xE9B00DE0, true, new p(q2, legacyTextFieldState0, k04, v18, v21, ((androidx.compose.foundation.text.a0)object5), y0, k05, w12, w9, w10, w4, ((b)object11), textFieldSelectionManager0, z46, z8, l3, m1, ((e)object3)) {
                final b $bringIntoViewRequester;
                final w $cursorModifier;
                final q $decorationBox;
                final e $density;
                final w $drawModifier;
                final w $magnifierModifier;
                final TextFieldSelectionManager $manager;
                final int $maxLines;
                final int $minLines;
                final M $offsetMapping;
                final w $onPositionedModifier;
                final l $onTextLayout;
                final boolean $readOnly;
                final androidx.compose.foundation.text.a0 $scrollerPosition;
                final boolean $showHandleAndMagnifier;
                final LegacyTextFieldState $state;
                final k0 $textStyle;
                final Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$decorationBox = q0;
                    this.$state = legacyTextFieldState0;
                    this.$textStyle = k00;
                    this.$minLines = v;
                    this.$maxLines = v1;
                    this.$scrollerPosition = a00;
                    this.$value = y0;
                    this.$visualTransformation = k01;
                    this.$cursorModifier = w0;
                    this.$drawModifier = w1;
                    this.$onPositionedModifier = w2;
                    this.$magnifierModifier = w3;
                    this.$bringIntoViewRequester = b0;
                    this.$manager = textFieldSelectionManager0;
                    this.$showHandleAndMagnifier = z;
                    this.$readOnly = z1;
                    this.$onTextLayout = l0;
                    this.$offsetMapping = m0;
                    this.$density = e0;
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
                    androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(2032502107, true, new p(this.$textStyle, this.$minLines, this.$maxLines, this.$scrollerPosition, this.$value, this.$visualTransformation, this.$cursorModifier, this.$drawModifier, this.$onPositionedModifier, this.$magnifierModifier, this.$bringIntoViewRequester, this.$manager, this.$showHandleAndMagnifier, this.$readOnly, this.$onTextLayout, this.$offsetMapping, this.$density) {
                        final b $bringIntoViewRequester;
                        final w $cursorModifier;
                        final e $density;
                        final w $drawModifier;
                        final w $magnifierModifier;
                        final TextFieldSelectionManager $manager;
                        final int $maxLines;
                        final int $minLines;
                        final M $offsetMapping;
                        final w $onPositionedModifier;
                        final l $onTextLayout;
                        final boolean $readOnly;
                        final androidx.compose.foundation.text.a0 $scrollerPosition;
                        final boolean $showHandleAndMagnifier;
                        final LegacyTextFieldState $state;
                        final k0 $textStyle;
                        final Y $value;
                        final androidx.compose.ui.text.input.k0 $visualTransformation;

                        {
                            this.$state = legacyTextFieldState0;
                            this.$textStyle = k00;
                            this.$minLines = v;
                            this.$maxLines = v1;
                            this.$scrollerPosition = a00;
                            this.$value = y0;
                            this.$visualTransformation = k01;
                            this.$cursorModifier = w0;
                            this.$drawModifier = w1;
                            this.$onPositionedModifier = w2;
                            this.$magnifierModifier = w3;
                            this.$bringIntoViewRequester = b0;
                            this.$manager = textFieldSelectionManager0;
                            this.$showHandleAndMagnifier = z;
                            this.$readOnly = z1;
                            this.$onTextLayout = l0;
                            this.$offsetMapping = m0;
                            this.$density = e0;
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
                            float f = this.$state.getMinHeightForSingleLineField-D9Ej5fM();
                            w w0 = HeightInLinesModifierKt.heightInLines(SizeKt.heightIn-VpY3zN4$default(w.Companion, f, 0.0f, 2, null), this.$textStyle, this.$minLines, this.$maxLines);
                            androidx.compose.foundation.text.a0 a00 = this.$scrollerPosition;
                            Y y0 = this.$value;
                            androidx.compose.ui.text.input.k0 k00 = this.$visualTransformation;
                            boolean z = ((s)o0).changedInstance(this.$state);
                            LegacyTextFieldState legacyTextFieldState0 = this.$state;
                            Object object0 = ((s)o0).rememberedValue();
                            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                                object0 = new a() {
                                    final LegacyTextFieldState $state;

                                    {
                                        this.$state = legacyTextFieldState0;
                                        super(0);
                                    }

                                    public final d0 invoke() {
                                        return this.$state.getLayoutResult();
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                };
                                ((s)o0).updateRememberedValue(object0);
                            }
                            SimpleLayoutKt.SimpleLayout(c.bringIntoViewRequester(TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(w0, a00, y0, k00, ((a)object0)).then(this.$cursorModifier).then(this.$drawModifier), this.$textStyle).then(this.$onPositionedModifier).then(this.$magnifierModifier), this.$bringIntoViewRequester), androidx.compose.runtime.internal.b.rememberComposableLambda(0xEA5A8151, true, new p(this.$state, this.$showHandleAndMagnifier, this.$readOnly, this.$onTextLayout, this.$value, this.$offsetMapping, this.$density, this.$maxLines) {
                                final e $density;
                                final TextFieldSelectionManager $manager;
                                final int $maxLines;
                                final M $offsetMapping;
                                final l $onTextLayout;
                                final boolean $readOnly;
                                final boolean $showHandleAndMagnifier;
                                final LegacyTextFieldState $state;
                                final Y $value;

                                {
                                    this.$manager = textFieldSelectionManager0;
                                    this.$state = legacyTextFieldState0;
                                    this.$showHandleAndMagnifier = z;
                                    this.$readOnly = z1;
                                    this.$onTextLayout = l0;
                                    this.$value = y0;
                                    this.$offsetMapping = m0;
                                    this.$density = e0;
                                    this.$maxLines = v;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.o o0, int v) {
                                    boolean z;
                                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    CoreTextFieldKt.CoreTextField.5.1.1.2 coreTextFieldKt$CoreTextField$5$1$1$20 = new CoreTextFieldKt.CoreTextField.5.1.1.2(this.$state, this.$onTextLayout, this.$value, this.$offsetMapping, this.$density, this.$maxLines);
                                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                    w w0 = androidx.compose.ui.n.materializeModifier(((s)o0), w.Companion);
                                    androidx.compose.ui.node.f f1 = g.Companion;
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
                                    Updater.set-impl(o1, coreTextFieldKt$CoreTextField$5$1$1$20, f1.getSetMeasurePolicy());
                                    Updater.set-impl(o1, f0, f1.getSetResolvedCompositionLocals());
                                    p p0 = f1.getSetCompositeKeyHash();
                                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                        z.w(v1, ((s)o1), v1, p0);
                                    }
                                    Updater.set-impl(((s)o1), w0, f1.getSetModifier());
                                    ((s)o0).endNode();
                                    TextFieldSelectionManager textFieldSelectionManager0 = this.$manager;
                                    if(this.$state.getHandleState() == HandleState.None || this.$state.getLayoutCoordinates() == null) {
                                        z = false;
                                    }
                                    else {
                                        androidx.compose.ui.layout.N n0 = this.$state.getLayoutCoordinates();
                                        A.checkNotNull(n0);
                                        z = !n0.isAttached() || !this.$showHandleAndMagnifier ? false : true;
                                    }
                                    CoreTextFieldKt.access$SelectionToolbarAndHandles(textFieldSelectionManager0, z, ((s)o0), 0);
                                    if(this.$state.getHandleState() == HandleState.Cursor && !this.$readOnly && this.$showHandleAndMagnifier) {
                                        ((s)o0).startReplaceGroup(0xFFE0FD6E);
                                        CoreTextFieldKt.TextFieldCursorHandle(this.$manager, ((s)o0), 0);
                                        ((s)o0).endReplaceGroup();
                                        return;
                                    }
                                    ((s)o0).startReplaceGroup(0xFFE229BE);
                                    ((s)o0).endReplaceGroup();
                                }
                            }, ((s)o0), 54), ((s)o0), 0x30, 0);
                        }
                    }, o0, 54);
                    this.$decorationBox.invoke(a0, o0, 6);
                }
            }, s0, 54), s0, 0x180);
            k03 = k05;
            z4 = z7;
            k02 = k04;
            l2 = l3;
            p1 = p2;
            v17 = v28;
            v15 = v21;
            z3 = z6;
            v16 = v18;
            b1 = b2;
            z5 = z8;
            q1 = q2;
            o3 = o5;
            w1 = w2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            k02 = k00;
            k03 = k01;
            l2 = l1;
            o3 = o0;
            p1 = p0;
            z3 = z;
            v15 = v;
            v16 = v1;
            v17 = v2;
            b1 = b0;
            z4 = z1;
            z5 = z2;
            q1 = q0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, l0, w1, k02, k03, l2, o3, p1, z3, v15, v16, v17, b1, z4, z5, q1, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final q $decorationBox;
                final boolean $enabled;
                final v $imeOptions;
                final o $interactionSource;
                final B $keyboardActions;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final l $onValueChange;
                final boolean $readOnly;
                final boolean $softWrap;
                final k0 $textStyle;
                final Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$textStyle = k00;
                    this.$visualTransformation = k01;
                    this.$onTextLayout = l1;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p0;
                    this.$softWrap = z;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$imeOptions = v2;
                    this.$keyboardActions = b0;
                    this.$enabled = z1;
                    this.$readOnly = z2;
                    this.$decorationBox = q0;
                    this.$$changed = v3;
                    this.$$changed1 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CoreTextFieldKt.CoreTextField(this.$value, this.$onValueChange, this.$modifier, this.$textStyle, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$softWrap, this.$maxLines, this.$minLines, this.$imeOptions, this.$keyboardActions, this.$enabled, this.$readOnly, this.$decorationBox, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1 INSTANCE;

            static {
                androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1.INSTANCE = new androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1();
            }

            public androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.text.a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.a0 a00) {
            }
        }

    }

    public static final void TextFieldCursorHandle(TextFieldSelectionManager textFieldSelectionManager0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(-1436003720);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionManager0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            LegacyTextFieldState legacyTextFieldState0 = textFieldSelectionManager0.getState$foundation_release();
            if(legacyTextFieldState0 == null || !legacyTextFieldState0.getShowCursorHandle()) {
                ((s)o1).startReplaceGroup(0xEF0E94BE);
            }
            else {
                androidx.compose.ui.text.i i0 = textFieldSelectionManager0.getTransformedText$foundation_release();
                if(i0 == null || i0.length() <= 0) {
                    ((s)o1).startReplaceGroup(0xEF0E94BE);
                }
                else {
                    ((s)o1).startReplaceGroup(0xEEFC6D68);
                    boolean z = ((s)o1).changed(textFieldSelectionManager0);
                    Object object0 = ((s)o1).rememberedValue();
                    if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = textFieldSelectionManager0.cursorDragObserver$foundation_release();
                        ((s)o1).updateRememberedValue(object0);
                    }
                    long v1 = textFieldSelectionManager0.getCursorPosition-tuRUvjQ$foundation_release(((e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())));
                    boolean z1 = ((s)o1).changed(v1);
                    Object object1 = ((s)o1).rememberedValue();
                    if(z1 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = new androidx.compose.foundation.text.m(v1);
                        ((s)o1).updateRememberedValue(object1);
                    }
                    androidx.compose.ui.t t0 = w.Companion;
                    boolean z2 = ((s)o1).changedInstance(((androidx.compose.foundation.text.P)object0));
                    boolean z3 = ((s)o1).changedInstance(textFieldSelectionManager0);
                    Object object2 = ((s)o1).rememberedValue();
                    if((z2 | z3) != 0 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object2 = new p(((androidx.compose.foundation.text.P)object0), textFieldSelectionManager0, null) {
                            final TextFieldSelectionManager $manager;
                            final androidx.compose.foundation.text.P $observer;
                            private Object L$0;
                            int label;

                            {
                                this.$observer = p0;
                                this.$manager = textFieldSelectionManager0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1(this.$observer, this.$manager, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(H h0, d d0) {
                                return ((androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                                        androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1 coreTextFieldKt$TextFieldCursorHandle$2$1$10 = new p(this.$observer, this.$manager, null) {
                                            final H $$this$pointerInput;
                                            final TextFieldSelectionManager $manager;
                                            final androidx.compose.foundation.text.P $observer;
                                            private Object L$0;
                                            int label;

                                            {
                                                this.$$this$pointerInput = h0;
                                                this.$observer = p0;
                                                this.$manager = textFieldSelectionManager0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1(this.$$this$pointerInput, this.$observer, this.$manager, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                                            }

                                            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                                                return ((androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                kotlinx.coroutines.V v0 = (kotlinx.coroutines.V)this.L$0;
                                                androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.1 coreTextFieldKt$TextFieldCursorHandle$2$1$1$10 = new p(this.$observer, null) {
                                                    final H $$this$pointerInput;
                                                    final androidx.compose.foundation.text.P $observer;
                                                    int label;

                                                    {
                                                        this.$$this$pointerInput = h0;
                                                        this.$observer = p0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.1(this.$$this$pointerInput, this.$observer, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                                                        return ((androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                this.label = 1;
                                                                return LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(this.$$this$pointerInput, this.$observer, this) == object1 ? object1 : L.INSTANCE;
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
                                                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, coreTextFieldKt$TextFieldCursorHandle$2$1$1$10, 1, null);
                                                androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.2 coreTextFieldKt$TextFieldCursorHandle$2$1$1$20 = new p(this.$manager, null) {
                                                    final H $$this$pointerInput;
                                                    final TextFieldSelectionManager $manager;
                                                    int label;

                                                    {
                                                        this.$$this$pointerInput = h0;
                                                        this.$manager = textFieldSelectionManager0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.2(this.$$this$pointerInput, this.$manager, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                                                        return ((androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle.2.1.1.2.1 coreTextFieldKt$TextFieldCursorHandle$2$1$1$2$10 = new l() {
                                                                    final TextFieldSelectionManager $manager;

                                                                    {
                                                                        this.$manager = textFieldSelectionManager0;
                                                                        super(1);
                                                                    }

                                                                    @Override  // U7.l
                                                                    public Object invoke(Object object0) {
                                                                        this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                                                                        return L.INSTANCE;
                                                                    }

                                                                    public final void invoke-k-4lQ0M(long v) {
                                                                        this.$manager.showSelectionToolbar$foundation_release();
                                                                    }
                                                                };
                                                                this.label = 1;
                                                                return TapGestureDetectorKt.detectTapGestures$default(this.$$this$pointerInput, null, null, null, coreTextFieldKt$TextFieldCursorHandle$2$1$1$2$10, this, 7, null) == object1 ? object1 : L.INSTANCE;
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
                                                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, coreTextFieldKt$TextFieldCursorHandle$2$1$1$20, 1, null);
                                                return L.INSTANCE;
                                            }
                                        };
                                        this.label = 1;
                                        return kotlinx.coroutines.W.coroutineScope(coreTextFieldKt$TextFieldCursorHandle$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                        ((s)o1).updateRememberedValue(object2);
                    }
                    w w0 = androidx.compose.ui.input.pointer.Q.pointerInput(t0, ((androidx.compose.foundation.text.P)object0), ((p)object2));
                    boolean z4 = ((s)o1).changed(v1);
                    Object object3 = ((s)o1).rememberedValue();
                    if(z4 || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object3 = new l(v1) {
                            final long $position;

                            {
                                this.$position = v;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                ((androidx.compose.ui.semantics.o)w0).set(y.getSelectionHandleInfoKey(), new x(Handle.Cursor, this.$position, SelectionHandleAnchor.Middle, true, null));
                            }
                        };
                        ((s)o1).updateRememberedValue(object3);
                    }
                    AndroidCursorHandle_androidKt.CursorHandle-USBMPiE(((androidx.compose.foundation.text.selection.k)object1), androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object3), 1, null), 0L, ((s)o1), 0, 4);
                }
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldSelectionManager0, v) {
                final int $$changed;
                final TextFieldSelectionManager $manager;

                {
                    this.$manager = textFieldSelectionManager0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CoreTextFieldKt.TextFieldCursorHandle(this.$manager, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void a(w w0, TextFieldSelectionManager textFieldSelectionManager0, p p0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(-20551815);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(textFieldSelectionManager0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), true);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            androidx.compose.runtime.o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p1);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            ContextMenu_androidKt.ContextMenuArea(textFieldSelectionManager0, p0, ((s)o1), v1 >> 3 & 0x7E);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new CoreTextFieldKt.CoreTextFieldRootBox.2(w0, textFieldSelectionManager0, p0, v));
        }
    }

    public static final boolean access$CoreTextField$lambda$11(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    public static final void access$CoreTextFieldRootBox(w w0, TextFieldSelectionManager textFieldSelectionManager0, p p0, androidx.compose.runtime.o o0, int v) {
        CoreTextFieldKt.a(w0, textFieldSelectionManager0, p0, o0, v);
    }

    public static final void access$SelectionToolbarAndHandles(TextFieldSelectionManager textFieldSelectionManager0, boolean z, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(626339208);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionManager0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else if(z) {
            ((s)o1).startReplaceGroup(0xB3557EDE);
            LegacyTextFieldState legacyTextFieldState0 = textFieldSelectionManager0.getState$foundation_release();
            androidx.compose.ui.text.a0 a00 = null;
            if(legacyTextFieldState0 != null) {
                d0 d00 = legacyTextFieldState0.getLayoutResult();
                if(d00 != null) {
                    androidx.compose.ui.text.a0 a01 = d00.getValue();
                    if(a01 != null) {
                        LegacyTextFieldState legacyTextFieldState1 = textFieldSelectionManager0.getState$foundation_release();
                        if(!(legacyTextFieldState1 == null ? true : legacyTextFieldState1.isLayoutResultStale())) {
                            a00 = a01;
                        }
                    }
                }
            }
            if(a00 == null) {
                ((s)o1).startReplaceGroup(0xB3596F74);
            }
            else {
                ((s)o1).startReplaceGroup(0xB3596F75);
                if(h0.getCollapsed-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE())) {
                    ((s)o1).startReplaceGroup(0x9BE2C2DA);
                }
                else {
                    ((s)o1).startReplaceGroup(-1680616096);
                    int v2 = textFieldSelectionManager0.getOffsetMapping$foundation_release().originalToTransformed(h0.getStart-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE()));
                    int v3 = textFieldSelectionManager0.getOffsetMapping$foundation_release().originalToTransformed(h0.getEnd-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE()));
                    ResolvedTextDirection resolvedTextDirection0 = a00.getBidiRunDirection(v2);
                    ResolvedTextDirection resolvedTextDirection1 = a00.getBidiRunDirection(Math.max(v3 - 1, 0));
                    LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager0.getState$foundation_release();
                    if(legacyTextFieldState2 == null || !legacyTextFieldState2.getShowSelectionHandleStart()) {
                        ((s)o1).startReplaceGroup(-1679975078);
                    }
                    else {
                        ((s)o1).startReplaceGroup(0x9BD9EF1F);
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, resolvedTextDirection0, textFieldSelectionManager0, ((s)o1), v1 << 6 & 0x380 | 6);
                    }
                    ((s)o1).endReplaceGroup();
                    LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager0.getState$foundation_release();
                    if(legacyTextFieldState3 == null || !legacyTextFieldState3.getShowSelectionHandleEnd()) {
                        ((s)o1).startReplaceGroup(0x9BE27D1A);
                    }
                    else {
                        ((s)o1).startReplaceGroup(0x9BDED2A0);
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, resolvedTextDirection1, textFieldSelectionManager0, ((s)o1), v1 << 6 & 0x380 | 6);
                    }
                    ((s)o1).endReplaceGroup();
                }
                ((s)o1).endReplaceGroup();
                LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager0.getState$foundation_release();
                if(legacyTextFieldState4 != null) {
                    if(textFieldSelectionManager0.isTextChanged$foundation_release()) {
                        legacyTextFieldState4.setShowFloatingToolbar(false);
                    }
                    if(legacyTextFieldState4.getHasFocus()) {
                        if(legacyTextFieldState4.getShowFloatingToolbar()) {
                            textFieldSelectionManager0.showSelectionToolbar$foundation_release();
                        }
                        else {
                            textFieldSelectionManager0.hideSelectionToolbar$foundation_release();
                        }
                    }
                }
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).startReplaceGroup(0x26D2223F);
            ((s)o1).endReplaceGroup();
            textFieldSelectionManager0.hideSelectionToolbar$foundation_release();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new CoreTextFieldKt.SelectionToolbarAndHandles.2(textFieldSelectionManager0, z, v));
        }
    }

    public static final void access$endInputSession(LegacyTextFieldState legacyTextFieldState0) {
        androidx.compose.ui.text.input.h0 h00 = legacyTextFieldState0.getInputSession();
        if(h00 != null) {
            Q.Companion.onBlur$foundation_release(h00, legacyTextFieldState0.getProcessor(), legacyTextFieldState0.getOnValueChange());
        }
        legacyTextFieldState0.setInputSession(null);
    }

    public static final void access$notifyFocusedRect(LegacyTextFieldState legacyTextFieldState0, Y y0, M m0) {
        CoreTextFieldKt.b(legacyTextFieldState0, y0, m0);
    }

    public static final void access$startInputSession(a0 a00, LegacyTextFieldState legacyTextFieldState0, Y y0, v v0, M m0) {
        legacyTextFieldState0.setInputSession(Q.Companion.onFocus$foundation_release(a00, y0, legacyTextFieldState0.getProcessor(), v0, legacyTextFieldState0.getOnValueChange(), legacyTextFieldState0.getOnImeActionPerformed()));
        CoreTextFieldKt.b(legacyTextFieldState0, y0, m0);
    }

    public static final void access$tapToFocus(LegacyTextFieldState legacyTextFieldState0, FocusRequester focusRequester0, boolean z) {
        if(!legacyTextFieldState0.getHasFocus()) {
            focusRequester0.requestFocus();
            return;
        }
        if(z) {
            r1 r10 = legacyTextFieldState0.getKeyboardController();
            if(r10 != null) {
                ((A0)r10).show();
            }
        }
    }

    public static final void b(LegacyTextFieldState legacyTextFieldState0, Y y0, M m0) {
        androidx.compose.runtime.snapshots.k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 != null) {
                androidx.compose.ui.text.input.h0 h00 = legacyTextFieldState0.getInputSession();
                if(h00 != null) {
                    androidx.compose.ui.layout.N n0 = legacyTextFieldState0.getLayoutCoordinates();
                    if(n0 != null) {
                        boolean z = legacyTextFieldState0.getHasFocus();
                        Q.Companion.notifyFocusedRect$foundation_release(y0, legacyTextFieldState0.getTextDelegate(), d00.getValue(), n0, h00, z, m0);
                        goto label_16;
                    }
                    goto label_18;
                }
                goto label_20;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
    label_16:
        k0.restoreNonObservable(l0, l2, l1);
        return;
    label_18:
        k0.restoreNonObservable(l0, l2, l1);
        return;
    label_20:
        k0.restoreNonObservable(l0, l2, l1);
        return;
    label_22:
        k0.restoreNonObservable(l0, l2, l1);
    }

    public static final Object bringSelectionEndIntoView(b b0, Y y0, N n0, androidx.compose.ui.text.a0 a00, M m0, d d0) {
        O.l l0;
        int v = m0.originalToTransformed(h0.getMax-impl(y0.getSelection-d9O1mEE()));
        if(v < a00.getLayoutInput().getText().length()) {
            l0 = a00.getBoundingBox(v);
        }
        else {
            l0 = v == 0 ? new O.l(0.0f, 0.0f, 1.0f, ((float)g0.A.getHeight-impl(S.computeSizeForDefaultText$default(n0.getStyle(), n0.getDensity(), n0.getFontFamilyResolver(), null, 0, 24, null)))) : a00.getBoundingBox(v - 1);
        }
        Object object0 = ((BringIntoViewRequesterImpl)b0).bringIntoView(l0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

