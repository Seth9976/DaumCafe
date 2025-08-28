package net.daum.android.cafe.activity.search.view;

import Ib.Y0;
import Va.d;
import Va.e;
import Va.f;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.z;
import u0.h;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u0019\u001A\u00020\u0007H\u0002J0\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u001A\u001A\u00020\u00072\u0006\u0010\u001B\u001A\u00020\u00072\u0006\u0010\u001C\u001A\u00020\u001DH\u0002J\u0006\u0010\u001E\u001A\u00020\u0015J\u000E\u0010\u001F\u001A\u00020\u00152\u0006\u0010 \u001A\u00020\u0017J\u0016\u0010!\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\"\u001A\u00020#R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001C\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/activity/search/view/SearchErrorLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/FragmentSearchErrorLayoutBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentSearchErrorLayoutBinding;", "listener", "Lnet/daum/android/cafe/activity/search/view/SearchErrorLayout$Listener;", "getListener", "()Lnet/daum/android/cafe/activity/search/view/SearchErrorLayout$Listener;", "setListener", "(Lnet/daum/android/cafe/activity/search/view/SearchErrorLayout$Listener;)V", "showErrorLayout", "", "query", "", "drawableRes", "StringRes", "stringRes", "ButtonStringRes", "onClickListener", "Landroid/view/View$OnClickListener;", "hide", "showEmpty", "keyword", "show", "error", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "Listener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchErrorLayout extends FrameLayout {
    public static final int $stable = 8;
    public final Y0 b;
    public e c;

    public SearchErrorLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public SearchErrorLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public SearchErrorLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        Y0 y00 = Y0.inflate(LayoutInflater.from(context0), this, false);
        A.checkNotNullExpressionValue(y00, "inflate(...)");
        this.b = y00;
        this.addView(y00.getRoot(), new FrameLayout.LayoutParams(-1, -1));
    }

    public SearchErrorLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void a(int v, int v1, String s) {
        ViewKt.setVisible(this);
        ViewKt.setGone(this.b.tvErrorButton);
        this.b.ivErrorIcon.setImageResource(v);
        Spanned spanned0 = z.getTemplateMessage(this.getContext(), v1, new String[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), z.cutStringUpperCase2Byte(s, 42)});
        this.b.tvErrorText.setText(spanned0);
    }

    public final void b(String s, int v, int v1, int v2, View.OnClickListener view$OnClickListener0) {
        ViewKt.setVisible(this);
        this.b.ivErrorIcon.setImageResource(v);
        Spanned spanned0 = z.getTemplateMessage(this.getContext(), v1, new String[]{z.cutStringUpperCase2Byte(s, 42)});
        this.b.tvErrorText.setText(spanned0);
        ViewKt.setVisible(this.b.tvErrorButton);
        this.b.tvErrorButton.setText(v2);
        this.b.tvErrorButton.setOnClickListener(view$OnClickListener0);
    }

    public final Y0 getBinding() {
        return this.b;
    }

    public final e getListener() {
        return this.c;
    }

    public final void hide() {
        ViewKt.setGone(this);
    }

    public final void setListener(e e0) {
        this.c = e0;
    }

    public final void show(String s, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(searchResultErrorAcceptor$ErrorType0, "error");
        switch(f.$EnumSwitchMapping$0[searchResultErrorAcceptor$ErrorType0.ordinal()]) {
            case 1: {
                this.a(S0.ico_56_exception, searchResultErrorAcceptor$ErrorType0.getErrorCode().getMessage(), s);
                return;
            }
            case 2: {
                if(LoginFacade.INSTANCE.isLoggedIn()) {
                    this.b(s, S0.ico_56_exception, searchResultErrorAcceptor$ErrorType0.getErrorCode().getMessage(), Z0.Search_verification_btn, new d(this, 0));
                    return;
                }
                this.b(s, S0.ico_56_exception, Z0.Search_error_required_login, Z0.Search_login_btn, new d(this, 1));
                return;
            }
            case 3: {
                this.a(S0.ico_56_exception, searchResultErrorAcceptor$ErrorType0.getErrorCode().getMessage(), s);
                return;
            }
            case 4: {
                this.b(s, S0.ico_56_exception, Z0.Search_error_network_bad_html, Z0.error_button_bad_network, new d(this, 2));
                return;
            }
            case 5: {
                this.b(s, S0.ico_56_exception, Z0.Search_error_dao_exception, Z0.error_button_bad_network, new d(this, 3));
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void showEmpty(String s) {
        A.checkNotNullParameter(s, "keyword");
        this.a(S0.ico_56_search, Z0.Search_error_not_exist_result, s);
    }
}

