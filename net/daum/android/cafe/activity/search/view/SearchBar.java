package net.daum.android.cafe.activity.search.view;

import Ab.k;
import Cb.c;
import G9.f;
import Ib.y3;
import Va.a;
import Va.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout.LayoutParams;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001A\u00020\u0013H\u0002J\u000E\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\u0016J\u0006\u0010\u0019\u001A\u00020\u0013J\u0010\u0010\u001A\u001A\u00020\u00132\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CJ\b\u0010\u001D\u001A\u00020\u0013H\u0002J\b\u0010\u001E\u001A\u00020\u0013H\u0002J\u0010\u0010\u001F\u001A\u00020\u00132\u0006\u0010 \u001A\u00020\u0016H\u0002J\u0006\u0010!\u001A\u00020\u0013J\u0006\u0010\"\u001A\u00020\u0013J\u0006\u0010#\u001A\u00020\u0013J\b\u0010\'\u001A\u00020\u0016H\u0002R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u0018\u0010\u000E\u001A\u0004\u0018\u00010\u000F8BX\u0082\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0017\u001A\u00020\u00168F¢\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010$\u001A\u00020\u001C8F¢\u0006\u0006\u001A\u0004\b%\u0010&¨\u0006("}, d2 = {"Lnet/daum/android/cafe/activity/search/view/SearchBar;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ViewSearchBarBinding;", "activity", "Lnet/daum/android/cafe/activity/search/SearchActivity;", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputManager", "()Landroid/view/inputmethod/InputMethodManager;", "init", "", "setSearchGrpCheckBoxVisibility", "visibility", "", "isCheckedGrpCheckBox", "()Z", "clearText", "setKeyword", "keyword", "", "setEditTextEvent", "requestSearch", "stateFocus", "focus", "requestFocusSearchEdit", "lostFocus", "hideKeyboard", "query", "getQuery", "()Ljava/lang/String;", "needRequest", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchBar extends RelativeLayout {
    public static final int $stable = 8;
    public final y3 b;
    public final SearchActivity c;
    public InputMethodManager d;

    public SearchBar(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public SearchBar(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public SearchBar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        y3 y30 = y3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(y30, "inflate(...)");
        this.b = y30;
        Context context1 = this.getContext();
        this.c = context1 instanceof SearchActivity ? ((SearchActivity)context1) : null;
        y30.viewSearchBarBackground.setSelected(false);
        a a0 = new a(this, 0);
        y30.ivBtnClose.setOnClickListener(a0);
        a a1 = new a(this, 1);
        y30.ivBtnSearch.setOnClickListener(a1);
        c c0 = new c(this, 1);
        y30.etSearchQuery.setOnKeyListener(c0);
        a a2 = new a(this, 2);
        y30.etClearableSearch.setCustomClearButtonClickListener(a2);
        a a3 = new a(this, 3);
        y30.ctvSearchCheckGrpCode.setOnClickListener(a3);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, this.getResources().getDimensionPixelOffset(R0.navigation_bar_height));
        frameLayout$LayoutParams0.gravity = 0x30;
        this.setLayoutParams(frameLayout$LayoutParams0);
        this.setOnTouchListener(new Fd.c(3));
        f f0 = new f(this, 2);
        y30.etSearchQuery.setOnEditorActionListener(f0);
        b b0 = new b(this, 0);
        y30.etSearchQuery.setOnFocusChangeListener(b0);
        Va.c c1 = new Va.c(this);
        y30.etSearchQuery.addTextChangedListener(c1);
    }

    public SearchBar(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static void a(SearchBar searchBar0) {
        searchBar0.b.etSearchQuery.requestFocus();
        InputMethodManager inputMethodManager0 = searchBar0.getInputManager();
        if(inputMethodManager0 != null) {
            inputMethodManager0.showSoftInput(searchBar0.b.etSearchQuery, 2);
        }
    }

    public static final SearchActivity access$getActivity$p(SearchBar searchBar0) {
        return searchBar0.c;
    }

    public final void b() {
        if(z.isNotEmpty(this.getQuery())) {
            this.hideKeyboard();
            SearchActivity searchActivity0 = this.c;
            if(searchActivity0 != null) {
                SearchActivity.requestSearch$default(searchActivity0, this.getQuery(), SearchType.btn, null, 4, null);
            }
        }
        else {
            x0.showToast(this.c, Z0.Search_empty_query);
            this.requestFocusSearchEdit();
        }
    }

    public final void c(boolean z) {
        SearchActivity searchActivity0 = this.c;
        if(searchActivity0 != null) {
            searchActivity0.setSearchBarFocus(z);
        }
        y3 y30 = this.b;
        if(z) {
            y30.viewSearchBarBackground.setSelected(true);
            if(y30.etSearchQuery.getText().toString().length() == 0) {
                SearchActivity searchActivity1 = this.c;
                if(searchActivity1 != null) {
                    searchActivity1.showRecentKeywordsFragment();
                }
            }
            else {
                SearchActivity searchActivity2 = this.c;
                if(searchActivity2 != null) {
                    searchActivity2.requestSuggestKeyword(y30.etSearchQuery.getText().toString());
                }
            }
        }
        else {
            y30.viewSearchBarBackground.setSelected(false);
            this.clearFocus();
        }
        y30.etSearchQuery.setCursorVisible(z);
    }

    public final void clearText() {
        this.b.etSearchQuery.setText("");
        this.b.viewSearchBarBackground.setSelected(false);
        this.clearFocus();
    }

    private final InputMethodManager getInputManager() {
        if(this.d == null) {
            Object object0 = this.getContext().getSystemService("input_method");
            A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            this.d = (InputMethodManager)object0;
        }
        return this.d;
    }

    public final String getQuery() {
        String s = this.b.etSearchQuery.getText().toString();
        int v = s.length() - 1;
        int v1 = 0;
        boolean z = false;
        while(v1 <= v) {
            boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
            if(z) {
                if(!z1) {
                    break;
                }
                --v;
            }
            else if(z1) {
                ++v1;
            }
            else {
                z = true;
            }
        }
        return s.subSequence(v1, v + 1).toString();
    }

    public final void hideKeyboard() {
        InputMethodManager inputMethodManager0 = this.getInputManager();
        if(inputMethodManager0 != null) {
            inputMethodManager0.hideSoftInputFromWindow(this.b.etSearchQuery.getWindowToken(), 0);
        }
        this.c(false);
    }

    public final boolean isCheckedGrpCheckBox() {
        return this.b.ctvSearchCheckGrpCode.isChecked();
    }

    public final void lostFocus() {
        this.c(false);
    }

    public final void requestFocusSearchEdit() {
        this.post(new k(this, 7));
        this.c(true);
    }

    public final void setKeyword(String s) {
        this.b.etSearchQuery.clearFocus();
        this.b.etSearchQuery.setText(s);
    }

    public final void setSearchGrpCheckBoxVisibility(boolean z) {
        this.b.ctvSearchCheckGrpCode.setVisibility((z ? 0 : 8));
    }
}

