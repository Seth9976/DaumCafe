package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager.LayoutParams;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.A;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.p1;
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
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.google.common.base.z;
import java.util.UUID;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class ModalBottomSheet_androidKt {
    @f
    public static final void ModalBottomSheet-dYc4hso(a a0, w w0, SheetState sheetState0, float f, w1 w10, long v, long v1, float f1, long v2, p p0, p1 p10, i1 i10, q q0, o o0, int v3, int v4, int v5) {
        long v15;
        float f3;
        long v14;
        w w2;
        i1 i11;
        p1 p11;
        p p1;
        long v13;
        w1 w11;
        float f2;
        SheetState sheetState1;
        long v19;
        float f5;
        int v18;
        int v17;
        i1 i12;
        p1 p12;
        p p2;
        long v16;
        w1 w12;
        float f4;
        SheetState sheetState2;
        p1 p13;
        long v21;
        float f7;
        long v20;
        w w4;
        int v11;
        int v10;
        int v9;
        int v8;
        long v7;
        w w1;
        int v6;
        o o1 = ((s)o0).startRestartGroup(0x385187DE);
        if((v5 & 1) == 0) {
            v6 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
            w1 = w0;
        }
        else if((v3 & 0x30) == 0) {
            w1 = w0;
            v6 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x180) == 0) {
            v6 |= ((v5 & 4) != 0 || !((s)o1).changed(sheetState0) ? 0x80 : 0x100);
        }
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v6 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v6 |= ((v5 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v3) == 0) {
            if((v5 & 0x20) == 0) {
                v7 = v;
                v8 = ((s)o1).changed(v7) ? 0x20000 : 0x10000;
            }
            else {
                v7 = v;
                v8 = 0x10000;
            }
            v6 |= v8;
        }
        else {
            v7 = v;
        }
        if((0x180000 & v3) == 0) {
            if((v5 & 0x40) == 0) {
                v9 = v6;
                v10 = ((s)o1).changed(v1) ? 0x100000 : 0x80000;
            }
            else {
                v9 = v6;
                v10 = 0x80000;
            }
            v11 = v9 | v10;
        }
        else {
            v11 = v6;
        }
        if((v5 & 0x80) != 0) {
            v11 |= 0xC00000;
        }
        else if((0xC00000 & v3) == 0) {
            v11 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v3) == 0) {
            v11 |= ((v5 & 0x100) != 0 || !((s)o1).changed(v2) ? 0x2000000 : 0x4000000);
        }
        if((v5 & 0x200) != 0) {
            v11 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v11 |= (((s)o1).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        int v12 = (v4 & 6) == 0 ? ((v5 & 0x400) != 0 || !((s)o1).changed(p10) ? 2 : 4) | v4 : v4;
        if((v5 & 0x800) != 0) {
            v12 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v12 |= (((s)o1).changed(i10) ? 0x20 : 16);
        }
        if((v5 & 0x1000) != 0) {
            v12 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v12 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((306783379 & v11) != 306783378 || (v12 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v5 & 2) == 0 ? w1 : w.Companion;
                if((v5 & 4) == 0) {
                    w4 = w3;
                    sheetState2 = sheetState0;
                }
                else {
                    w4 = w3;
                    sheetState2 = ModalBottomSheetKt.rememberModalBottomSheetState(false, null, ((s)o1), 0, 3);
                    v11 &= -897;
                }
                f4 = (v5 & 8) == 0 ? f : BottomSheetDefaults.INSTANCE.getSheetMaxWidth-D9Ej5fM();
                if((v5 & 16) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = BottomSheetDefaults.INSTANCE.getExpandedShape(((s)o1), 6);
                    v11 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) != 0) {
                    v7 = BottomSheetDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                    v11 &= 0xFFF8FFFF;
                }
                if((v5 & 0x40) == 0) {
                    v20 = v1;
                }
                else {
                    v20 = I.contentColorFor-ek8zF_U(v7, ((s)o1), v11 >> 15 & 14);
                    v11 &= 0xFFC7FFFF;
                }
                float f6 = (v5 & 0x80) == 0 ? f1 : 0.0f;
                if((v5 & 0x100) == 0) {
                    f7 = f6;
                    v21 = v2;
                }
                else {
                    f7 = f6;
                    v21 = BottomSheetDefaults.INSTANCE.getScrimColor(((s)o1), 6);
                    v11 &= 0xF1FFFFFF;
                }
                p p3 = (v5 & 0x200) == 0 ? p0 : Q.INSTANCE.getLambda-1$material3_release();
                if((v5 & 0x400) == 0) {
                    p13 = p10;
                }
                else {
                    p13 = BottomSheetDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                    v12 &= -15;
                }
                if((v5 & 0x800) == 0) {
                    w1 = w4;
                    i12 = i10;
                    p2 = p3;
                    p12 = p13;
                    v17 = v12;
                    v18 = v11;
                }
                else {
                    w1 = w4;
                    p2 = p3;
                    p12 = p13;
                    v17 = v12;
                    v18 = v11;
                    i12 = b1.INSTANCE.getProperties();
                }
                v16 = v20;
                v19 = v21;
                f5 = f7;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v5 & 4) != 0) {
                    v11 &= -897;
                }
                if((v5 & 16) != 0) {
                    v11 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) != 0) {
                    v11 &= 0xFFF8FFFF;
                }
                if((v5 & 0x40) != 0) {
                    v11 &= 0xFFC7FFFF;
                }
                if((v5 & 0x100) != 0) {
                    v11 &= 0xF1FFFFFF;
                }
                if((v5 & 0x400) != 0) {
                    v12 &= -15;
                }
                sheetState2 = sheetState0;
                f4 = f;
                w12 = w10;
                v16 = v1;
                p2 = p0;
                p12 = p10;
                i12 = i10;
                v17 = v12;
                v18 = v11;
                f5 = f1;
                v19 = v2;
            }
            ((s)o1).endDefaults();
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(a0, w1, sheetState2, f4, w12, v7, v16, f5, v19, p2, new p(p12) {
                final p1 $windowInsets;

                {
                    this.$windowInsets = p10;
                    super(2);
                }

                public final p1 invoke(o o0, int v) {
                    ((s)o0).startReplaceGroup(-2061903609);
                    ((s)o0).endReplaceGroup();
                    return this.$windowInsets;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((o)object0), ((Number)object1).intValue());
                }
            }, i12, q0, ((s)o1), v18 & 0x7FFFFFFE, v17 & 0x3F0, 0);
            p11 = p12;
            p1 = p2;
            i11 = i12;
            f3 = f5;
            sheetState1 = sheetState2;
            v14 = v7;
            v15 = v19;
            f2 = f4;
            w11 = w12;
            v13 = v16;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            sheetState1 = sheetState0;
            f2 = f;
            w11 = w10;
            v13 = v1;
            p1 = p0;
            p11 = p10;
            i11 = i10;
            w2 = w1;
            v14 = v7;
            f3 = f1;
            v15 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, sheetState1, f2, w11, v14, v13, f3, v15, p1, p11, i11, q0, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final p $dragHandle;
                final w $modifier;
                final a $onDismissRequest;
                final i1 $properties;
                final long $scrimColor;
                final w1 $shape;
                final float $sheetMaxWidth;
                final SheetState $sheetState;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$sheetState = sheetState0;
                    this.$sheetMaxWidth = f;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$tonalElevation = f1;
                    this.$scrimColor = v2;
                    this.$dragHandle = p0;
                    this.$windowInsets = p10;
                    this.$properties = i10;
                    this.$content = q0;
                    this.$$changed = v3;
                    this.$$changed1 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ModalBottomSheet_androidKt.ModalBottomSheet-dYc4hso(this.$onDismissRequest, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$scrimColor, this.$dragHandle, this.$windowInsets, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void ModalBottomSheetDialog(a a0, i1 i10, Animatable animatable0, p p0, o o0, int v) {
        s s0;
        int v5;
        int v4;
        LayoutDirection layoutDirection0;
        Object object5;
        o o1 = ((s)o0).startRestartGroup(0x4ACD0B82);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(i10) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((v & 0x200) == 0 ? ((s)o1).changed(animatable0) : ((s)o1).changedInstance(animatable0)) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object object1 = ((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            Object object2 = ((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection());
            v v2 = k.rememberCompositionContext(((s)o1), 0);
            a2 a20 = N1.rememberUpdatedState(p0, ((s)o1), v1 >> 9 & 14);
            UUID uUID0 = (UUID)RememberSaveableKt.rememberSaveable(new Object[0], null, null, androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1.INSTANCE, ((s)o1), 0xC00, 6);
            Object object3 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object3 == n0.getEmpty()) {
                object3 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v3 = ((androidx.compose.runtime.I)object3).getCoroutineScope();
            boolean z = A.isSystemInDarkTheme(((s)o1), 0);
            boolean z1 = ((s)o1).changed(((View)object0));
            boolean z2 = ((s)o1).changed(((g0.e)object1));
            Object object4 = ((s)o1).rememberedValue();
            if((z1 | z2) != 0 || object4 == n0.getEmpty()) {
                layoutDirection0 = (LayoutDirection)object2;
                s0 = (s)o1;
                v4 = v1;
                object5 = new ModalBottomSheetDialogWrapper(a0, i10, ((View)object0), ((LayoutDirection)object2), ((g0.e)object1), uUID0, animatable0, v3, z);
                v5 = 1;
                ((ModalBottomSheetDialogWrapper)object5).setContent(v2, b.composableLambdaInstance(-1560960657, true, new p(a20) {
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
                        w w0 = androidx.compose.ui.semantics.q.semantics$default(w.Companion, false, androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1.INSTANCE, 1, null);
                        a2 a20 = this.$currentContent$delegate;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                        androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
                        o o1 = Updater.constructor-impl(((s)o0));
                        p p0 = z.e(f1, o1, n00, o1, f0);
                        if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                            z.w(v1, ((s)o1), v1, p0);
                        }
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        ModalBottomSheet_androidKt.access$ModalBottomSheetDialog$lambda$0(a20).invoke(((s)o0), 0);
                        ((s)o0).endNode();

                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        final class androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1 extends Lambda implements l {
                            public static final androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1 INSTANCE;

                            static {
                                androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1.INSTANCE = new androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1();
                            }

                            public androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialog.1.1.1.1() {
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
                s0.updateRememberedValue(object5);
            }
            else {
                object5 = object4;
                layoutDirection0 = (LayoutDirection)object2;
                v4 = v1;
                v5 = 1;
                s0 = (s)o1;
            }
            boolean z3 = s0.changedInstance(((ModalBottomSheetDialogWrapper)object5));
            Object object6 = s0.rememberedValue();
            if(z3 || object6 == n0.getEmpty()) {
                object6 = new l(((ModalBottomSheetDialogWrapper)object5)) {
                    final ModalBottomSheetDialogWrapper $dialog;

                    {
                        this.$dialog = modalBottomSheetDialogWrapper0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$dialog.show();
                        return new j1(this.$dialog);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object6);
            }
            EffectsKt.DisposableEffect(((ModalBottomSheetDialogWrapper)object5), ((l)object6), s0, 0);
            boolean z4 = s0.changedInstance(((ModalBottomSheetDialogWrapper)object5));
            if((v4 & 0x70) != 0x20) {
                v5 = 0;
            }
            boolean z5 = s0.changed(layoutDirection0);
            Object object7 = s0.rememberedValue();
            if((z4 | (v4 & 14) == 4 | v5 | z5) != 0 || object7 == n0.getEmpty()) {
                object7 = new a(((ModalBottomSheetDialogWrapper)object5), a0, i10, layoutDirection0) {
                    final ModalBottomSheetDialogWrapper $dialog;
                    final LayoutDirection $layoutDirection;
                    final a $onDismissRequest;
                    final i1 $properties;

                    {
                        this.$dialog = modalBottomSheetDialogWrapper0;
                        this.$onDismissRequest = a0;
                        this.$properties = i10;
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
                s0.updateRememberedValue(object7);
            }
            EffectsKt.SideEffect(((a)object7), s0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, i10, animatable0, p0, v) {
                final int $$changed;
                final p $content;
                final a $onDismissRequest;
                final Animatable $predictiveBackProgress;
                final i1 $properties;

                {
                    this.$onDismissRequest = a0;
                    this.$properties = i10;
                    this.$predictiveBackProgress = animatable0;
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
                    ModalBottomSheet_androidKt.ModalBottomSheetDialog(this.$onDismissRequest, this.$properties, this.$predictiveBackProgress, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1 extends Lambda implements a {
            public static final androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1 INSTANCE;

            static {
                androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1.INSTANCE = new androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1();
            }

            public androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog.dialogId.1() {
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

    public static final p access$ModalBottomSheetDialog$lambda$0(a2 a20) {
        return (p)a20.getValue();
    }

    public static final boolean access$shouldApplySecureFlag(SecureFlagPolicy secureFlagPolicy0, boolean z) {
        switch(k1.$EnumSwitchMapping$0[secureFlagPolicy0.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            case 3: {
                return z;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final boolean isFlagSecureEnabled(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getRootView().getLayoutParams();
        WindowManager.LayoutParams windowManager$LayoutParams0 = viewGroup$LayoutParams0 instanceof WindowManager.LayoutParams ? ((WindowManager.LayoutParams)viewGroup$LayoutParams0) : null;
        return windowManager$LayoutParams0 != null && (windowManager$LayoutParams0.flags & 0x2000) != 0;
    }
}

