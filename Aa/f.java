package aa;

import net.daum.android.cafe.model.create.CreateResult;

public interface f {
    void finish();

    void focusCafeAddressEdit();

    void focusCafeNameEdit();

    void hideProgress();

    void hideSoftKeyboard();

    void onAddressNotValid();

    void onBackPressed();

    void onCafeAddressApiError(String arg1);

    void onCafeAddressEmpty();

    void onCafeNameApiError(String arg1);

    void onCafeNameEmpty();

    void onNotAcceptPrivateDuty();

    void onNotAcceptProvision();

    void scrollToFocus();

    void setPresenter(c arg1);

    void showCafeAddressLastDotIsInvalid();

    void showCafeAddressSuggest(String arg1);

    void showCafeNameSuggest(String arg1);

    void showCafeNameSuggestBanned();

    void showCreateResult(CreateResult arg1);

    void showDialogEmailAccountUser();

    void showProgress();

    void showProvisionConfirm(boolean arg1);

    void toast(String arg1);

    void unverifiedUser();
}

