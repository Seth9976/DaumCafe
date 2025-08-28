package androidx.compose.foundation.text.input.internal;

import O7.f;
import U7.a;
import androidx.compose.foundation.text.input.d;
import androidx.compose.foundation.text.input.i;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.l;
import androidx.compose.foundation.text.input.u;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.text.i0;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class TransformedTextFieldState {
    public static final int $stable;
    public final u a;
    public d b;
    public final p c;
    public final a2 d;
    public final D0 e;
    public static final F0 f;

    static {
        TransformedTextFieldState.f = new F0(null);
    }

    public TransformedTextFieldState(u u0, d d0, p p0, i i0) {
        super();
        this.a = u0;
        this.b = d0;
        this.c = p0;
        this.d = p0 == null ? null : N1.derivedStateOf(new a(p0) {
            final p $transformation;

            {
                TransformedTextFieldState.this = transformedTextFieldState0;
                this.$transformation = p0;
                super(0);
            }

            public final G0 invoke() {
                l l0;
                F0 f00 = TransformedTextFieldState.access$getCompanion$p();
                a2 a20 = TransformedTextFieldState.access$getOutputTransformedText$p(TransformedTextFieldState.this);
                if(a20 == null) {
                    l0 = TransformedTextFieldState.access$getTextFieldState$p(TransformedTextFieldState.this).getValue$foundation_release();
                }
                else {
                    G0 g00 = (G0)a20.getValue();
                    if(g00 == null) {
                        l0 = TransformedTextFieldState.access$getTextFieldState$p(TransformedTextFieldState.this).getValue$foundation_release();
                    }
                    else {
                        l0 = g00.getText();
                        if(l0 == null) {
                            l0 = TransformedTextFieldState.access$getTextFieldState$p(TransformedTextFieldState.this).getValue$foundation_release();
                        }
                    }
                }
                h0 h00 = TransformedTextFieldState.this.getSelectionWedgeAffinity();
                return F0.access$calculateTransformedText(f00, l0, this.$transformation, h00);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.e = S1.mutableStateOf$default(new h0(WedgeAffinity.Start), null, 2, null);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text/input/internal/G0;", "invoke", "()Landroidx/compose/foundation/text/input/internal/G0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.input.internal.TransformedTextFieldState.outputTransformedText.1.1 extends Lambda implements a {
            final i $transformation;

            public androidx.compose.foundation.text.input.internal.TransformedTextFieldState.outputTransformedText.1.1(TransformedTextFieldState transformedTextFieldState0, i i0) {
                TransformedTextFieldState.this = transformedTextFieldState0;
                super(0);
            }

            public final G0 invoke() {
                return F0.access$calculateTransformedText(TransformedTextFieldState.access$getCompanion$p(), TransformedTextFieldState.access$getTextFieldState$p(TransformedTextFieldState.this).getValue$foundation_release(), null, TransformedTextFieldState.this.getSelectionWedgeAffinity());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public TransformedTextFieldState(u u0, d d0, p p0, i i0, int v, s s0) {
        if((v & 2) != 0) {
            d0 = null;
        }
        if((v & 4) != 0) {
            p0 = null;
        }
        if((v & 8) != 0) {
            i0 = null;
        }
        this(u0, d0, p0, i0);
    }

    public static final F0 access$getCompanion$p() {
        return TransformedTextFieldState.f;
    }

    public static final a2 access$getOutputTransformedText$p(TransformedTextFieldState transformedTextFieldState0) {
        transformedTextFieldState0.getClass();
        return null;
    }

    public final void collapseSelectionToEnd() {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        f0.setSelection(androidx.compose.ui.text.h0.getEnd-impl(f0.getSelection-d9O1mEE()), androidx.compose.ui.text.h0.getEnd-impl(f0.getSelection-d9O1mEE()));
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final void collapseSelectionToMax() {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        f0.setSelection(androidx.compose.ui.text.h0.getMax-impl(f0.getSelection-d9O1mEE()), androidx.compose.ui.text.h0.getMax-impl(f0.getSelection-d9O1mEE()));
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final Object collectImeNotifications(androidx.compose.foundation.text.input.s s0, kotlin.coroutines.d d0) {
        androidx.compose.foundation.text.input.internal.TransformedTextFieldState.collectImeNotifications.1 transformedTextFieldState$collectImeNotifications$10;
        if(d0 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState.collectImeNotifications.1) {
            transformedTextFieldState$collectImeNotifications$10 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.collectImeNotifications.1)d0;
            int v = transformedTextFieldState$collectImeNotifications$10.label;
            if((v & 0x80000000) == 0) {
                transformedTextFieldState$collectImeNotifications$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        TransformedTextFieldState.this = transformedTextFieldState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TransformedTextFieldState.this.collectImeNotifications(null, this);
                    }
                };
            }
            else {
                transformedTextFieldState$collectImeNotifications$10.label = v ^ 0x80000000;
            }
        }
        else {
            transformedTextFieldState$collectImeNotifications$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    TransformedTextFieldState.this = transformedTextFieldState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TransformedTextFieldState.this.collectImeNotifications(null, this);
                }
            };
        }
        Object object0 = transformedTextFieldState$collectImeNotifications$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(transformedTextFieldState$collectImeNotifications$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                transformedTextFieldState$collectImeNotifications$10.L$0 = this;
                transformedTextFieldState$collectImeNotifications$10.L$1 = s0;
                transformedTextFieldState$collectImeNotifications$10.label = 1;
                kotlinx.coroutines.s s1 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(transformedTextFieldState$collectImeNotifications$10), 1);
                s1.initCancellability();
                this.a.addNotifyImeListener$foundation_release(s0);
                s1.invokeOnCancellation(new U7.l(s0) {
                    final androidx.compose.foundation.text.input.s $notifyImeListener;

                    {
                        TransformedTextFieldState.this = transformedTextFieldState0;
                        this.$notifyImeListener = s0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        TransformedTextFieldState.this.a.removeNotifyImeListener$foundation_release(this.$notifyImeListener);
                    }
                });
                Object object2 = s1.getResult();
                if(object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(transformedTextFieldState$collectImeNotifications$10);
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                androidx.compose.foundation.text.input.s s2 = (androidx.compose.foundation.text.input.s)transformedTextFieldState$collectImeNotifications$10.L$1;
                TransformedTextFieldState transformedTextFieldState0 = (TransformedTextFieldState)transformedTextFieldState$collectImeNotifications$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }

    public final void deleteSelectedText() {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        f0.delete(androidx.compose.ui.text.h0.getMin-impl(f0.getSelection-d9O1mEE()), androidx.compose.ui.text.h0.getMax-impl(f0.getSelection-d9O1mEE()));
        f0.setSelection(androidx.compose.ui.text.h0.getMin-impl(f0.getSelection-d9O1mEE()), androidx.compose.ui.text.h0.getMin-impl(f0.getSelection-d9O1mEE()));
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.NeverMerge);
    }

    public final void editUntransformedTextAsUser(boolean z, U7.l l0) {
        u u0 = this.a;
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(u0.getMainBuffer$foundation_release());
        u.access$commitEditAsUser(u0, this.b, z, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public static void editUntransformedTextAsUser$default(TransformedTextFieldState transformedTextFieldState0, boolean z, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        u u0 = transformedTextFieldState0.a;
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(u0.getMainBuffer$foundation_release());
        u.access$commitEditAsUser(u0, transformedTextFieldState0.b, z, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TransformedTextFieldState)) {
            return false;
        }
        if(!A.areEqual(this.a, ((TransformedTextFieldState)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.c, ((TransformedTextFieldState)object0).c)) {
            return false;
        }
        ((TransformedTextFieldState)object0).getClass();
        return A.areEqual(null, null);
    }

    public final l getOutputText() {
        return this.getUntransformedText();
    }

    public final h0 getSelectionWedgeAffinity() {
        return (h0)this.e.getValue();
    }

    public final l getUntransformedText() {
        return this.a.getValue$foundation_release();
    }

    public final l getVisualText() {
        a2 a20 = this.d;
        if(a20 != null) {
            G0 g00 = (G0)a20.getValue();
            if(g00 != null) {
                l l0 = g00.getText();
                return l0 == null ? this.getOutputText() : l0;
            }
        }
        return this.getOutputText();
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.c == null ? v * 961 : (v * 0x1F + this.c.hashCode()) * 0x1F;
    }

    public final void highlightCharsIn-7RAjNK8(int v, long v1) {
        long v2 = this.mapFromTransformed-GEjPoXI(v1);
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        this.a.getMainBuffer$foundation_release().setHighlight-K7f2yys(v, androidx.compose.ui.text.h0.getStart-impl(v2), androidx.compose.ui.text.h0.getEnd-impl(v2));
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final long mapFromTransformed--jx7JFs(int v) {
        a2 a20 = this.d;
        if(a20 != null) {
            G0 g00 = (G0)a20.getValue();
            if(g00 != null) {
                b0 b00 = g00.getOffsetMapping();
                return b00 == null ? i0.TextRange(v) : b00.mapFromDest--jx7JFs(v);
            }
        }
        return i0.TextRange(v);
    }

    public final long mapFromTransformed-GEjPoXI(long v) {
        a2 a20 = this.d;
        if(a20 != null) {
            G0 g00 = (G0)a20.getValue();
            if(g00 != null) {
                b0 b00 = g00.getOffsetMapping();
                return b00 == null ? v : F0.access$mapFromTransformed-xdX6-G0(TransformedTextFieldState.f, v, b00);
            }
        }
        return v;
    }

    public final long mapToTransformed--jx7JFs(int v) {
        b0 b00;
        a2 a20 = this.d;
        if(a20 == null) {
            b00 = null;
        }
        else {
            G0 g00 = (G0)a20.getValue();
            b00 = g00 == null ? null : g00.getOffsetMapping();
        }
        long v1 = i0.TextRange(v);
        if(b00 != null) {
            h0 h00 = this.getSelectionWedgeAffinity();
            return F0.access$mapToTransformed-XGyztTk(TransformedTextFieldState.f, v1, b00, h00);
        }
        return v1;
    }

    public final long mapToTransformed-GEjPoXI(long v) {
        b0 b00;
        a2 a20 = this.d;
        if(a20 == null) {
            b00 = null;
        }
        else {
            G0 g00 = (G0)a20.getValue();
            b00 = g00 == null ? null : g00.getOffsetMapping();
        }
        if(b00 != null) {
            h0 h00 = this.getSelectionWedgeAffinity();
            return F0.access$mapToTransformed-XGyztTk(TransformedTextFieldState.f, v, b00, h00);
        }
        return v;
    }

    public final void placeCursorBeforeCharAt(int v) {
        this.selectCharsIn-5zc-tL8(i0.TextRange(v));
    }

    public final void redo() {
        this.a.getUndoState().redo();
    }

    public final void replaceAll(CharSequence charSequence0) {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        D.deleteAll(f0);
        D.commitText(f0, charSequence0.toString(), 1);
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final void replaceSelectedText(CharSequence charSequence0, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior0) {
        d d0 = this.b;
        u u0 = this.a;
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = u0.getMainBuffer$foundation_release();
        if(z) {
            f0.commitComposition();
        }
        long v = f0.getSelection-d9O1mEE();
        f0.replace(androidx.compose.ui.text.h0.getMin-impl(v), androidx.compose.ui.text.h0.getMax-impl(v), charSequence0);
        int v1 = androidx.compose.ui.text.h0.getMin-impl(v);
        int v2 = charSequence0.length();
        f0.setSelection(v2 + v1, v2 + v1);
        u.access$commitEditAsUser(u0, d0, true, textFieldEditUndoBehavior0);
    }

    public static void replaceSelectedText$default(TransformedTextFieldState transformedTextFieldState0, CharSequence charSequence0, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior0, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            textFieldEditUndoBehavior0 = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        transformedTextFieldState0.replaceSelectedText(charSequence0, z, textFieldEditUndoBehavior0);
    }

    public final void replaceText-M8tDOmk(CharSequence charSequence0, long v, TextFieldEditUndoBehavior textFieldEditUndoBehavior0, boolean z) {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        long v1 = this.mapFromTransformed-GEjPoXI(v);
        f0.replace(androidx.compose.ui.text.h0.getMin-impl(v1), androidx.compose.ui.text.h0.getMax-impl(v1), charSequence0);
        int v2 = androidx.compose.ui.text.h0.getMin-impl(v1);
        int v3 = charSequence0.length();
        f0.setSelection(v3 + v2, v3 + v2);
        u.access$commitEditAsUser(this.a, d0, z, textFieldEditUndoBehavior0);
    }

    public static void replaceText-M8tDOmk$default(TransformedTextFieldState transformedTextFieldState0, CharSequence charSequence0, long v, TextFieldEditUndoBehavior textFieldEditUndoBehavior0, boolean z, int v1, Object object0) {
        if((v1 & 4) != 0) {
            textFieldEditUndoBehavior0 = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        if((v1 & 8) != 0) {
            z = true;
        }
        transformedTextFieldState0.replaceText-M8tDOmk(charSequence0, v, textFieldEditUndoBehavior0, z);
    }

    public final void selectAll() {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        F f0 = this.a.getMainBuffer$foundation_release();
        f0.setSelection(0, f0.getLength());
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final void selectCharsIn-5zc-tL8(long v) {
        this.selectUntransformedCharsIn-5zc-tL8(this.mapFromTransformed-GEjPoXI(v));
    }

    public final void selectUntransformedCharsIn-5zc-tL8(long v) {
        d d0 = this.b;
        this.a.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        this.a.getMainBuffer$foundation_release().setSelection(androidx.compose.ui.text.h0.getStart-impl(v), androidx.compose.ui.text.h0.getEnd-impl(v));
        u.access$commitEditAsUser(this.a, d0, true, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    public final void setSelectionWedgeAffinity(h0 h00) {
        this.e.setValue(h00);
    }

    @Override
    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.a + ", outputTransformation=null, outputTransformedText=null, codepointTransformation=" + this.c + ", codepointTransformedText=" + this.d + ", outputText=\"" + this.getOutputText() + "\", visualText=\"" + this.getVisualText() + "\")";
    }

    public final void undo() {
        this.a.getUndoState().undo();
    }

    public final void update(d d0) {
        this.b = d0;
    }
}

