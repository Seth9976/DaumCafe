package D9;

import java.util.ArrayList;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public interface n {
    void addItems(ArrayList arg1);

    void chatDisplaySuccess(OpenChatDisplay arg1);

    void checkRoomFromCreate(String arg1, int arg2);

    void launchOpenChat(String arg1);

    void removeItem(int arg1);

    void setList(ArrayList arg1, int arg2);

    void setRoleNameForCreate(String arg1);

    void showError(ErrorLayoutType arg1);

    void showErrorDialog(Throwable arg1);

    void showMoreLoading(boolean arg1);
}

