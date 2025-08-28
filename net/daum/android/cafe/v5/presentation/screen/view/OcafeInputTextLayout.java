package net.daum.android.cafe.v5.presentation.screen.view;

import Ib.J2;
import U7.a;
import U7.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter.LengthFilter;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.S;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.retrofit.n;
import xd.t;
import y7.c;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\b\b\u0001\u0010\u001D\u001A\u00020\u0007J\u000E\u0010\u001E\u001A\u00020\u001A2\u0006\u0010\u001F\u001A\u00020\u0015J\u0006\u0010 \u001A\u00020\u0017J\u000E\u0010!\u001A\u00020\u001A2\u0006\u0010\"\u001A\u00020\u0007J\u000E\u0010#\u001A\u00020\u001A2\u0006\u0010$\u001A\u00020\u0007J\u000E\u0010%\u001A\u00020\u001A2\u0006\u0010$\u001A\u00020\u0007J\u0012\u0010&\u001A\u00020\u001A2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0002J\u0018\u0010)\u001A\u00020\u001A2\u0006\u0010*\u001A\u00020\u00172\b\b\u0002\u0010+\u001A\u00020,J$\u0010-\u001A\u00020\u001A2\b\b\u0001\u0010.\u001A\u00020\u00072\b\b\u0003\u0010/\u001A\u00020\u00072\b\b\u0002\u00100\u001A\u00020,J\"\u0010-\u001A\u00020\u001A2\u0006\u0010*\u001A\u00020\u00172\b\b\u0003\u0010/\u001A\u00020\u00072\b\b\u0002\u00100\u001A\u00020,J\u0006\u00101\u001A\u00020\u001AJ\u0006\u00102\u001A\u00020\u001AJ\u0010\u00103\u001A\u00020\u001A2\b\b\u0001\u0010.\u001A\u00020\u0007J\u000E\u00104\u001A\u00020\u001A2\u0006\u00105\u001A\u00020\u0017J\u000E\u00103\u001A\u00020\u001A2\u0006\u0010*\u001A\u00020\u0017J\u0010\u00106\u001A\u00020\u001A2\b\b\u0001\u0010/\u001A\u00020\u0007J\u001C\u00107\u001A\u00020\u001A2\u0014\u00108\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u001A09JF\u0010:\u001A\b\u0012\u0004\u0012\u00020<0;2\b\b\u0002\u0010=\u001A\u00020>2\u0016\b\u0002\u0010?\u001A\u0010\u0012\u0004\u0012\u00020\u001A\u0018\u00010@j\u0004\u0018\u0001`A2\u0016\b\u0002\u0010B\u001A\u0010\u0012\u0004\u0012\u00020\u001A\u0018\u00010@j\u0004\u0018\u0001`AJ\u0018\u0010C\u001A\u00020\u001A2\b\b\u0001\u0010D\u001A\u00020\u00072\u0006\u0010E\u001A\u00020FJ\u000E\u0010G\u001A\u00020\u001A2\u0006\u0010H\u001A\u00020,J\u000E\u0010I\u001A\u00020\u001A2\u0006\u0010J\u001A\u00020KJ\u000E\u0010L\u001A\u00020\u001A2\u0006\u0010J\u001A\u00020KJ\u0006\u0010M\u001A\u00020\u001AR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0014\u0010\u000E\u001A\u00020\u000F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u000E\u0010\u0012\u001A\u00020\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006O"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeInputTextLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/LayoutOcafeInputTextBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/LayoutOcafeInputTextBinding;", "etInput", "Landroid/widget/EditText;", "getEtInput", "()Landroid/widget/EditText;", "maxCount", "inputFilters", "", "Landroid/text/InputFilter;", "rememberDescText", "", "rememberDescColor", "setEditTextConfig", "", "textSizeSp", "", "textColorRes", "addFilter", "inputFilter", "getInputText", "setMaxInputCount", "count", "setMaxInputLines", "lines", "setMaxInputHeightWithLines", "applyLimitCount", "editable", "Landroid/text/Editable;", "setText", "text", "withSelectionLast", "", "setDesc", "resText", "resColor", "rememberValue", "enableWebLinkUrls", "clearDesc", "setHint", "setEditContentDescription", "description", "setHintTextColor", "doAfterTextChanged", "action", "Lkotlin/Function1;", "onTextChangedWithDebounce", "Lio/reactivex/Observable;", "", "timeOutMillis", "", "doOnStart", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "doOnEnd", "setBtnExtra", "drawableResId", "onClickListener", "Landroid/view/View$OnClickListener;", "setBtnExtraEnabled", "isEnabled", "showKeyboard", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "hideKeyboard", "setDisabledEnter", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeInputTextLayout extends ConstraintLayout {
    public static final int $stable;
    public static final h Companion;
    public final J2 b;
    public int c;
    public final ArrayList d;
    public String e;
    public int f;
    public static final Regex g;

    static {
        OcafeInputTextLayout.Companion = new h(null);
        OcafeInputTextLayout.$stable = 8;
        OcafeInputTextLayout.g = new Regex("^[a-zA-Zㄱ-ㅎ가-힣]+$");
    }

    public OcafeInputTextLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OcafeInputTextLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OcafeInputTextLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        J2 j20 = J2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(j20, "inflate(...)");
        this.b = j20;
        this.d = new ArrayList();
        this.e = "";
    }

    public OcafeInputTextLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static final void access$applyLimitCount(OcafeInputTextLayout ocafeInputTextLayout0, Editable editable0) {
        ocafeInputTextLayout0.getClass();
        String s = String.valueOf(String.valueOf(editable0).length());
        ForegroundColorSpan foregroundColorSpan0 = new ForegroundColorSpan(u0.h.getColor(ocafeInputTextLayout0.getContext(), Q0.type_red));
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder(s + "/" + ocafeInputTextLayout0.c);
        spannableStringBuilder0.setSpan(foregroundColorSpan0, 0, s.length(), 33);
        String s1 = ocafeInputTextLayout0.getContext().getString(Z0.acc_input_text_max_count_info, new Object[]{spannableStringBuilder0});
        ocafeInputTextLayout0.b.tvInputCount.setContentDescription(s1);
        ocafeInputTextLayout0.b.tvInputCount.setText(spannableStringBuilder0);
    }

    public static final Regex access$getREGEX_KO_EN$cp() {
        return OcafeInputTextLayout.g;
    }

    public final void addFilter(InputFilter inputFilter0) {
        A.checkNotNullParameter(inputFilter0, "inputFilter");
        this.d.add(inputFilter0);
        InputFilter[] arr_inputFilter = (InputFilter[])this.d.toArray(new InputFilter[0]);
        this.b.etInput.setFilters(arr_inputFilter);
    }

    public static void c(OcafeInputTextLayout ocafeInputTextLayout0, InputMethodManager inputMethodManager0) {
        ocafeInputTextLayout0.getEtInput().requestFocus();
        inputMethodManager0.showSoftInput(ocafeInputTextLayout0.getEtInput(), 1);
    }

    public final void clearDesc() {
        J2 j20 = this.b;
        j20.tvDescForInput.setText(this.e);
        if(this.f != 0) {
            int v = u0.h.getColor(this.getContext(), this.f);
            j20.tvDescForInput.setTextColor(v);
        }
    }

    public final void doAfterTextChanged(l l0) {
        A.checkNotNullParameter(l0, "action");
        A.checkNotNullExpressionValue(this.b.etInput, "etInput");
        i i0 = new i(l0);
        this.b.etInput.addTextChangedListener(i0);
    }

    public final void enableWebLinkUrls() {
        J2 j20 = this.b;
        if(j20.etInput.getAutoLinkMask() != 1) {
            j20.etInput.setLinksClickable(true);
            j20.etInput.setAutoLinkMask(1);
            MovementMethod movementMethod0 = LinkMovementMethod.getInstance();
            j20.etInput.setMovementMethod(movementMethod0);
            A.checkNotNullExpressionValue(j20.etInput, "etInput");
            j j0 = new j(this);
            j20.etInput.addTextChangedListener(j0);
        }
    }

    public final J2 getBinding() {
        return this.b;
    }

    private final EditText getEtInput() {
        A.checkNotNullExpressionValue(this.b.etInput, "etInput");
        return this.b.etInput;
    }

    public final String getInputText() {
        return this.b.etInput.getText().toString();
    }

    public final void hideKeyboard(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "inputManager");
        inputMethodManager0.hideSoftInputFromWindow(this.getEtInput().getWindowToken(), 0);
    }

    public final v7.A onTextChangedWithDebounce(long v, a a0, a a1) {
        A.checkNotNullExpressionValue(this.b.etInput, "etInput");
        v7.A a2 = Ub.a.textChangesDistinct(this.b.etInput).doOnEach(new n(new S(a0, 15), 5)).debounce(v, TimeUnit.MILLISECONDS).doOnEach(new n(new S(a1, 16), 6)).subscribeOn(c.mainThread()).observeOn(c.mainThread());
        A.checkNotNullExpressionValue(a2, "observeOn(...)");
        return a2;
    }

    public static v7.A onTextChangedWithDebounce$default(OcafeInputTextLayout ocafeInputTextLayout0, long v, a a0, a a1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 500L;
        }
        if((v1 & 2) != 0) {
            a0 = null;
        }
        if((v1 & 4) != 0) {
            a1 = null;
        }
        return ocafeInputTextLayout0.onTextChangedWithDebounce(v, a0, a1);
    }

    public final void setBtnExtra(int v, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        ViewKt.setVisible(this.b.btnExtra);
        Drawable drawable0 = m.a.getDrawable(this.b.btnExtra.getContext(), v);
        this.b.btnExtra.setImageDrawable(drawable0);
        this.b.btnExtra.setOnClickListener(view$OnClickListener0);
    }

    public final void setBtnExtraEnabled(boolean z) {
        this.b.btnExtra.setEnabled(z);
    }

    public final void setDesc(int v, int v1, boolean z) {
        String s = this.getContext().getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.setDesc(s, v1, z);
    }

    public final void setDesc(String s, int v, boolean z) {
        A.checkNotNullParameter(s, "text");
        this.b.tvDescForInput.setText(s);
        int v1 = u0.h.getColor(this.getContext(), v);
        this.b.tvDescForInput.setTextColor(v1);
        if(z) {
            this.e = s;
            this.f = v;
        }
    }

    public static void setDesc$default(OcafeInputTextLayout ocafeInputTextLayout0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = Q0.type_3;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        ocafeInputTextLayout0.setDesc(v, v1, z);
    }

    public static void setDesc$default(OcafeInputTextLayout ocafeInputTextLayout0, String s, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = Q0.type_1;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        ocafeInputTextLayout0.setDesc(s, v, z);
    }

    public final void setDisabledEnter() {
        this.getEtInput().setRawInputType(1);
        this.getEtInput().setImeOptions(6);
    }

    public final void setEditContentDescription(String s) {
        A.checkNotNullParameter(s, "description");
        this.b.etInput.setContentDescription(s);
    }

    public final void setEditTextConfig(float f, int v) {
        this.b.etInput.setTextSize(2, f);
        int v1 = u0.h.getColor(this.getContext(), v);
        this.b.etInput.setTextColor(v1);
    }

    public final void setHint(int v) {
        this.b.etInput.setHint(v);
    }

    public final void setHint(String s) {
        A.checkNotNullParameter(s, "text");
        this.b.etInput.setHint(s);
    }

    public final void setHintTextColor(int v) {
        int v1 = u0.h.getColor(this.getContext(), v);
        this.b.etInput.setHintTextColor(v1);
    }

    public final void setMaxInputCount(int v) {
        this.c = v;
        if(v > 0) {
            com.kakao.kandinsky.core.filter.gl.a a0 = new com.kakao.kandinsky.core.filter.gl.a(new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(9), 4);
            this.d.removeIf(a0);
            InputFilter.LengthFilter inputFilter$LengthFilter0 = new InputFilter.LengthFilter(this.c);
            this.d.add(inputFilter$LengthFilter0);
            InputFilter[] arr_inputFilter = (InputFilter[])this.d.toArray(new InputFilter[0]);
            this.b.etInput.setFilters(arr_inputFilter);
            A.checkNotNullExpressionValue(this.b.etInput, "etInput");
            k k0 = new k(this);
            this.b.etInput.addTextChangedListener(k0);
        }
    }

    public final void setMaxInputHeightWithLines(int v) {
        this.setMaxInputLines(0x7FFFFFFF);
        this.b.etInput.setVerticalScrollBarEnabled(true);
        int v1 = this.b.etInput.getLineHeight();
        this.b.etInput.setMaxHeight(v1 * v);
    }

    public final void setMaxInputLines(int v) {
        this.b.etInput.setSingleLine(v <= 1);
        com.kakao.kandinsky.core.filter.gl.a a0 = new com.kakao.kandinsky.core.filter.gl.a(new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(8), 3);
        this.d.removeIf(a0);
        t t0 = new t(v);
        this.d.add(t0);
        InputFilter[] arr_inputFilter = (InputFilter[])this.d.toArray(new InputFilter[0]);
        this.b.etInput.setFilters(arr_inputFilter);
    }

    public final void setText(String s, boolean z) {
        A.checkNotNullParameter(s, "text");
        J2 j20 = this.b;
        j20.etInput.setText(s);
        if(z) {
            j20.etInput.setSelection(s.length());
        }
    }

    public static void setText$default(OcafeInputTextLayout ocafeInputTextLayout0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        ocafeInputTextLayout0.setText(s, z);
    }

    public final void showKeyboard(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "inputManager");
        this.getEtInput().postDelayed(new com.kakao.keditor.widget.extention.a(18, this, inputMethodManager0), 100L);
    }
}

