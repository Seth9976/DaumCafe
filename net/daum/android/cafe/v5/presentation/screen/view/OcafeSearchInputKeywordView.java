package net.daum.android.cafe.v5.presentation.screen.view;

import D6.h;
import Ib.t3;
import U7.a;
import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.c;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u000E\u001A\u00020\u000FJ$\u0010\u0018\u001A\u00020\u00172\u001C\u0010\u0019\u001A\u0018\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u00170\u001Aj\b\u0012\u0004\u0012\u00020\u000F`\u001BJ\u0014\u0010\u001C\u001A\u00020\u00172\f\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00170\u001EJ\u0014\u0010\u001F\u001A\u00020\u00172\f\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00170\u001EJ)\u0010 \u001A\u00020\u00172!\u0010\u001D\u001A\u001D\u0012\u0013\u0012\u00110\u000F¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u000E\u0012\u0004\u0012\u00020\u00170\u001AJ\u0006\u0010#\u001A\u00020\u0017R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u000E\u001A\u00020\u000F8F¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001A\u00020\u00138F¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeSearchInputKeywordView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ViewOcafeSearchInputKeywordBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ViewOcafeSearchInputKeywordBinding;", "keyword", "", "getKeyword", "()Ljava/lang/String;", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setKeyword", "", "setOnChangedKeyword", "keywordChanged", "Lkotlin/Function1;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "doAfterTextChanged", "action", "Lkotlin/Function0;", "onClearText", "onSearch", "Lkotlin/ParameterName;", "name", "moveCursorToEnd", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchInputKeywordView extends FrameLayout {
    public static final int $stable = 8;
    public final t3 b;

    public OcafeSearchInputKeywordView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OcafeSearchInputKeywordView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OcafeSearchInputKeywordView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        t3 t30 = t3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(t30, "inflate(...)");
        this.b = t30;
        this.getEditText().addTextChangedListener(new y(this));
        this.getEditText().setOnKeyListener(new u());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public OcafeSearchInputKeywordView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void doAfterTextChanged(a a0) {
        A.checkNotNullParameter(a0, "action");
        this.getEditText().addTextChangedListener(new x(a0));
    }

    public final t3 getBinding() {
        return this.b;
    }

    public final EditText getEditText() {
        A.checkNotNullExpressionValue(this.b.etSearchInput, "etSearchInput");
        return this.b.etSearchInput;
    }

    public final String getKeyword() {
        return T.trim(this.b.etSearchInput.getText().toString()).toString();
    }

    public final void moveCursorToEnd() {
        this.getEditText().setSelection(this.getEditText().getText().length());
        this.getEditText().requestFocus();
    }

    public final void onClearText(a a0) {
        A.checkNotNullParameter(a0, "action");
        w w0 = new w(a0, 0);
        this.b.cetSearchInput.setCustomClearButtonClickListener(w0);
    }

    public final void onSearch(l l0) {
        A.checkNotNullParameter(l0, "action");
        this.getEditText().setOnEditorActionListener(new v(l0, this));
        A.checkNotNullExpressionValue(this.b.btnSearchInput, "btnSearchInput");
        j j0 = new j(4, l0, this);
        ViewKt.onClick$default(this.b.btnSearchInput, 0L, 0, false, false, false, j0, 0x1F, null);
    }

    public final void setKeyword(String s) {
        A.checkNotNullParameter(s, "keyword");
        this.getEditText().setText(s);
    }

    public final void setOnChangedKeyword(l l0) {
        A.checkNotNullParameter(l0, "keywordChanged");
        this.getEditText().setOnTouchListener(new h(1, l0, this));
        c c0 = new c(l0, 1);
        this.b.cetSearchInput.setCustomClearButtonClickListener(c0);
    }
}

