package net.daum.android.cafe.v5.presentation.screen.view;

import U7.l;
import U7.p;
import Vc.W;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.text.D;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.k0;
import androidx.room.S;
import g0.F;
import io.reactivex.subjects.f;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.external.retrofit.n;
import net.daum.android.cafe.v5.presentation.screen.composable.common.y;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.w;
import ud.i;
import y7.c;

public final class OcafeInputTextLayoutComposeView extends a {
    public static final int $stable = 8;
    public final D0 A;
    public final D0 B;
    public final f C;
    public l D;
    public final Context j;
    public final D0 k;
    public final D0 l;
    public final D0 m;
    public final D0 n;
    public final D0 o;
    public final D0 p;
    public Pair q;
    public final D0 r;
    public final D0 s;
    public View.OnClickListener t;
    public final SnapshotStateList u;
    public final D0 v;
    public final D0 w;
    public final D0 x;
    public final D0 y;
    public final D0 z;

    public OcafeInputTextLayoutComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OcafeInputTextLayoutComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OcafeInputTextLayoutComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = context0;
        this.k = S1.mutableStateOf$default(new Y("", 0L, null, 6, null), null, 2, null);
        this.l = S1.mutableStateOf$default(k0.copy-p1EtxEg$default(k0.Companion.getDefault(), e0.Color(context0.getColor(Q0.type_1)), F.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), null, 2, null);
        this.m = S1.mutableStateOf$default("", null, 2, null);
        this.n = S1.mutableStateOf$default(k0.copy-p1EtxEg$default(k0.Companion.getDefault(), e0.Color(context0.getColor(Q0.type_4)), F.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), null, 2, null);
        this.o = S1.mutableStateOf$default("", null, 2, null);
        this.p = S1.mutableStateOf$default(k0.copy-p1EtxEg$default(k0.Companion.getDefault(), e0.Color(context0.getColor(Q0.type_1)), F.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), null, 2, null);
        this.q = new Pair(this.getDestValue(), this.getDestTextStyle());
        this.r = S1.mutableStateOf$default(null, null, 2, null);
        this.s = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.u = N1.mutableStateListOf();
        this.v = S1.mutableStateOf$default(0, null, 2, null);
        this.w = S1.mutableStateOf$default(1, null, 2, null);
        this.x = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.y = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.z = S1.mutableStateOf$default(new FocusRequester(), null, 2, null);
        this.A = S1.mutableStateOf$default(D.Companion.getDefault(), null, 2, null);
        this.B = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        f f0 = f.create();
        A.checkNotNullExpressionValue(f0, "create(...)");
        this.C = f0;
    }

    public OcafeInputTextLayoutComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(1109014605);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            r1 r10 = (r1)((androidx.compose.runtime.s)o1).consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
            L l0 = L.INSTANCE;
            boolean z = ((androidx.compose.runtime.s)o1).changedInstance(this);
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new m(this, 0);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(l0, ((l)object0), ((androidx.compose.runtime.s)o1), 6);
            Boolean boolean0 = Boolean.valueOf(this.getShowKeyboard());
            boolean z1 = ((androidx.compose.runtime.s)o1).changed(r10);
            boolean z2 = ((androidx.compose.runtime.s)o1).changedInstance(this);
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(this, null) {
                    final r1 $keyboardController;
                    int label;

                    {
                        this.$keyboardController = r10;
                        OcafeInputTextLayoutComposeView.this = ocafeInputTextLayoutComposeView0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayoutComposeView.Content.2.1(this.$keyboardController, OcafeInputTextLayoutComposeView.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayoutComposeView.Content.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(this.$keyboardController != null) {
                            if(OcafeInputTextLayoutComposeView.this.getShowKeyboard()) {
                                ((A0)this.$keyboardController).show();
                                return L.INSTANCE;
                            }
                            ((A0)this.$keyboardController).hide();
                        }
                        return L.INSTANCE;
                    }
                };
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(boolean0, ((p)object1), ((androidx.compose.runtime.s)o1), 0);
            i.CafeTheme(false, false, b.rememberComposableLambda(-341420852, true, new net.daum.android.cafe.v5.presentation.screen.view.l(this, 2), ((androidx.compose.runtime.s)o1), 54), ((androidx.compose.runtime.s)o1), 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 11));
        }
    }

    public final void addFilter(w w0) {
        A.checkNotNullParameter(w0, "textFieldFilter");
        this.u.add(w0);
    }

    public static L c(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, Y y0) {
        A.checkNotNullParameter(y0, "newValue");
        ocafeInputTextLayoutComposeView0.setInputText(y0);
        l l0 = ocafeInputTextLayoutComposeView0.D;
        if(l0 != null) {
            l0.invoke(y0.getText());
        }
        String s = y0.getText();
        ocafeInputTextLayoutComposeView0.C.onNext(s);
        return L.INSTANCE;
    }

    public final void clearDesc() {
        this.setDestValue(((String)this.q.getFirst()));
        this.setDestTextStyle(((k0)this.q.getSecond()));
    }

    public static L d(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, o o0, int v) {
        androidx.compose.runtime.internal.a a0;
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        androidx.compose.ui.w w0 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null), 18.0f, 24.0f, 18.0f, 0.0f, 8, null);
        Y y0 = ocafeInputTextLayoutComposeView0.getInputText();
        k0 k00 = ocafeInputTextLayoutComposeView0.getInputTextStyle();
        FocusRequester focusRequester0 = ocafeInputTextLayoutComposeView0.getFocusRequester();
        D d0 = ocafeInputTextLayoutComposeView0.getKeyboardOptions();
        int v1 = ocafeInputTextLayoutComposeView0.getMaxCount();
        int v2 = ocafeInputTextLayoutComposeView0.getMaxLines();
        boolean z = ocafeInputTextLayoutComposeView0.getScrollEnabled();
        boolean z1 = ocafeInputTextLayoutComposeView0.getWebLinksClickable();
        y y1 = ocafeInputTextLayoutComposeView0.getExtraButtonImage();
        if(y1 == null) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0xD1387E54);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            a0 = null;
        }
        else {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0xD1387E55);
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xD363600F, true, new W(12, y1, ocafeInputTextLayoutComposeView0), ((androidx.compose.runtime.s)o0), 54);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            a0 = a1;
        }
        boolean z2 = ((androidx.compose.runtime.s)o0).changedInstance(ocafeInputTextLayoutComposeView0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z2 || object0 == o.Companion.getEmpty()) {
            object0 = new m(ocafeInputTextLayoutComposeView0, 1);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        androidx.compose.runtime.internal.a a2 = b.rememberComposableLambda(0x38597191, true, new net.daum.android.cafe.v5.presentation.screen.view.l(ocafeInputTextLayoutComposeView0, 0), ((androidx.compose.runtime.s)o0), 54);
        androidx.compose.runtime.internal.a a3 = b.rememberComposableLambda(0x998E4FAE, true, new net.daum.android.cafe.v5.presentation.screen.view.l(ocafeInputTextLayoutComposeView0, 1), ((androidx.compose.runtime.s)o0), 54);
        OcafeInputTextLayoutKt.OcafeInputTextLayout(w0, y0, ((l)object0), k00, focusRequester0, d0, v1, v2, ocafeInputTextLayoutComposeView0.u, false, z, z1, a2, null, a0, a3, ((androidx.compose.runtime.s)o0), 6, 0x30180, 0x2200);
        return L.INSTANCE;
    }

    public final void doAfterTextChanged(l l0) {
        A.checkNotNullParameter(l0, "action");
        this.D = l0;
    }

    public static L e(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g(ocafeInputTextLayoutComposeView0.getHintText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ocafeInputTextLayoutComposeView0.getHintTextStyle(), o0, 0, 0, 0xFFFE);
        return L.INSTANCE;
    }

    public final void enableWebLinkUrls() {
        this.setWebLinksClickable(true);
    }

    public static L f(y y0, OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, X0 x00, o o0, int v) {
        A.checkNotNullParameter(x00, "$this$let");
        if((v & 17) == 16 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        boolean z = ocafeInputTextLayoutComposeView0.getExtraButtonEnabled();
        boolean z1 = ((androidx.compose.runtime.s)o0).changedInstance(ocafeInputTextLayoutComposeView0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d(ocafeInputTextLayoutComposeView0, 7);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        net.daum.android.cafe.v5.presentation.screen.composable.common.D.CafeImageButton(null, y0, z, "", ((U7.a)object0), ((androidx.compose.runtime.s)o0), 0xC00, 1);
        return L.INSTANCE;
    }

    public static L g(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g(ocafeInputTextLayoutComposeView0.getDestValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ocafeInputTextLayoutComposeView0.getDestTextStyle(), o0, 0, 0, 0xFFFE);
        return L.INSTANCE;
    }

    private final k0 getDestTextStyle() {
        return (k0)this.p.getValue();
    }

    private final String getDestValue() {
        return (String)this.o.getValue();
    }

    private final boolean getExtraButtonEnabled() {
        return ((Boolean)this.s.getValue()).booleanValue();
    }

    private final y getExtraButtonImage() {
        return (y)this.r.getValue();
    }

    private final FocusRequester getFocusRequester() {
        return (FocusRequester)this.z.getValue();
    }

    private final String getHintText() {
        return (String)this.m.getValue();
    }

    private final k0 getHintTextStyle() {
        return (k0)this.n.getValue();
    }

    private final Y getInputText() {
        return (Y)this.k.getValue();
    }

    public final String getInputText() {
        return this.getInputText().getText();
    }

    private final k0 getInputTextStyle() {
        return (k0)this.l.getValue();
    }

    private final D getKeyboardOptions() {
        return (D)this.A.getValue();
    }

    private final int getMaxCount() {
        return ((Number)this.v.getValue()).intValue();
    }

    private final int getMaxLines() {
        return ((Number)this.w.getValue()).intValue();
    }

    private final boolean getScrollEnabled() {
        return ((Boolean)this.x.getValue()).booleanValue();
    }

    private final boolean getShowKeyboard() {
        return ((Boolean)this.B.getValue()).booleanValue();
    }

    private final boolean getWebLinksClickable() {
        return ((Boolean)this.y.getValue()).booleanValue();
    }

    public static void h(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0) {
        ocafeInputTextLayoutComposeView0.getFocusRequester().requestFocus();
        ocafeInputTextLayoutComposeView0.setShowKeyboard(true);
    }

    public final void hideKeyboard(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "inputManager");
        this.setShowKeyboard(false);
    }

    public final v7.A onTextChangedWithDebounce(long v, U7.a a0, U7.a a1) {
        v7.A a2 = this.C.distinct().doOnEach(new n(new S(a0, 17), 7)).debounce(v, TimeUnit.MILLISECONDS).doOnEach(new n(new S(a1, 18), 8)).subscribeOn(c.mainThread()).observeOn(c.mainThread());
        A.checkNotNullExpressionValue(a2, "observeOn(...)");
        return a2;
    }

    public static v7.A onTextChangedWithDebounce$default(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, long v, U7.a a0, U7.a a1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 500L;
        }
        if((v1 & 2) != 0) {
            a0 = null;
        }
        if((v1 & 4) != 0) {
            a1 = null;
        }
        return ocafeInputTextLayoutComposeView0.onTextChangedWithDebounce(v, a0, a1);
    }

    public final void setBtnExtra(int v, int v1, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        this.setExtraButtonImage(new y(v, v1));
        this.t = view$OnClickListener0;
    }

    public final void setBtnExtraEnabled(boolean z) {
        this.setExtraButtonEnabled(z);
    }

    public final void setDesc(int v, int v1, boolean z) {
        String s = this.j.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.setDesc(s, v1, z);
    }

    public final void setDesc(String s, int v, boolean z) {
        A.checkNotNullParameter(s, "text");
        k0 k00 = k0.copy-p1EtxEg$default(this.getDestTextStyle(), e0.Color(this.j.getColor(v)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null);
        this.setDestValue(s);
        this.setDestTextStyle(k00);
        if(z) {
            this.q = new Pair(s, k00);
        }
    }

    public static void setDesc$default(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = Q0.type_1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        ocafeInputTextLayoutComposeView0.setDesc(v, v1, z);
    }

    public static void setDesc$default(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, String s, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = Q0.type_1;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        ocafeInputTextLayoutComposeView0.setDesc(s, v, z);
    }

    private final void setDestTextStyle(k0 k00) {
        this.p.setValue(k00);
    }

    private final void setDestValue(String s) {
        this.o.setValue(s);
    }

    public final void setDisabledEnter() {
        this.setKeyboardOptions(D.copy-INvB4aQ$default(D.Companion.getDefault(), 0, null, C.Companion.getText-PjHm6EE(), t.Companion.getDone-eUduSuo(), null, null, null, 0x73, null));
    }

    public final void setEditTextConfig(float f, int v) {
        this.setInputTextStyle(k0.copy-p1EtxEg$default(this.getInputTextStyle(), e0.Color(this.j.getColor(v)), F.getSp(f), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null));
    }

    private final void setExtraButtonEnabled(boolean z) {
        this.s.setValue(Boolean.valueOf(z));
    }

    private final void setExtraButtonImage(y y0) {
        this.r.setValue(y0);
    }

    public final void setHint(int v) {
        String s = this.j.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.setHint(s);
    }

    public final void setHint(String s) {
        A.checkNotNullParameter(s, "text");
        this.setHintText(s);
    }

    private final void setHintText(String s) {
        this.m.setValue(s);
    }

    public final void setHintTextColor(int v) {
        this.setHintTextStyle(k0.copy-p1EtxEg$default(this.getHintTextStyle(), e0.Color(this.j.getColor(v)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
    }

    private final void setHintTextStyle(k0 k00) {
        this.n.setValue(k00);
    }

    private final void setInputText(Y y0) {
        this.k.setValue(y0);
    }

    private final void setInputTextStyle(k0 k00) {
        this.l.setValue(k00);
    }

    private final void setKeyboardOptions(D d0) {
        this.A.setValue(d0);
    }

    private final void setMaxCount(int v) {
        this.v.setValue(v);
    }

    public final void setMaxInputCount(int v) {
        this.setMaxCount(v);
    }

    public final void setMaxInputHeightWithLines(int v) {
        this.setScrollEnabled(true);
        this.setMaxLines(v);
    }

    public final void setMaxInputLines(int v) {
        this.setMaxLines(v);
    }

    private final void setMaxLines(int v) {
        this.w.setValue(v);
    }

    private final void setScrollEnabled(boolean z) {
        this.x.setValue(Boolean.valueOf(z));
    }

    private final void setShowKeyboard(boolean z) {
        this.B.setValue(Boolean.valueOf(z));
    }

    public final void setText(String s, boolean z) {
        A.checkNotNullParameter(s, "text");
        this.setInputText(new Y(s, (z ? i0.TextRange(s.length()) : h0.Companion.getZero-d9O1mEE()), null, 4, null));
    }

    public static void setText$default(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        ocafeInputTextLayoutComposeView0.setText(s, z);
    }

    private final void setWebLinksClickable(boolean z) {
        this.y.setValue(Boolean.valueOf(z));
    }

    public final void showKeyboard(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "inputManager");
        this.postDelayed(new gb.m(this, 15), 100L);
    }
}

