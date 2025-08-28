package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.d0;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.u;
import androidx.compose.foundation.text.input.w;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.text.V;
import androidx.compose.ui.text.X;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.W;
import androidx.compose.ui.text.input.b;
import androidx.compose.ui.text.input.g;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.text.A;
import kotlin.text.Regex;
import kotlin.text.x;

public final class HandwritingGestureApi34 {
    public static final int $stable;
    public static final HandwritingGestureApi34 INSTANCE;

    static {
        HandwritingGestureApi34.INSTANCE = new HandwritingGestureApi34();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private final void A(TransformedTextFieldState transformedTextFieldState0, SelectGesture selectGesture0, TextLayoutState textLayoutState0) {
        HandwritingGestureApi34.c(transformedTextFieldState0, N.access$getRangeForScreenRect-OH9lIzo(textLayoutState0, k1.toComposeRect(v.d(selectGesture0)), this.D(v.b(selectGesture0)), X.Companion.getContainsCenter()), w.Companion.getHandwritingSelectPreview-s-xJuwY());
    }

    private final void B(LegacyTextFieldState legacyTextFieldState0, SelectRangeGesture selectRangeGesture0, TextFieldSelectionManager textFieldSelectionManager0) {
        if(textFieldSelectionManager0 != null) {
            textFieldSelectionManager0.setSelectionPreviewHighlight-5zc-tL8$foundation_release(N.access$getRangeForScreenRects-O048IG0(legacyTextFieldState0, k1.toComposeRect(v.e(selectRangeGesture0)), k1.toComposeRect(v.r(selectRangeGesture0)), this.D(K.c(selectRangeGesture0)), X.Companion.getContainsCenter()));
        }
    }

    private final void C(TransformedTextFieldState transformedTextFieldState0, SelectRangeGesture selectRangeGesture0, TextLayoutState textLayoutState0) {
        HandwritingGestureApi34.c(transformedTextFieldState0, N.access$getRangeForScreenRects-O048IG0(textLayoutState0, k1.toComposeRect(v.e(selectRangeGesture0)), k1.toComposeRect(v.r(selectRangeGesture0)), this.D(K.c(selectRangeGesture0)), X.Companion.getContainsCenter()), w.Companion.getHandwritingSelectPreview-s-xJuwY());
    }

    private final int D(int v) {
        switch(v) {
            case 1: {
                return V.Companion.getWord-DRrd7Zo();
            }
            case 2: {
                return V.Companion.getCharacter-DRrd7Zo();
            }
            default: {
                return V.Companion.getCharacter-DRrd7Zo();
            }
        }
    }

    private final int a(TransformedTextFieldState transformedTextFieldState0, HandwritingGesture handwritingGesture0) {
        u u0 = TransformedTextFieldState.access$getTextFieldState$p(transformedTextFieldState0);
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        u0.getMainBuffer$foundation_release().clearHighlight();
        u.access$commitEditAsUser(u0, TransformedTextFieldState.access$getInputTransformation$p(transformedTextFieldState0), true, TextFieldEditUndoBehavior.MergeIfPossible);
        String s = K.t(handwritingGesture0);
        if(s == null) {
            return 3;
        }
        TransformedTextFieldState.replaceSelectedText$default(transformedTextFieldState0, s, true, null, 4, null);
        return 5;
    }

    private final int b(HandwritingGesture handwritingGesture0, l l0) {
        String s = K.t(handwritingGesture0);
        if(s == null) {
            return 3;
        }
        l0.invoke(new b(s, 1));
        return 5;
    }

    public static void c(TransformedTextFieldState transformedTextFieldState0, long v, int v1) {
        if(h0.getCollapsed-impl(v)) {
            u u0 = TransformedTextFieldState.access$getTextFieldState$p(transformedTextFieldState0);
            u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
            u0.getMainBuffer$foundation_release().clearHighlight();
            u.access$commitEditAsUser(u0, TransformedTextFieldState.access$getInputTransformation$p(transformedTextFieldState0), true, TextFieldEditUndoBehavior.MergeIfPossible);
            return;
        }
        transformedTextFieldState0.highlightCharsIn-7RAjNK8(v1, v);
    }

    private final int d(LegacyTextFieldState legacyTextFieldState0, DeleteGesture deleteGesture0, i i0, l l0) {
        int v = this.D(v.a(deleteGesture0));
        long v1 = N.access$getRangeForScreenRect-OH9lIzo(legacyTextFieldState0, k1.toComposeRect(v.c(deleteGesture0)), v, X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v1)) {
            return HandwritingGestureApi34.INSTANCE.b(deleteGesture0, l0);
        }
        this.i(v1, i0, V.equals-impl0(v, V.Companion.getWord-DRrd7Zo()), l0);
        return 1;
    }

