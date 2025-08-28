package C9;

import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;

public interface c {
    void failCreate(Throwable arg1);

    void invalidForm(int arg1);

    void invalidForm(int arg1, Object[] arg2);

    void successCreate(String arg1, int arg2);

    void successDisplay(OpenChatDisplay arg1);
}

