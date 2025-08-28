package aa;

import Bb.h;
import Ib.O;
import android.content.Context;
import android.os.IBinder;
import android.text.InputFilter;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import ba.b;
import ba.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.createcafe.CreateCafeViewImpl.CafeJoinType;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.create.CreateResult;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class w implements f {
    public static final int $stable = 8;
    public final l.w a;
    public final O b;
    public boolean c;
    public c d;
    public CreateCafeViewImpl.CafeJoinType e;
    public final int f;
    public final int g;
    public final int h;

    public w(l.w w0) {
        A.checkNotNullParameter(w0, "activity");
        super();
        this.a = w0;
        O o0 = O.inflate(w0.getLayoutInflater());
        A.checkNotNullExpressionValue(o0, "inflate(...)");
        this.b = o0;
        this.e = CreateCafeViewImpl.CafeJoinType.JOIN_DIRECT;
        Bb.c c0 = new Bb.c(this, 7);
        w0.setContentView(o0.getRoot());
        this.g = w0.getColor(Q0.type_3);
        this.f = w0.getColor(Q0.type_1);
        this.h = w0.getColor(Q0.type_red);
        s s0 = new s(o0);
        o0.createCafeForm.etName.addTextChangedListener(s0);
        t t0 = new t(o0, this);
        o0.createCafeForm.etName.addTextChangedListener(t0);
        u u0 = new u(o0, this);
        o0.createCafeForm.etName.addTextChangedListener(u0);
        i i0 = new i(o0, this, 0);
        o0.createCafeForm.etName.setOnFocusChangeListener(i0);
        InputFilter[] arr_inputFilter = {new d(new v(o0, this))};
        o0.createCafeForm.etName.setFilters(arr_inputFilter);
        String s1 = this.getActivity().getString(Z0.acc_input_text_description);
        CharSequence charSequence0 = o0.createCafeForm.tvNameCharCounter.getText();
        CharSequence charSequence1 = o0.createCafeForm.tvNameMax.getText();
        o0.createCafeForm.llNameCounter.setContentDescription(s1 + charSequence0 + charSequence1);
        o o1 = new o(o0);
        o0.createCafeForm.etAddress.addTextChangedListener(o1);
        p p0 = new p(o0, this);
        o0.createCafeForm.etAddress.addTextChangedListener(p0);
        q q0 = new q(o0, this);
        o0.createCafeForm.etAddress.addTextChangedListener(q0);
        i i1 = new i(o0, this, 1);
        o0.createCafeForm.etAddress.setOnFocusChangeListener(i1);
        InputFilter[] arr_inputFilter1 = {new b(new r(o0, this))};
        o0.createCafeForm.etAddress.setFilters(arr_inputFilter1);
        o0.createCafeForm.etAddress.setPrivateImeOptions("defaultInputmode=english;");
        String s2 = this.getActivity().getString(Z0.acc_input_text_description);
        CharSequence charSequence2 = o0.createCafeForm.tvAddressCharCounter.getText();
        CharSequence charSequence3 = o0.createCafeForm.tvAddressMax.getText();
        o0.createCafeForm.llAddressCounter.setContentDescription(s2 + charSequence2 + charSequence3);
        j j0 = new j(o0, 0);
        o0.createCafeForm.ivCafeNameClear.setOnClickListener(j0);
        l l0 = new l(o0, this, 0);
        o0.createCafeForm.llNameWrapper.setOnClickListener(l0);
        j j1 = new j(o0, 1);
        o0.createCafeForm.ivCafeAddressClear.setOnClickListener(j1);
        l l1 = new l(o0, this, 1);
        o0.createCafeForm.llAddressWrapper.setOnClickListener(l1);
        A.checkNotNullExpressionValue(o0.createCafeForm.rlNeedConfirmJoin, "rlNeedConfirmJoin");
        k k0 = new k(this, 3);
        ViewKt.onClick$default(o0.createCafeForm.rlNeedConfirmJoin, 0L, 0, false, false, false, k0, 0x1F, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.rlDirectCafeJoin, "rlDirectCafeJoin");
        k k1 = new k(this, 4);
        ViewKt.onClick$default(o0.createCafeForm.rlDirectCafeJoin, 0L, 0, false, false, false, k1, 0x1F, null);
        m m0 = new m(this, 0);
        o0.createCafeForm.cbPrivateDutyAccept.setListener(m0);
        m m1 = new m(this, 1);
        o0.createCafeForm.cbTermsAccept.setListener(m1);
        A.checkNotNullExpressionValue(o0.createCafeForm.tvPrivateDutyLink, "tvPrivateDutyLink");
        k k2 = new k(this, 5);
        ViewKt.onClick$default(o0.createCafeForm.tvPrivateDutyLink, 0L, 0, false, false, false, k2, 0x1F, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.tvTermsLink, "tvTermsLink");
        k k3 = new k(this, 6);
        ViewKt.onClick$default(o0.createCafeForm.tvTermsLink, 0L, 0, false, false, false, k3, 0x1F, null);
        h h0 = new h(this, 7);
        o0.createCafeForm.llBackground.setOnClickListener(h0);
        A.checkNotNullExpressionValue(o0.btnCreate, "btnCreate");
        k k4 = new k(this, 0);
        ViewKt.onClick$default(o0.btnCreate, 0L, 0, false, false, false, k4, 0x1F, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.llAgreeToCafeTerms, "llAgreeToCafeTerms");
        k k5 = new k(this, 1);
        ViewKt.onClick$default(o0.createCafeForm.llAgreeToCafeTerms, 0L, 0, false, false, false, k5, 0x1F, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.llAgreeToObligation, "llAgreeToObligation");
        k k6 = new k(this, 2);
        ViewKt.onClick$default(o0.createCafeForm.llAgreeToObligation, 0L, 0, false, false, false, k6, 0x1F, null);
        o0.cafeLayout.setOnClickNavigationBarMenuListener(c0);
        this.b(true);
        A.checkNotNullExpressionValue(o0.createCafeForm.ivCafeNameClear, "ivCafeNameClear");
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(Button.class);
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(o0.createCafeForm.ivCafeNameClear, d0, null, null, null, null, Boolean.FALSE, 30, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.ivCafeAddressClear, "ivCafeAddressClear");
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(Button.class);
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(o0.createCafeForm.ivCafeAddressClear, d1, null, null, null, null, Boolean.FALSE, 30, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.llAgreeToCafeTerms, "llAgreeToCafeTerms");
        kotlin.reflect.d d2 = G.getOrCreateKotlinClass(CheckBox.class);
        aa.h h1 = new aa.h(o0, 0);
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(o0.createCafeForm.llAgreeToCafeTerms, d2, h1, null, null, null, null, 60, null);
        A.checkNotNullExpressionValue(o0.createCafeForm.llAgreeToObligation, "llAgreeToObligation");
        kotlin.reflect.d d3 = G.getOrCreateKotlinClass(CheckBox.class);
        aa.h h2 = new aa.h(o0, 1);
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(o0.createCafeForm.llAgreeToObligation, d3, h2, null, null, null, null, 60, null);
    }

    public final String a(int v) {
        String s = this.getActivity().getResources().getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public static final Context access$getContext(w w0) {
        return w0.getActivity();
    }

    public final void b(boolean z) {
        CreateCafeViewImpl.CafeJoinType createCafeViewImpl$CafeJoinType0;
        O o0 = this.b;
        o0.createCafeForm.rlNeedConfirmJoin.setSelected(!z);
        o0.createCafeForm.rlDirectCafeJoin.setSelected(z);
        if(z) {
            o0.createCafeForm.ivDirectCafeJoinChecked.setVisibility(0);
            o0.createCafeForm.ivNeedConfirmJoinChecked.setVisibility(8);
            createCafeViewImpl$CafeJoinType0 = CreateCafeViewImpl.CafeJoinType.JOIN_DIRECT;
        }
        else {
            o0.createCafeForm.ivDirectCafeJoinChecked.setVisibility(8);
            o0.createCafeForm.ivNeedConfirmJoinChecked.setVisibility(0);
            createCafeViewImpl$CafeJoinType0 = CreateCafeViewImpl.CafeJoinType.JOIN_CONFIRM;
        }
        this.e = createCafeViewImpl$CafeJoinType0;
    }

    public final void c() {
        if(this.getActivity().isFinishing()) {
            return;
        }
        if(this.getActivity().getCurrentFocus() != null) {
            View view0 = this.getActivity().getCurrentFocus();
            if((view0 == null ? null : view0.getWindowToken()) != null) {
                Object object0 = this.a.getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager)object0).showSoftInput(this.getActivity().getCurrentFocus(), 1);
            }
        }
    }

    @Override  // aa.f
    public void finish() {
        this.getActivity().finish();
    }

    @Override  // aa.f
    public void focusCafeAddressEdit() {
        this.b.createCafeForm.etAddress.requestFocus();
        this.c();
    }

    @Override  // aa.f
    public void focusCafeNameEdit() {
        this.b.createCafeForm.etName.requestFocus();
        this.c();
    }

    public final l.w getActivity() {
        return this.a;
    }

    public final int getPointColor() {
        return this.h;
    }

    public final int getTextMainColor() {
        return this.f;
    }

    public final int getTextSubColor() {
        return this.g;
    }

    @Override  // aa.f
    public void hideProgress() {
        this.b.progressLayout.hide();
    }

    @Override  // aa.f
    public void hideSoftKeyboard() {
        if(this.getActivity().isFinishing()) {
            return;
        }
        if(this.getActivity().getCurrentFocus() != null) {
            View view0 = this.getActivity().getCurrentFocus();
            IBinder iBinder0 = null;
            if((view0 == null ? null : view0.getWindowToken()) != null) {
                Object object0 = this.getActivity().getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                View view1 = this.getActivity().getCurrentFocus();
                if(view1 != null) {
                    iBinder0 = view1.getWindowToken();
                }
                ((InputMethodManager)object0).hideSoftInputFromWindow(iBinder0, 2);
            }
        }
    }

    @Override  // aa.f
    public void onAddressNotValid() {
        this.b.createCafeForm.tvAddressSuggest.setText(Z0.CreateView_cafe_url_error);
        this.b.createCafeForm.tvAddressSuggest.setTextColor(this.h);
        this.focusCafeAddressEdit();
    }

    @Override  // aa.f
    public void onBackPressed() {
        if(A.areEqual(this.b.createCafeForm.etAddress.getText().toString(), "") && A.areEqual(this.b.createCafeForm.etName.getText().toString(), "") || this.c) {
            this.getActivity().finish();
            return;
        }
        new xd.m(this.getActivity(), 0, 2, null).setTitle(Z0.CreateView_close_confirm).setPositiveButton(Z0.finish, new g(this, 3)).setNegativeButton(Z0.cancel, new Ab.f(29)).show();
    }

    @Override  // aa.f
    public void onCafeAddressApiError(String s) {
        A.checkNotNullParameter(s, "errorMsg");
        this.showCafeAddressSuggest(s);
        CafeLayout cafeLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(cafeLayout0, "getRoot(...)");
        net.daum.android.cafe.extension.j.showToastForAccessibility(cafeLayout0, s);
        this.focusCafeAddressEdit();
    }

    @Override  // aa.f
    public void onCafeAddressEmpty() {
        this.b.createCafeForm.tvAddressSuggest.setText(Z0.CreateActivity_cafe_url_not_available);
        this.b.createCafeForm.tvAddressSuggest.setTextColor(this.h);
        this.focusCafeAddressEdit();
    }

    @Override  // aa.f
    public void onCafeNameApiError(String s) {
        A.checkNotNullParameter(s, "errorMsg");
        this.showCafeNameSuggest(s);
        CafeLayout cafeLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(cafeLayout0, "getRoot(...)");
        net.daum.android.cafe.extension.j.showToastForAccessibility(cafeLayout0, s);
        this.focusCafeNameEdit();
    }

    @Override  // aa.f
    public void onCafeNameEmpty() {
        this.b.createCafeForm.tvNameSuggest.setText(Z0.CreateActivity_cafe_name_not_available);
        this.b.createCafeForm.tvNameSuggest.setTextColor(this.h);
        this.focusCafeNameEdit();
    }

    @Override  // aa.f
    public void onNotAcceptPrivateDuty() {
        this.b.createCafeForm.cbPrivateDutyAccept.requestFocus();
        new xd.m(this.getActivity(), 0, 2, null).setTitle(Z0.CreateView_need_agree_privacy_policy).setPositiveButton(Z0.CreateView_agree, new g(this, 0)).setNegativeButton(Z0.cancel, new Ab.f(27)).show();
    }

    @Override  // aa.f
    public void onNotAcceptProvision() {
        this.b.createCafeForm.cbTermsAccept.requestFocus();
        new xd.m(this.getActivity(), 0, 2, null).setTitle(Z0.CreateView_need_agree_cafe_policy).setPositiveButton(Z0.CreateView_agree, new g(this, 1)).setNegativeButton(Z0.cancel, new Ab.f(25)).show();
    }

    @Override  // aa.f
    public void scrollToFocus() {
        View view0 = this.getActivity().getCurrentFocus();
        if(view0 != null) {
            int v = (int)view0.getY();
            this.b.createCafeForm.scrollView.smoothScrollTo(0, v);
        }
    }

    @Override  // aa.f
    public void setPresenter(c c0) {
        A.checkNotNullParameter(c0, "presenter");
        this.d = c0;
    }

    @Override  // aa.f
    public void showCafeAddressLastDotIsInvalid() {
        this.showCafeAddressSuggest(this.a(Z0.CreateView_cafe_address_input_suggest_last_dot));
    }

    @Override  // aa.f
    public void showCafeAddressSuggest(String s) {
        A.checkNotNullParameter(s, "str");
        this.b.createCafeForm.tvAddressSuggest.setText(s);
        this.b.createCafeForm.tvAddressSuggest.setTextColor(this.h);
    }

    @Override  // aa.f
    public void showCafeNameSuggest(String s) {
        A.checkNotNullParameter(s, "str");
        this.b.createCafeForm.tvNameSuggest.setText(s);
        this.b.createCafeForm.tvNameSuggest.setTextColor(this.h);
    }

    @Override  // aa.f
    public void showCafeNameSuggestBanned() {
        this.b.createCafeForm.tvNameSuggest.setText(Z0.CreateActivity_cafe_name_banned);
        this.b.createCafeForm.tvNameSuggest.setTextColor(this.h);
    }

    @Override  // aa.f
    public void showCreateResult(CreateResult createResult0) {
        A.checkNotNullParameter(createResult0, "createResult");
        this.hideProgress();
        this.a.setResult(-1);
        this.c = true;
        this.b.createCafeComplete.getRoot().setVisibility(0);
        this.b.createCafeForm.getRoot().setVisibility(8);
        this.b.btnCreate.setVisibility(8);
        this.b.createCafeComplete.flRoot.setVisibility(0);
        String s = createResult0.getCafeInfo().getName();
        String s1 = createResult0.getCafeInfo().getGrpcode();
        String s2 = createResult0.getFounder();
        this.b.createCafeComplete.tvCafeName.setText(s);
        A.checkNotNull(s1);
        String s3 = this.a(Z0.CreateResultView_cafe_url_base);
        this.b.createCafeComplete.tvCafeUrl.setText(s3 + s1);
        A.checkNotNullExpressionValue(this.b.createCafeComplete.llGoCafe, "llGoCafe");
        Aa.b b0 = new Aa.b(16, this, s1);
        ViewKt.onClick$default(this.b.createCafeComplete.llGoCafe, 0L, 0, false, false, true, b0, 15, null);
        A.checkNotNullExpressionValue(this.b.createCafeComplete.llInviteKakaotalk, "llInviteKakaotalk");
        n n0 = new n(this, s2, s, s1, 0);
        ViewKt.onClick$default(this.b.createCafeComplete.llInviteKakaotalk, 0L, 0, false, false, true, n0, 15, null);
        A.checkNotNullExpressionValue(this.b.createCafeComplete.llInviteSms, "llInviteSms");
        n n1 = new n(this, s2, s, s1, 1);
        ViewKt.onClick$default(this.b.createCafeComplete.llInviteSms, 0L, 0, false, false, true, n1, 15, null);
    }

    @Override  // aa.f
    public void showDialogEmailAccountUser() {
        new xd.m(this.getActivity(), 0, 2, null).setTitle(Z0.MCAFE_MAKE_NO_MAIL_ACCOUNT_TITLE).setMessage(Z0.MCAFE_MAKE_NO_MAIL_ACCOUNT_MSG).setNegativeButton(Z0.ok, new Ab.f(26)).show();
    }

    @Override  // aa.f
    public void showProgress() {
        this.b.progressLayout.show();
    }

    @Override  // aa.f
    public void showProvisionConfirm(boolean z) {
        O o0 = this.b;
        if(!z) {
            o0.createCafeForm.llLegalAcceptWrapper.setVisibility(8);
            o0.createCafeForm.cbTermsAccept.setChecked(true);
            return;
        }
        o0.createCafeForm.llLegalAcceptWrapper.setVisibility(0);
        o0.createCafeForm.cbTermsAccept.setChecked(false);
    }

    @Override  // aa.f
    public void toast(String s) {
        x0.showToast(this.getActivity(), s);
    }

    @Override  // aa.f
    public void unverifiedUser() {
        new xd.m(this.getActivity(), 0, 2, null).setTitle(Z0.CreateActivity_dialog_check_realname).setPositiveButton(Z0.AlertDialog_select_check_realname, new g(this, 2)).setNegativeButton(Z0.cancel, new Ab.f(28)).show();
    }
}

