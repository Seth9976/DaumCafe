package Dc;

import A7.g;
import U7.a;
import okhttp3.B0;

public interface e {
    void getArticleForModify(String arg1, String arg2, String arg3, g arg4, g arg5);

    void getBoardInfo(String arg1, String arg2, g arg3, g arg4);

    void getBoardList(String arg1, g arg2, g arg3);

    void getMemoArticleForUpdate(String arg1, String arg2, String arg3, g arg4, g arg5);

    void loadDraftList(String arg1, g arg2, g arg3);

    void modify(B0 arg1, g arg2, g arg3);

    void modifyDraft(String arg1, long arg2, B0 arg3, g arg4, g arg5);

    void post(B0 arg1, g arg2, g arg3);

    void postDraft(String arg1, B0 arg2, g arg3, g arg4);

    void reUploadDraft(String arg1, long arg2, a arg3);
}

