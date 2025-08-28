package androidx.compose.ui.window;

import U7.a;
import U7.l;
import U7.p;
import android.view.View;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import java.util.UUID;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class AndroidDialog_androidKt {
    public static final void Dialog(a a0, i i0, p p0, o o0, int v, int v1) {
        i i1;
        int v4;
        s s0;
        LayoutDirection layoutDirection0;
        Object object4;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-2032877254);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            i i2 = (v1 & 2) == 0 ? i0 : new i(false, false, false, 7, null);
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object object1 = ((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            Object object2 = ((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection());
            v v3 = k.rememberCompositionContext(((s)o1), 0);
            a2 a20 = N1.rememberUpdatedState(p0, ((s)o1), v2 >> 6 & 14);
            UUID uUID0 = (UUID)RememberSaveableKt.rememberSaveable(new Object[0], null, null, androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1.INSTANCE, ((s)o1), 0xC00, 6);
            boolean z = ((s)o1).changed(((View)object0));
            boolean z1 = ((s)o1).changed(((e)object1));
            Object object3 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object3 == o.Companion.getEmpty()) {
                layoutDirection0 = (LayoutDirection)object2;
                s0 = (s)o1;
                object4 = new DialogWrapper(a0, i2, ((View)object0), ((LayoutDirection)object2), ((e)object1), uUID0);
                v4 = 1;
                ((DialogWrapper)object4).setContent(v3, b.composableLambdaInstance(0x1D1A4619, true, new p(a20) {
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
                        AndroidDialog_androidKt.access$DialogLayout(q.semantics$default(w.Companion, false, androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1.INSTANCE, 1, null), b.rememberComposableLambda(0xE030C439, true, new p() {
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
                                boolean z = !z.A(AndroidDialog_androidKt.access$Dialog$lambda$0(this.$currentContent$delegate), o0, 0);
                            }
                        }, o0, 54), o0, 0x30, 0);

                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        final class androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1 extends Lambda implements l {
                            public static final androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1 INSTANCE;

                            static {
                                androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1.INSTANCE = new androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1();
                            }

                            public androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialog.1.1.1.1() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.dialog(w0);
                            }
                        }

                    }
                }));
                s0.updateRememberedValue(object4);
            }
            else {
                object4 = object3;
                layoutDirection0 = (LayoutDirection)object2;
                s0 = (s)o1;
                v4 = 1;
            }
            boolean z2 = s0.changedInstance(((DialogWrapper)object4));
            Object object5 = s0.rememberedValue();
            if(z2 || object5 == o.Companion.getEmpty()) {
                object5 = new l(((DialogWrapper)object4)) {
                    final DialogWrapper $dialog;

                    {
                        this.$dialog = dialogWrapper0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$dialog.show();
                        return new androidx.compose.ui.window.b(this.$dialog);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object5);
            }
            EffectsKt.DisposableEffect(((DialogWrapper)object4), ((l)object5), s0, 0);
            boolean z3 = s0.changedInstance(((DialogWrapper)object4));
            if((v2 & 0x70) != 0x20) {
                v4 = 0;
            }
            boolean z4 = s0.changed(layoutDirection0);
            Object object6 = s0.rememberedValue();
            if((z3 | (v2 & 14) == 4 | v4 | z4) != 0 || object6 == o.Companion.getEmpty()) {
                object6 = new a(((DialogWrapper)object4), a0, i2, layoutDirection0) {
                    final DialogWrapper $dialog;
                    final LayoutDirection $layoutDirection;
                    final a $onDismissRequest;
                    final i $properties;

                    {
                        this.$dialog = dialogWrapper0;
                        this.$onDismissRequest = a0;
                        this.$properties = i0;
                        this.$layoutDirection = layoutDirection0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$dialog.updateParameters(this.$onDismissRequest, this.$properties, this.$layoutDirection);
                    }
                };
                s0.updateRememberedValue(object6);
            }
            EffectsKt.SideEffect(((a)object6), s0, 0);
            i1 = i2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            i1 = i0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, i1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final a $onDismissRequest;
                final i $properties;

                {
                    this.$onDismissRequest = a0;
                    this.$properties = i0;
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
                    AndroidDialog_androidKt.Dialog(this.$onDismissRequest, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1 extends Lambda implements a {
            public static final androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1 INSTANCE;

            static {
                androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1.INSTANCE = new androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1();
            }

            public androidx.compose.ui.window.AndroidDialog_androidKt.Dialog.dialogId.1() {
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

    public static final p access$Dialog$lambda$0(a2 a20) {
        return (p)a20.getValue();
    }

    public static final void access$DialogLayout(w w0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xB9CB0778);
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
            AndroidDialog_androidKt.DialogLayout.1 androidDialog_androidKt$DialogLayout$10 = AndroidDialog_androidKt.DialogLayout.1.INSTANCE;
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = g.Companion;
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
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, androidDialog_androidKt$DialogLayout$10, f1.getSetMeasurePolicy());
            Updater.set-impl(o2, f0, f1.getSetResolvedCompositionLocals());
            p p1 = f1.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            p0.invoke(((s)o1), ((int)(((v2 >> 3 & 14 | 0x180 | v2 << 3 & 0x70) << 6 & 0x380 | 6) >> 6 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AndroidDialog_androidKt.DialogLayout.2(w0, p0, v, v1));
        }
    }
}