    private final int e(TransformedTextFieldState transformedTextFieldState0, DeleteGesture deleteGesture0, TextLayoutState textLayoutState0) {
        int v = this.D(v.a(deleteGesture0));
        long v1 = N.access$getRangeForScreenRect-OH9lIzo(textLayoutState0, k1.toComposeRect(v.c(deleteGesture0)), v, X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v1)) {
            return HandwritingGestureApi34.INSTANCE.a(transformedTextFieldState0, deleteGesture0);
        }
        this.h(transformedTextFieldState0, v1, V.equals-impl0(v, V.Companion.getWord-DRrd7Zo()));
        return 1;
    }

    private final int f(LegacyTextFieldState legacyTextFieldState0, DeleteRangeGesture deleteRangeGesture0, i i0, l l0) {
        int v = this.D(K.b(deleteRangeGesture0));
        long v1 = N.access$getRangeForScreenRects-O048IG0(legacyTextFieldState0, k1.toComposeRect(K.n(deleteRangeGesture0)), k1.toComposeRect(K.C(deleteRangeGesture0)), v, X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v1)) {
            return HandwritingGestureApi34.INSTANCE.b(deleteRangeGesture0, l0);
        }
        this.i(v1, i0, V.equals-impl0(v, V.Companion.getWord-DRrd7Zo()), l0);
        return 1;
    }

    private final int g(TransformedTextFieldState transformedTextFieldState0, DeleteRangeGesture deleteRangeGesture0, TextLayoutState textLayoutState0) {
        int v = this.D(K.b(deleteRangeGesture0));
        long v1 = N.access$getRangeForScreenRects-O048IG0(textLayoutState0, k1.toComposeRect(K.n(deleteRangeGesture0)), k1.toComposeRect(K.C(deleteRangeGesture0)), v, X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v1)) {
            return HandwritingGestureApi34.INSTANCE.a(transformedTextFieldState0, deleteRangeGesture0);
        }
        this.h(transformedTextFieldState0, v1, V.equals-impl0(v, V.Companion.getWord-DRrd7Zo()));
        return 1;
    }

    private final void h(TransformedTextFieldState transformedTextFieldState0, long v, boolean z) {
        if(z) {
            v = N.access$adjustHandwritingDeleteGestureRange-72CqOWE(v, transformedTextFieldState0.getVisualText());
        }
        TransformedTextFieldState.replaceText-M8tDOmk$default(transformedTextFieldState0, "", v, null, false, 12, null);
    }

    private final void i(long v, i i0, boolean z, l l0) {
        if(z) {
            v = N.access$adjustHandwritingDeleteGestureRange-72CqOWE(v, i0);
        }
        l0.invoke(N.access$compoundEditCommand(new androidx.compose.ui.text.input.i[]{new W(h0.getEnd-impl(v), h0.getEnd-impl(v)), new g(h0.getLength-impl(v), 0)}));
    }

    private final int j(LegacyTextFieldState legacyTextFieldState0, InsertGesture insertGesture0, F1 f10, l l0) {
        if(f10 == null) {
            return this.b(insertGesture0, l0);
        }
        int v = N.access$getOffsetForHandwritingGesture-d-4ec7I(legacyTextFieldState0, N.access$toOffset(K.k(insertGesture0)), f10);
        if(v != -1) {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 == null) {
                this.l(v, K.u(insertGesture0), l0);
                return 1;
            }
            a0 a00 = d00.getValue();
            if(a00 == null || !N.access$isBiDiBoundary(a00, v)) {
                this.l(v, K.u(insertGesture0), l0);
                return 1;
            }
        }
        return this.b(insertGesture0, l0);
    }

    private final int k(TransformedTextFieldState transformedTextFieldState0, InsertGesture insertGesture0, TextLayoutState textLayoutState0, F1 f10) {
        int v = N.access$getOffsetForHandwritingGesture-d-4ec7I(textLayoutState0, N.access$toOffset(K.k(insertGesture0)), f10);
        if(v == -1) {
            return this.a(transformedTextFieldState0, insertGesture0);
        }
        TransformedTextFieldState.replaceText-M8tDOmk$default(transformedTextFieldState0, K.u(insertGesture0), i0.TextRange(v), null, false, 12, null);
        return 1;
    }

    private final void l(int v, String s, l l0) {
        l0.invoke(N.access$compoundEditCommand(new androidx.compose.ui.text.input.i[]{new W(v, v), new b(s, 1)}));
    }

    private final int m(LegacyTextFieldState legacyTextFieldState0, JoinOrSplitGesture joinOrSplitGesture0, i i0, F1 f10, l l0) {
        if(f10 == null) {
            return this.b(joinOrSplitGesture0, l0);
        }
        int v = N.access$getOffsetForHandwritingGesture-d-4ec7I(legacyTextFieldState0, N.access$toOffset(K.l(joinOrSplitGesture0)), f10);
        if(v != -1) {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 == null) {
                goto label_8;
            }
            a0 a00 = d00.getValue();
            if(a00 == null || !N.access$isBiDiBoundary(a00, v)) {
            label_8:
                long v1 = N.access$rangeOfWhitespaces(i0, v);
                if(h0.getCollapsed-impl(v1)) {
                    this.l(h0.getStart-impl(v1), " ", l0);
                    return 1;
                }
                this.i(v1, i0, false, l0);
                return 1;
            }
        }
        return this.b(joinOrSplitGesture0, l0);
    }

    private final int n(TransformedTextFieldState transformedTextFieldState0, JoinOrSplitGesture joinOrSplitGesture0, TextLayoutState textLayoutState0, F1 f10) {
        if(transformedTextFieldState0.getOutputText() != transformedTextFieldState0.getUntransformedText()) {
            return 3;
        }
        int v = N.access$getOffsetForHandwritingGesture-d-4ec7I(textLayoutState0, N.access$toOffset(K.l(joinOrSplitGesture0)), f10);
        if(v != -1) {
            a0 a00 = textLayoutState0.getLayoutResult();
            if(a00 == null || !N.access$isBiDiBoundary(a00, v)) {
                long v1 = N.access$rangeOfWhitespaces(transformedTextFieldState0.getVisualText(), v);
                if(h0.getCollapsed-impl(v1)) {
                    TransformedTextFieldState.replaceText-M8tDOmk$default(transformedTextFieldState0, " ", v1, null, false, 12, null);
                    return 1;
                }
                this.h(transformedTextFieldState0, v1, false);
                return 1;
            }
        }
        return this.a(transformedTextFieldState0, joinOrSplitGesture0);
    }

    private final int o(LegacyTextFieldState legacyTextFieldState0, RemoveSpaceGesture removeSpaceGesture0, i i0, F1 f10, l l0) {
        d0 d00 = legacyTextFieldState0.getLayoutResult();
        long v = N.access$getRangeForRemoveSpaceGesture-5iVPX68((d00 == null ? null : d00.getValue()), N.access$toOffset(K.m(removeSpaceGesture0)), N.access$toOffset(K.B(removeSpaceGesture0)), legacyTextFieldState0.getLayoutCoordinates(), f10);
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.b(removeSpaceGesture0, l0);
        }
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = -1;
        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
        ref$IntRef1.element = -1;
        String s = i0.substring-FDrldGo(i0, v);
        String s1 = new Regex("\\s+").replace(s, new l(ref$IntRef1) {
            final Ref.IntRef $firstMatchStart;
            final Ref.IntRef $lastMatchEnd;

            {
                this.$firstMatchStart = ref$IntRef0;
                this.$lastMatchEnd = ref$IntRef1;
                super(1);
            }

            public final CharSequence invoke(x x0) {
                Ref.IntRef ref$IntRef0 = this.$firstMatchStart;
                if(ref$IntRef0.element == -1) {
                    ref$IntRef0.element = ((A)x0).getRange().getFirst();
                }
                this.$lastMatchEnd.element = ((A)x0).getRange().getLast() + 1;
                return "";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((x)object0));
            }
        });
        if(ref$IntRef0.element != -1 && ref$IntRef1.element != -1) {
            int v1 = h0.getStart-impl(v) + ref$IntRef0.element;
            int v2 = h0.getStart-impl(v) + ref$IntRef1.element;
            String s2 = s1.substring(ref$IntRef0.element, s1.length() - (h0.getLength-impl(v) - ref$IntRef1.element));
            kotlin.jvm.internal.A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
            l0.invoke(N.access$compoundEditCommand(new androidx.compose.ui.text.input.i[]{new W(v1, v2), new b(s2, 1)}));
            return 1;
        }
        return this.b(removeSpaceGesture0, l0);
    }

    private final int p(TransformedTextFieldState transformedTextFieldState0, RemoveSpaceGesture removeSpaceGesture0, TextLayoutState textLayoutState0, F1 f10) {
        long v = N.access$getRangeForRemoveSpaceGesture-5iVPX68(textLayoutState0.getLayoutResult(), N.access$toOffset(K.m(removeSpaceGesture0)), N.access$toOffset(K.B(removeSpaceGesture0)), textLayoutState0.getTextLayoutNodeCoordinates(), f10);
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.a(transformedTextFieldState0, removeSpaceGesture0);
        }
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = -1;
        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
        ref$IntRef1.element = -1;
        String s = i0.substring-FDrldGo(transformedTextFieldState0.getVisualText(), v);
        String s1 = new Regex("\\s+").replace(s, new l(ref$IntRef1) {
            final Ref.IntRef $firstMatchStart;
            final Ref.IntRef $lastMatchEnd;

            {
                this.$firstMatchStart = ref$IntRef0;
                this.$lastMatchEnd = ref$IntRef1;
                super(1);
            }

            public final CharSequence invoke(x x0) {
                Ref.IntRef ref$IntRef0 = this.$firstMatchStart;
                if(ref$IntRef0.element == -1) {
                    ref$IntRef0.element = ((A)x0).getRange().getFirst();
                }
                this.$lastMatchEnd.element = ((A)x0).getRange().getLast() + 1;
                return "";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((x)object0));
            }
        });
        if(ref$IntRef0.element != -1 && ref$IntRef1.element != -1) {
            long v1 = i0.TextRange(h0.getStart-impl(v) + ref$IntRef0.element, h0.getStart-impl(v) + ref$IntRef1.element);
            String s2 = s1.substring(ref$IntRef0.element, s1.length() - (h0.getLength-impl(v) - ref$IntRef1.element));
            kotlin.jvm.internal.A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
            TransformedTextFieldState.replaceText-M8tDOmk$default(transformedTextFieldState0, s2, v1, null, false, 12, null);
            return 1;
        }
        return this.a(transformedTextFieldState0, removeSpaceGesture0);
    }

    public final int performHandwritingGesture$foundation_release(LegacyTextFieldState legacyTextFieldState0, HandwritingGesture handwritingGesture0, TextFieldSelectionManager textFieldSelectionManager0, F1 f10, l l0) {
        Object object0;
        i i0 = legacyTextFieldState0.getUntransformedText();
        if(i0 == null) {
            return 3;
        }
        d0 d00 = legacyTextFieldState0.getLayoutResult();
        if(d00 == null) {
            object0 = null;
        }
        else {
            a0 a00 = d00.getValue();
            if(a00 == null) {
                object0 = null;
            }
            else {
                Z z0 = a00.getLayoutInput();
                object0 = z0 == null ? null : z0.getText();
            }
        }
        if(!kotlin.jvm.internal.A.areEqual(i0, object0)) {
            return 3;
        }
        if(K.z(handwritingGesture0)) {
            return this.q(legacyTextFieldState0, ((SelectGesture)handwritingGesture0), textFieldSelectionManager0, l0);
        }
        if(v.q(handwritingGesture0)) {
            return this.d(legacyTextFieldState0, ((DeleteGesture)handwritingGesture0), i0, l0);
        }
        if(v.u(handwritingGesture0)) {
            return this.s(legacyTextFieldState0, ((SelectRangeGesture)handwritingGesture0), textFieldSelectionManager0, l0);
        }
        if(v.w(handwritingGesture0)) {
            return this.f(legacyTextFieldState0, ((DeleteRangeGesture)handwritingGesture0), i0, l0);
        }
        if(v.C(handwritingGesture0)) {
            return this.m(legacyTextFieldState0, ((JoinOrSplitGesture)handwritingGesture0), i0, f10, l0);
        }
        if(v.y(handwritingGesture0)) {
            return this.j(legacyTextFieldState0, ((InsertGesture)handwritingGesture0), f10, l0);
        }
        return v.A(handwritingGesture0) ? this.o(legacyTextFieldState0, ((RemoveSpaceGesture)handwritingGesture0), i0, f10, l0) : 2;
    }

    public final int performHandwritingGesture$foundation_release(TransformedTextFieldState transformedTextFieldState0, HandwritingGesture handwritingGesture0, TextLayoutState textLayoutState0, F1 f10) {
        if(K.z(handwritingGesture0)) {
            return this.r(transformedTextFieldState0, ((SelectGesture)handwritingGesture0), textLayoutState0);
        }
        if(v.q(handwritingGesture0)) {
            return this.e(transformedTextFieldState0, ((DeleteGesture)handwritingGesture0), textLayoutState0);
        }
        if(v.u(handwritingGesture0)) {
            return this.t(transformedTextFieldState0, ((SelectRangeGesture)handwritingGesture0), textLayoutState0);
        }
        if(v.w(handwritingGesture0)) {
            return this.g(transformedTextFieldState0, ((DeleteRangeGesture)handwritingGesture0), textLayoutState0);
        }
        if(v.C(handwritingGesture0)) {
            return this.n(transformedTextFieldState0, ((JoinOrSplitGesture)handwritingGesture0), textLayoutState0, f10);
        }
        if(v.y(handwritingGesture0)) {
            return this.k(transformedTextFieldState0, ((InsertGesture)handwritingGesture0), textLayoutState0, f10);
        }
        return v.A(handwritingGesture0) ? this.p(transformedTextFieldState0, ((RemoveSpaceGesture)handwritingGesture0), textLayoutState0, f10) : 2;
    }

    public final boolean previewHandwritingGesture$foundation_release(LegacyTextFieldState legacyTextFieldState0, PreviewableHandwritingGesture previewableHandwritingGesture0, TextFieldSelectionManager textFieldSelectionManager0, CancellationSignal cancellationSignal0) {
        Object object0;
        i i0 = legacyTextFieldState0.getUntransformedText();
        if(i0 == null) {
            return false;
        }
        d0 d00 = legacyTextFieldState0.getLayoutResult();
        if(d00 == null) {
            object0 = null;
        }
        else {
            a0 a00 = d00.getValue();
            if(a00 == null) {
                object0 = null;
            }
            else {
                Z z0 = a00.getLayoutInput();
                object0 = z0 == null ? null : z0.getText();
            }
        }
        if(!kotlin.jvm.internal.A.areEqual(i0, object0)) {
            return false;
        }
        if(K.z(previewableHandwritingGesture0)) {
            this.z(legacyTextFieldState0, ((SelectGesture)previewableHandwritingGesture0), textFieldSelectionManager0);
        }
        else {
            if(v.q(previewableHandwritingGesture0)) {
                this.v(legacyTextFieldState0, ((DeleteGesture)previewableHandwritingGesture0), textFieldSelectionManager0);
                goto label_29;
            }
            if(v.u(previewableHandwritingGesture0)) {
                this.B(legacyTextFieldState0, ((SelectRangeGesture)previewableHandwritingGesture0), textFieldSelectionManager0);
            }
            else if(v.w(previewableHandwritingGesture0)) {
                this.x(legacyTextFieldState0, ((DeleteRangeGesture)previewableHandwritingGesture0), textFieldSelectionManager0);
            }
            else {
                return false;
            }
        }
    label_29:
        if(cancellationSignal0 != null) {
            cancellationSignal0.setOnCancelListener(new L(textFieldSelectionManager0, 0));
        }
        return true;
    }

    public final boolean previewHandwritingGesture$foundation_release(TransformedTextFieldState transformedTextFieldState0, PreviewableHandwritingGesture previewableHandwritingGesture0, TextLayoutState textLayoutState0, CancellationSignal cancellationSignal0) {
        if(K.z(previewableHandwritingGesture0)) {
            this.A(transformedTextFieldState0, ((SelectGesture)previewableHandwritingGesture0), textLayoutState0);
        }
        else {
            if(v.q(previewableHandwritingGesture0)) {
                this.w(transformedTextFieldState0, ((DeleteGesture)previewableHandwritingGesture0), textLayoutState0);
                goto label_11;
            }
            if(v.u(previewableHandwritingGesture0)) {
                this.C(transformedTextFieldState0, ((SelectRangeGesture)previewableHandwritingGesture0), textLayoutState0);
            }
            else if(v.w(previewableHandwritingGesture0)) {
                this.y(transformedTextFieldState0, ((DeleteRangeGesture)previewableHandwritingGesture0), textLayoutState0);
            }
            else {
                return false;
            }
        }
    label_11:
        if(cancellationSignal0 != null) {
            cancellationSignal0.setOnCancelListener(new L(transformedTextFieldState0, 1));
        }
        return true;
    }

    private final int q(LegacyTextFieldState legacyTextFieldState0, SelectGesture selectGesture0, TextFieldSelectionManager textFieldSelectionManager0, l l0) {
        long v = N.access$getRangeForScreenRect-OH9lIzo(legacyTextFieldState0, k1.toComposeRect(v.d(selectGesture0)), this.D(v.b(selectGesture0)), X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.b(selectGesture0, l0);
        }
        this.u(v, textFieldSelectionManager0, l0);
        return 1;
    }

    private final int r(TransformedTextFieldState transformedTextFieldState0, SelectGesture selectGesture0, TextLayoutState textLayoutState0) {
        long v = N.access$getRangeForScreenRect-OH9lIzo(textLayoutState0, k1.toComposeRect(v.d(selectGesture0)), this.D(v.b(selectGesture0)), X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.a(transformedTextFieldState0, selectGesture0);
        }
        transformedTextFieldState0.selectCharsIn-5zc-tL8(v);
        return 1;
    }

    private final int s(LegacyTextFieldState legacyTextFieldState0, SelectRangeGesture selectRangeGesture0, TextFieldSelectionManager textFieldSelectionManager0, l l0) {
        long v = N.access$getRangeForScreenRects-O048IG0(legacyTextFieldState0, k1.toComposeRect(v.e(selectRangeGesture0)), k1.toComposeRect(v.r(selectRangeGesture0)), this.D(K.c(selectRangeGesture0)), X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.b(selectRangeGesture0, l0);
        }
        this.u(v, textFieldSelectionManager0, l0);
        return 1;
    }

    private final int t(TransformedTextFieldState transformedTextFieldState0, SelectRangeGesture selectRangeGesture0, TextLayoutState textLayoutState0) {
        long v = N.access$getRangeForScreenRects-O048IG0(textLayoutState0, k1.toComposeRect(v.e(selectRangeGesture0)), k1.toComposeRect(v.r(selectRangeGesture0)), this.D(K.c(selectRangeGesture0)), X.Companion.getContainsCenter());
        if(h0.getCollapsed-impl(v)) {
            return HandwritingGestureApi34.INSTANCE.a(transformedTextFieldState0, selectRangeGesture0);
        }
        transformedTextFieldState0.selectCharsIn-5zc-tL8(v);
        return 1;
    }

    private final void u(long v, TextFieldSelectionManager textFieldSelectionManager0, l l0) {
        l0.invoke(new W(h0.getStart-impl(v), h0.getEnd-impl(v)));
        if(textFieldSelectionManager0 != null) {
            textFieldSelectionManager0.enterSelectionMode$foundation_release(true);
        }
    }

    private final void v(LegacyTextFieldState legacyTextFieldState0, DeleteGesture deleteGesture0, TextFieldSelectionManager textFieldSelectionManager0) {
        if(textFieldSelectionManager0 != null) {
            textFieldSelectionManager0.setDeletionPreviewHighlight-5zc-tL8$foundation_release(N.access$getRangeForScreenRect-OH9lIzo(legacyTextFieldState0, k1.toComposeRect(v.c(deleteGesture0)), this.D(v.a(deleteGesture0)), X.Companion.getContainsCenter()));
        }
    }

    private final void w(TransformedTextFieldState transformedTextFieldState0, DeleteGesture deleteGesture0, TextLayoutState textLayoutState0) {
        HandwritingGestureApi34.c(transformedTextFieldState0, N.access$getRangeForScreenRect-OH9lIzo(textLayoutState0, k1.toComposeRect(v.c(deleteGesture0)), this.D(v.a(deleteGesture0)), X.Companion.getContainsCenter()), w.Companion.getHandwritingDeletePreview-s-xJuwY());
    }

    private final void x(LegacyTextFieldState legacyTextFieldState0, DeleteRangeGesture deleteRangeGesture0, TextFieldSelectionManager textFieldSelectionManager0) {
        if(textFieldSelectionManager0 != null) {
            textFieldSelectionManager0.setDeletionPreviewHighlight-5zc-tL8$foundation_release(N.access$getRangeForScreenRects-O048IG0(legacyTextFieldState0, k1.toComposeRect(K.n(deleteRangeGesture0)), k1.toComposeRect(K.C(deleteRangeGesture0)), this.D(K.b(deleteRangeGesture0)), X.Companion.getContainsCenter()));
        }
    }

    private final void y(TransformedTextFieldState transformedTextFieldState0, DeleteRangeGesture deleteRangeGesture0, TextLayoutState textLayoutState0) {
        HandwritingGestureApi34.c(transformedTextFieldState0, N.access$getRangeForScreenRects-O048IG0(textLayoutState0, k1.toComposeRect(K.n(deleteRangeGesture0)), k1.toComposeRect(K.C(deleteRangeGesture0)), this.D(K.b(deleteRangeGesture0)), X.Companion.getContainsCenter()), w.Companion.getHandwritingDeletePreview-s-xJuwY());
    }

    private final void z(LegacyTextFieldState legacyTextFieldState0, SelectGesture selectGesture0, TextFieldSelectionManager textFieldSelectionManager0) {
        if(textFieldSelectionManager0 != null) {
            textFieldSelectionManager0.setSelectionPreviewHighlight-5zc-tL8$foundation_release(N.access$getRangeForScreenRect-OH9lIzo(legacyTextFieldState0, k1.toComposeRect(v.d(selectGesture0)), this.D(v.b(selectGesture0)), X.Companion.getContainsCenter()));
        }
    }
}

