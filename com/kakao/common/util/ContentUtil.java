package com.kakao.common.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u0004J\u001C\u0010\b\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\nH\u0002¨\u0006\u000B"}, d2 = {"Lcom/kakao/common/util/ContentUtil;", "", "()V", "convertFilePath", "", "context", "Landroid/content/Context;", "uri", "getRealPathFromContentURI", "contentUri", "Landroid/net/Uri;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentUtil {
    public static final ContentUtil INSTANCE;

    static {
        ContentUtil.INSTANCE = new ContentUtil();
    }

    private ContentUtil() {
        super();
    }

    public final String convertFilePath(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "uri");
        if(N.startsWith$default(s, "content", false, 2, null)) {
            String s1 = this.getRealPathFromContentURI(context0, Uri.parse(s));
            return s1 == null ? s : s1;
        }
        return s;
    }

    private final String getRealPathFromContentURI(Context context0, Uri uri0) {
        String s;
        int v;
        if(uri0 == null) {
            return null;
        }
        Cursor cursor0 = context0.getContentResolver().query(uri0, new String[]{"_data"}, null, null, null);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    try {
                        v = cursor0.getColumnIndexOrThrow("_data");
                        goto label_10;
                    }
                    catch(Exception unused_ex) {
                    }
                    goto label_7;
                }
                else {
                    goto label_9;
                }
                goto label_10;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
        label_7:
            c.closeFinally(cursor0, null);
            return null;
        label_9:
            v = 0;
            try {
            label_10:
                s = cursor0.getString(v);
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
            c.closeFinally(cursor0, null);
            return s;
        }
        return null;
    }
}

