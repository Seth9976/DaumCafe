package gb;

import java.util.List;
import net.daum.android.cafe.exception.ExceptionCode;
import wd.a;

public interface l {
    void dismissProgress();

    void hideError();

    void setAddEnable(boolean arg1);

    void setData(List arg1);

    void showAlert(int arg1, a arg2);

    void showConfirmUnsubscribe(String arg1, String arg2);

    void showCountChangeDialog(int arg1, int arg2);

    void showError(ExceptionCode arg1);

    void showErrorToast(String arg1);

    void showPregress();

    void startUnlock(String arg1);
}

