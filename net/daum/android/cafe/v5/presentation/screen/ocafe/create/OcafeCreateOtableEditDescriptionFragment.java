package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import Ib.u0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\u0006\u0010\u001B\u001A\u00020\u001CJ\u0006\u0010\u001D\u001A\u00020\u001CJ\b\u0010\u001E\u001A\u00020\u001CH\u0002J\u0006\u0010\u001F\u001A\u00020\u001CR+\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0004\u001A\u00020\u00058B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u000B\u0010\f\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001E\u0010\r\u001A\u00020\u000E8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/OcafeCreateOtableEditDescriptionFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditDescriptionBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditDescriptionBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditDescriptionBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputManager", "()Landroid/view/inputmethod/InputMethodManager;", "setInputManager", "(Landroid/view/inputmethod/InputMethodManager;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "observeViewModel", "navigateUp", "setData", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableEditDescriptionFragment extends c {
    public static final int $stable = 0;
    public static final o Companion = null;
    public static final String DESCRIPTION = "DESCRIPTION";
    public static final int MAX_DESCRIPTION_COUNT = 80;
    public static final String REQUEST_KEY = "OCAFE_CREATE_OTABLE_EDIT_DESCRIPTION_REQUEST_KEY";
    public InputMethodManager inputManager;
    public final i q;
    public static final z[] r;

    static {
        OcafeCreateOtableEditDescriptionFragment.r = new z[]{a.z(OcafeCreateOtableEditDescriptionFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableEditDescriptionBinding;", 0)};
        OcafeCreateOtableEditDescriptionFragment.Companion = new o(null);
        OcafeCreateOtableEditDescriptionFragment.$stable = 8;
    }

    public OcafeCreateOtableEditDescriptionFragment() {
        super();
        this.q = k.autoCleared(this);
    }

    public final InputMethodManager getInputManager() {
        InputMethodManager inputMethodManager0 = this.inputManager;
        if(inputMethodManager0 != null) {
            return inputMethodManager0;
        }
        A.throwUninitializedPropertyAccessException("inputManager");
        return null;
    }

    public final void initView() {
        this.m().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_CREATE_OTABLE_EDIT);
        u0 u00 = this.m();
        m m0 = new m(this, 0);
        u00.navigationBar.setMenuClickListener(m0);
        this.m().inputText.enableWebLinkUrls();
        u0 u01 = this.m();
        InputMethodManager inputMethodManager0 = this.getInputManager();
        u01.inputText.showKeyboard(inputMethodManager0);
        this.m().inputText.setMaxInputCount(80);
        u0 u02 = this.m();
        n n0 = new n(this, 0);
        u02.inputText.doAfterTextChanged(n0);
    }

    public final u0 m() {
        return (u0)this.q.getValue(this, OcafeCreateOtableEditDescriptionFragment.r[0]);
    }

    public final void observeViewModel() {
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        u0 u00 = u0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(u00, "inflate(...)");
        this.q.setValue(this, OcafeCreateOtableEditDescriptionFragment.r[0], u00);
        this.initView();
        this.setData();
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    public final void setData() {
        Bundle bundle0 = this.getArguments();
        if(bundle0 != null) {
            String s = bundle0.getString("DESCRIPTION");
            if(s != null) {
                OcafeInputTextLayout.setText$default(this.m().inputText, s, false, 2, null);
            }
        }
        OcafeInputTextLayout.setDesc$default(this.m().inputText, Z0.OcafeCreateOtableActivity_guide_for_create_table_description, 0, false, 6, null);
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        if(j.isAccessibilityEnabled(context0)) {
            this.m().inputText.setHint(Z0.NavigationBar_string_title_otable_edit);
        }
        this.m().inputText.setMaxInputHeightWithLines(4);
        this.m().navigationBar.setTitleText(Z0.NavigationBar_string_title_otable_edit);
    }

    public final void setInputManager(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "<set-?>");
        this.inputManager = inputMethodManager0;
    }
}

