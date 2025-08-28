package net.daum.android.cafe.download;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore.Downloads;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.io.b;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.f0;

public final class k {
    public k(s s0) {
        super();
    }

    public final void copyResultToPublicStorage(g g0, long v) {
        Uri uri0;
        A.checkNotNullParameter(g0, "downloadInfo");
        String s = g0.getSourceFileName();
        String s1 = g0.getSourceMimeType();
        if(V.isLegacyExtenalStorage()) {
            File file0 = V.getLegacyExternalStorageDir();
            A.checkNotNullExpressionValue(file0, "getLegacyExternalStorageDir(...)");
            uri0 = this.createFile(file0, s);
        }
        else {
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("is_pending", 1);
            if(N.startsWith$default(s1, "image", false, 2, null)) {
                contentValues0.put("title", s);
                contentValues0.put("_display_name", s);
                contentValues0.put("relative_path", V.getExternalStoragePath(Environment.DIRECTORY_PICTURES));
                contentValues0.put("date_added", v);
                contentValues0.put("date_modified", v);
                contentValues0.put("mime_type", s1);
                uri0 = l.access$getContentResolver$cp().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues0);
            }
            else if(N.startsWith$default(s1, "video", false, 2, null)) {
                contentValues0.put("title", s);
                contentValues0.put("_display_name", s);
                contentValues0.put("relative_path", V.getExternalStoragePath(Environment.DIRECTORY_MOVIES));
                contentValues0.put("date_added", v);
                contentValues0.put("date_modified", v);
                contentValues0.put("mime_type", s1);
                uri0 = l.access$getContentResolver$cp().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues0);
            }
            else {
                contentValues0.put("title", s);
                contentValues0.put("_display_name", s);
                contentValues0.put("relative_path", V.getExternalStoragePath(Environment.DIRECTORY_DOWNLOADS));
                contentValues0.put("date_added", v);
                contentValues0.put("date_modified", v);
                uri0 = l.access$getContentResolver$cp().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues0);
            }
        }
        if(g0.getTemporaryFileUri() != null && uri0 != null) {
            try {
                OutputStream outputStream0 = l.access$getContentResolver$cp().openOutputStream(uri0);
                if(outputStream0 != null) {
                    try {
                        Uri uri1 = g0.getTemporaryFileUri();
                        A.checkNotNull(uri1);
                        ParcelFileDescriptor parcelFileDescriptor0 = l.access$getContentResolver$cp().openFileDescriptor(uri1, "r");
                        FileInputStream fileInputStream0 = new FileInputStream((parcelFileDescriptor0 == null ? null : parcelFileDescriptor0.getFileDescriptor()));
                        try {
                            b.copyTo$default(fileInputStream0, outputStream0, 0, 2, null);
                        }
                        catch(Throwable throwable1) {
                            c.closeFinally(fileInputStream0, throwable1);
                            throw throwable1;
                        }
                        c.closeFinally(fileInputStream0, null);
                    }
                    catch(Throwable throwable0) {
                        c.closeFinally(outputStream0, throwable0);
                        throw throwable0;
                    }
                    c.closeFinally(outputStream0, null);
                }
                if(V.isLegacyExtenalStorage()) {
                    MainApplication mainApplication0 = MainApplication.Companion.getInstance();
                    String s2 = mainApplication0.getPackageName();
                    String s3 = uri0.getPath();
                    A.checkNotNull(s3);
                    uri0 = FileProvider.getUriForFile(mainApplication0, s2 + ".fileprovider", new File(s3));
                }
                g0.setDestFileUri(uri0);
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
    }

    public final Uri createFile(File file0, String s) {
        String s5;
        A.checkNotNullParameter(file0, "folder");
        A.checkNotNullParameter(s, "fileName");
        if(!file0.exists()) {
            file0.mkdir();
        }
        File file1 = new File(file0, s);
        int v = 0;
        while(file1.exists()) {
            if(T.contains$default(s, ".", false, 2, null)) {
                String s1 = s.substring(0, T.lastIndexOf$default(s, ".", 0, false, 6, null));
                A.checkNotNullExpressionValue(s1, "substring(...)");
                Locale locale0 = Locale.getDefault();
                A.checkNotNullExpressionValue(locale0, "getDefault(...)");
                String s2 = s1.toLowerCase(locale0);
                A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
                String s3 = s.substring(T.lastIndexOf$default(s, ".", 0, false, 6, null) + 1);
                A.checkNotNullExpressionValue(s3, "substring(...)");
                Locale locale1 = Locale.getDefault();
                A.checkNotNullExpressionValue(locale1, "getDefault(...)");
                String s4 = s3.toLowerCase(locale1);
                A.checkNotNullExpressionValue(s4, "toLowerCase(...)");
                ++v;
                s5 = s2 + "(" + v + ")." + s4;
            }
            else {
                s5 = s + "(" + v + ")";
            }
            file1 = new File(file0, s5);
        }
        Uri uri0 = Uri.fromFile(file1);
        A.checkNotNullExpressionValue(uri0, "fromFile(...)");
        return uri0;
    }

    public final void deleteFileUrl(Uri uri0) {
        if(uri0 == null) {
            return;
        }
        if(A.areEqual("content", uri0.getScheme())) {
            l.access$getContentResolver$cp().delete(uri0, null, null);
            return;
        }
        new File(uri0.getPath()).delete();
    }

    public final void scanDownloadFile(g g0) {
        A.checkNotNullParameter(g0, "downloadInfo");
        Uri uri0 = g0.getDestFileUri();
        if(uri0 == null) {
            return;
        }
        if(V.isLegacyExtenalStorage()) {
            f0.insertAndScanBlocking(MainApplication.Companion.getInstance(), uri0);
            return;
        }
        String s = g0.getSourceMimeType();
        A.checkNotNull(uri0);
        File file0 = new File(uri0.getPath());
        ContentValues contentValues0 = new ContentValues();
        if(N.startsWith$default(s, "image", false, 2, null)) {
        }
        else if(N.startsWith$default(s, "video", false, 2, null)) {
        }
        contentValues0.put("_size", file0.length());
        contentValues0.put("is_pending", 0);
        l.access$getContentResolver$cp().update(uri0, contentValues0, null, null);
    }
}

