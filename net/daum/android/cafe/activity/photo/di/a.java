package net.daum.android.cafe.activity.photo.di;

import net.daum.android.cafe.activity.photo.B;
import net.daum.android.cafe.i;
import net.daum.android.cafe.uploader.UploadContentType;

public interface a {
    c create(String arg1, String arg2, UploadContentType arg3);

    static c create$default(a a0, String s, String s1, UploadContentType uploadContentType0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            uploadContentType0 = B.Companion.getDEFAULT_CONTENT_TYPE();
        }
        return ((i)a0).create(s, s1, uploadContentType0);
    }
}

