package androidx.compose.material3;

import O.m;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import W7.d;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.A;
import g0.B;
import g0.e;
import kotlin.L;

public abstract class ExposedDropdownMenu_androidKt {
    public static final float a;

    static {
        ExposedDropdownMenu_androidKt.a = 16.0f;
    }

    public static final void ExposedDropdownMenuBox(boolean z, l l0, w w0, q q0, o o0, int v, int v1) {
        w w1;
        int v7;
        D0 d00;
        int v6;
        FocusRequester focusRequester0;
        int v5;
        w w3;
        s s4;
        View view0;
        e e0;
        int v4;
        A0 a01;
        A0 a00;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x7B3CC390);
        boolean z1 = true;
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w0 : w.Companion;
            s s0 = (s)o1;
            Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            Object object0 = s0.consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object object1 = s0.consume(CompositionLocalsKt.getLocalDensity());
            int v3 = ((e)object1).roundToPx-0680j_4(MenuKt.getMenuVerticalMargin());
            Object object2 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = S1.mutableStateOf$default(null, null, 2, null);
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = D1.mutableIntStateOf(0);
                s0.updateRememberedValue(object3);
            }
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = D1.mutableIntStateOf(0);
                s0.updateRememberedValue(object4);
            }
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new FocusRequester();
                s0.updateRememberedValue(object5);
            }
            Object object6 = s0.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
            String s1 = P.getString-2EP1pXo(G1.m3c_dropdown_menu_expanded, s0, 0);
            String s2 = P.getString-2EP1pXo(G1.m3c_dropdown_menu_collapsed, s0, 0);
            String s3 = P.getString-2EP1pXo(G1.m3c_dropdown_menu_toggle, s0, 0);
            Object object7 = s0.rememberedValue();
            if(object7 == n0.getEmpty()) {
                Y0 y00 = Y0.box-impl(Y0.Companion.getPrimaryNotEditable-Mg6Rgbw());
                a00 = (A0)object4;
                object7 = S1.mutableStateOf$default(y00, null, 2, null);
                s0.updateRememberedValue(object7);
            }
            else {
                a00 = (A0)object4;
            }
            boolean z2 = s0.changed(configuration0);
            boolean z3 = s0.changed(((View)object0));
            boolean z4 = s0.changed(((e)object1));
            Object object8 = s0.rememberedValue();
            if((((v2 & 14) == 4 ? 1 : 0) | ((v2 & 0x70) == 0x20 ? 1 : 0) | z2 | z3 | z4) != 0 || object8 == n0.getEmpty()) {
                a01 = a00;
                v6 = v2 & 0x70;
                v4 = v2 & 14;
                v7 = v3;
                e0 = (e)object1;
                view0 = (View)object0;
                s4 = s0;
                w3 = w2;
                d00 = (D0)object2;
                focusRequester0 = (FocusRequester)object5;
                v5 = v2;
                ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1 exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$10 = new ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1(((FocusRequester)object5), z, s1, s2, s3, ((r1)object6), ((D0)object7), l0, ((A0)object3), a01);
                s4.updateRememberedValue(exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$10);
                object8 = exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$10;
            }
            else {
                a01 = a00;
                v4 = v2 & 14;
                e0 = (e)object1;
                view0 = (View)object0;
                s4 = s0;
                w3 = w2;
                v5 = v2;
                focusRequester0 = (FocusRequester)object5;
                v6 = v2 & 0x70;
                d00 = (D0)object2;
                v7 = v3;
            }
            boolean z5 = s4.changedInstance(view0);
            boolean z6 = s4.changed(v7);
            Object object9 = s4.rememberedValue();
            if((z5 | z6) != 0 || object9 == n0.getEmpty()) {
                object9 = new l(view0, v7, d00, ((A0)object3), a01) {
                    final D0 $anchorCoordinates$delegate;
                    final A0 $anchorWidth$delegate;
                    final A0 $menuMaxHeight$delegate;
                    final int $verticalMargin;
                    final View $view;

                    {
                        this.$view = view0;
                        this.$verticalMargin = v;
                        this.$anchorCoordinates$delegate = d00;
                        this.$anchorWidth$delegate = a00;
                        this.$menuMaxHeight$delegate = a01;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((N)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(N n0) {
                        ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$3(this.$anchorCoordinates$delegate, n0);
                        int v = A.getWidth-impl(n0.getSize-YbymL2g());
                        ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$6(this.$anchorWidth$delegate, v);
                        int v1 = ExposedDropdownMenu_androidKt.access$calculateMaxHeight(ExposedDropdownMenu_androidKt.access$getWindowBounds(this.$view.getRootView()), ExposedDropdownMenu_androidKt.access$getAnchorBounds(ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$2(this.$anchorCoordinates$delegate)), this.$verticalMargin);
                        ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$9(this.$menuMaxHeight$delegate, v1);
                    }
                };
                s4.updateRememberedValue(object9);
            }
            w w4 = B0.onGloballyPositioned(w3, ((l)object9));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v8 = k.getCurrentCompositeKeyHash(s4, 0);
            F f0 = s4.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s4, w4);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s4.getApplier() == null) {
                k.invalidApplier();
            }
            s4.startReusableNode();
            if(s4.getInserting()) {
                s4.createNode(a0);
            }
            else {
                s4.useNode();
            }
            p p0 = z.e(f1, s4, n00, s4, f0);
            if(s4.getInserting() || !kotlin.jvm.internal.A.areEqual(s4.rememberedValue(), v8)) {
                z.w(v8, s4, v8, p0);
            }
            Updater.set-impl(s4, w5, f1.getSetModifier());
            q0.invoke(((ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1)object8), s4, ((int)(v5 >> 6 & 0x70)));
            s4.endNode();
            s4.startReplaceGroup(0x1969CC5E);
            if(z) {
                boolean z7 = s4.changedInstance(view0);
                boolean z8 = s4.changed(v7);
                Object object10 = s4.rememberedValue();
                if((z7 | z8) != 0 || object10 == n0.getEmpty()) {
                    object10 = new a(view0, v7, d00, a01) {
                        final D0 $anchorCoordinates$delegate;
                        final A0 $menuMaxHeight$delegate;
                        final int $verticalMargin;
                        final View $view;

                        {
                            this.$view = view0;
                            this.$verticalMargin = v;
                            this.$anchorCoordinates$delegate = d00;
                            this.$menuMaxHeight$delegate = a00;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            int v = ExposedDropdownMenu_androidKt.access$calculateMaxHeight(ExposedDropdownMenu_androidKt.access$getWindowBounds(this.$view.getRootView()), ExposedDropdownMenu_androidKt.access$getAnchorBounds(ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$2(this.$anchorCoordinates$delegate)), this.$verticalMargin);
                            ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$9(this.$menuMaxHeight$delegate, v);
                        }
                    };
                    s4.updateRememberedValue(object10);
                }
                ExposedDropdownMenu_androidKt.a(view0, e0, ((a)object10), s4, 0);
            }
            s4.endReplaceGroup();
            Object object11 = s4.rememberedValue();
            if(v4 == 4 || object11 == n0.getEmpty()) {
                object11 = new a(z, focusRequester0) {
                    final boolean $expanded;
                    final FocusRequester $focusRequester;

                    {
                        this.$expanded = z;
                        this.$focusRequester = focusRequester0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(this.$expanded) {
                            this.$focusRequester.requestFocus();
                        }
                    }
                };
                s4.updateRememberedValue(object11);
            }
            EffectsKt.SideEffect(((a)object11), s4, 0);
            if(v6 != 0x20) {
                z1 = false;
            }
            Object object12 = s4.rememberedValue();
            if(z1 || object12 == n0.getEmpty()) {
                object12 = new a(l0) {
                    final l $onExpandedChange;

                    {
                        this.$onExpandedChange = l0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onExpandedChange.invoke(Boolean.FALSE);
                    }
                };
                s4.updateRememberedValue(object12);
            }
            BackHandlerKt.BackHandler(z, ((a)object12), s4, v4, 0);
            w1 = w3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $expanded;
                final w $modifier;
                final l $onExpandedChange;

                {
                    this.$expanded = z;
                    this.$onExpandedChange = l0;
                    this.$modifier = w0;
                    this.$content = q0;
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
                    ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(this.$expanded, this.$onExpandedChange, this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(View view0, e e0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xB159AF58);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(view0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(e0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(view0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v1 & 0x380) == 0x100) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new ExposedDropdownMenu_androidKt.SoftKeyboardListener.1.1(view0, a0);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(view0, e0, ((l)object0), ((s)o1), v1 & 0x7E);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ExposedDropdownMenu_androidKt.SoftKeyboardListener.2(view0, e0, a0, v));
        }
    }

    public static final N access$ExposedDropdownMenuBox$lambda$2(D0 d00) {
        return (N)d00.getValue();
    }

    public static final void access$ExposedDropdownMenuBox$lambda$3(D0 d00, N n0) {
        d00.setValue(n0);
    }

    public static final int access$ExposedDropdownMenuBox$lambda$5(A0 a00) {
        return a00.getIntValue();
    }

    public static final void access$ExposedDropdownMenuBox$lambda$6(A0 a00, int v) {
        a00.setIntValue(v);
    }

    public static final int access$ExposedDropdownMenuBox$lambda$8(A0 a00) {
        return a00.getIntValue();
    }

    public static final void access$ExposedDropdownMenuBox$lambda$9(A0 a00, int v) {
        a00.setIntValue(v);
    }

    public static final void access$SoftKeyboardListener(View view0, e e0, a a0, o o0, int v) {
        ExposedDropdownMenu_androidKt.a(view0, e0, a0, o0, v);
    }

    public static final int access$calculateMaxHeight(O.l l0, O.l l1, int v) {
        if(l1 != null) {
            float f = l0.getTop() + ((float)v);
            float f1 = l0.getBottom() - ((float)v);
            return l1.getTop() > l0.getBottom() || l1.getBottom() < l0.getTop() ? Math.max(d.roundToInt(f1 - f), 0) : Math.max(d.roundToInt(Math.max(l1.getTop() - f, f1 - l1.getBottom())), 0);
        }
        return 0;
    }

    public static final w access$expandable-Gq7TBQ4(w w0, boolean z, a a0, String s, String s1, String s2, String s3, r1 r10) {
        return androidx.compose.ui.semantics.q.semantics$default(Q.pointerInput(w0, a0, new ExposedDropdownMenu_androidKt.expandable.1(s, a0, null)), false, new ExposedDropdownMenu_androidKt.expandable.2(s, z, s1, s2, s3, a0, r10), 1, null);
    }

    public static final O.l access$getAnchorBounds(N n0) {
        return n0 == null ? O.l.Companion.getZero() : m.Rect-tz77jQw(O.positionInWindow(n0), B.toSize-ozmzZPI(n0.getSize-YbymL2g()));
    }

    public static final float access$getExposedDropdownMenuItemHorizontalPadding$p() {
        return ExposedDropdownMenu_androidKt.a;
    }

    public static final O.l access$getWindowBounds(View view0) {
        Rect rect0 = new Rect();
        view0.getWindowVisibleDisplayFrame(rect0);
        return k1.toComposeRect(rect0);
    }
}

