package net.daum.android.cafe.external.editor;

import U7.l;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import net.daum.android.cafe.activity.write.article.o;

public interface i {
    List getMediaList(Intent arg1);

    long getUnlimitedFileSize();

    Intent newIntent(Context arg1, int arg2, int arg3, l arg4);

    Intent newIntent(Context arg1, int arg2, l arg3);

    static Intent newIntent$default(i i0, Context context0, int v, int v1, l l0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newIntent");
        }
        if((v2 & 8) != 0) {
            l0 = new o(10);
        }
        return ((f)i0).newIntent(context0, v, v1, l0);
    }

    static Intent newIntent$default(i i0, Context context0, int v, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newIntent");
        }
        if((v1 & 4) != 0) {
            l0 = new o(9);
        }
        return ((f)i0).newIntent(context0, v, l0);
    }
}

