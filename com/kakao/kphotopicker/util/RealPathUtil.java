package com.kakao.kphotopicker.util;

import B.e;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.ui.contentcapture.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0002J\u001A\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\b\u0010\t\u001A\u0004\u0018\u00010\u0004H\u0002J&\u0010\n\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001A\u00020\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\f2\b\u0010\t\u001A\u0004\u0018\u00010\u0004H\u0002J\u001A\u0010\r\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\u000FH\u0002J\u001A\u0010\u0010\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\u000FH\u0002J\u0018\u0010\u0011\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\u000FJ\u001A\u0010\u0012\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\u000FH\u0002J\u0010\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u000E\u001A\u00020\u000FH\u0002¨\u0006\u0015"}, d2 = {"Lcom/kakao/kphotopicker/util/RealPathUtil;", "", "()V", "createFileName", "", "createTemporalFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "originalFileName", "createTemporalFileFrom", "inputStream", "Ljava/io/InputStream;", "getDataColumn", "uri", "Landroid/net/Uri;", "getFileNameFromCursor", "getPath", "getPathFromInputStreamUri", "isGooglePhotosUri", "", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RealPathUtil {
    public static final RealPathUtil INSTANCE;

    static {
        RealPathUtil.INSTANCE = new RealPathUtil();
    }

    private RealPathUtil() {
        super();
    }

    private final String createFileName() {
        return a.p(new SimpleDateFormat(e.j(new Random().nextInt(), "yyyyMMdd_HHmmss_"), Locale.KOREA).format(Calendar.getInstance().getTime()), ".jpg");
    }

    private final File createTemporalFile(Context context0, String s) {
        if(s == null || s.length() == 0) {
            s = this.createFileName();
        }
        return new File(context0.getCacheDir(), s);
    }

    private final File createTemporalFileFrom(Context context0, InputStream inputStream0, String s) {
        if(inputStream0 != null) {
            byte[] arr_b = new byte[0x2000];
            File file0 = this.createTemporalFile(context0, s);
            FileOutputStream fileOutputStream0 = new FileOutputStream(file0);
            try {
                int v;
                while((v = inputStream0.read(arr_b)) != -1) {
                    fileOutputStream0.write(arr_b, 0, v);
                }
                fileOutputStream0.flush();
                goto label_15;
            }
            catch(Throwable throwable0) {
            }
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                c.closeFinally(fileOutputStream0, throwable0);
                throw throwable1;
            }
        label_15:
            c.closeFinally(fileOutputStream0, null);
            return file0;
        }
        return null;
    }

    private final String getDataColumn(Context context0, Uri uri0) {
        String s1;
        Cursor cursor0;
        String s = null;
        try {
            cursor0 = context0.getContentResolver().query(uri0, new String[]{"_data"}, null, null, null);
            goto label_5;
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            goto label_16;
        label_5:
            if(cursor0 != null) {
                try {
                    if(cursor0.moveToFirst()) {
                        s = cursor0.getString(cursor0.getColumnIndexOrThrow("_data"));
                    }
                label_8:
                    if(s == null || s.length() == 0) {
                        s = this.getPathFromInputStreamUri(context0, uri0);
                    }
                    goto label_27;
                }
                catch(IllegalArgumentException illegalArgumentException0) {
                    s = cursor0;
                    goto label_16;
                }
                catch(Throwable throwable0) {
                    s = cursor0;
                    goto label_24;
                }
            }
            goto label_8;
            try {
            label_16:
                illegalArgumentException0.printStackTrace();
                s1 = this.getPathFromInputStreamUri(context0, uri0);
                goto label_21;
            }
            catch(Throwable throwable0) {
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
    label_21:
        if(s != null) {
            ((Cursor)s).close();
        }
        return s1;
    label_24:
        if(s != null) {
            ((Cursor)s).close();
        }
        throw throwable0;
    label_27:
        if(cursor0 != null) {
            cursor0.close();
            return s;
        }
        return s;
    }

    private final String getFileNameFromCursor(Context context0, Uri uri0) {
        Cursor cursor0;
        String s = null;
        try {
            cursor0 = context0.getContentResolver().query(uri0, null, null, null, null);
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    s = cursor0.getString(cursor0.getColumnIndex("_display_name"));
                }
                goto label_14;
            }
            catch(Throwable throwable0) {
                s = cursor0;
            }
        label_11:
            if(s != null) {
                ((Cursor)s).close();
            }
            throw throwable0;
        }
    label_14:
        if(cursor0 != null) {
            cursor0.close();
        }
        if(s == null || s.length() == 0) {
            String s1 = uri0.getPath();
            if(s1 != null && s1.length() != 0) {
                String s2 = uri0.getPath();
                int v = T.lastIndexOf$default(s2, '/', 0, false, 6, null);
                if(v != -1) {
                    s = s2.substring(v + 1);
                    A.checkNotNullExpressionValue(s, "substring(...)");
                    return s;
                }
                return s2;
            }
        }
        return s;
    }

    public final String getPath(Context context0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "uri");
        if(N.equals("content", uri0.getScheme(), true)) {
            return this.isGooglePhotosUri(uri0) ? uri0.getLastPathSegment() : this.getDataColumn(context0, uri0);
        }
        return N.equals("file", uri0.getScheme(), true) ? uri0.getPath() : null;
    }

    private final String getPathFromInputStreamUri(Context context0, Uri uri0) {
        String s2;
        InputStream inputStream0;
        String s = null;
        if(uri0.getAuthority() != null) {
            try {
                inputStream0 = context0.getContentResolver().openInputStream(uri0);
                try {
                    String s1 = RealPathUtil.INSTANCE.getFileNameFromCursor(context0, uri0);
                    File file0 = RealPathUtil.INSTANCE.createTemporalFileFrom(context0, inputStream0, s1);
                    s2 = file0 == null ? null : file0.getAbsolutePath();
                }
                catch(Throwable throwable0) {
                    c.closeFinally(inputStream0, throwable0);
                    throw throwable0;
                }
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
                return s;
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                return s;
            }
            try {
                c.closeFinally(inputStream0, null);
                return s2;
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
                return s2;
            }
            catch(IOException iOException0) {
                s = s2;
            }
            iOException0.printStackTrace();
            return s;
        }
        return null;
    }

    private final boolean isGooglePhotosUri(Uri uri0) {
        return A.areEqual("com.google.android.apps.photos.content", uri0.getAuthority());
    }
}

