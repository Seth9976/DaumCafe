package net.daum.android.cafe.util;

import G7.j;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.format.DateFormat;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.A;
import v7.a;

public final class f0 {
    public static final int $stable;
    public static final f0 INSTANCE;

    static {
        f0.INSTANCE = new f0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void broadcastMediaScanning(Context context0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        try {
            context0.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri0));
        }
        catch(Exception unused_ex) {
            context0.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.fromFile(Environment.getExternalStorageDirectory())));
        }
    }

    public static final Uri insertAndScanBlocking(Context context0, Uri uri0) {
        Uri uri1;
        A.checkNotNullParameter(uri0, "fileUri");
        if(context0 == null) {
            return null;
        }
        File file0 = new File(uri0.getPath());
        try {
            try {
                ContentResolver contentResolver0 = context0.getContentResolver();
                ContentValues contentValues0 = new ContentValues();
                String s = String.format(Locale.US, "daumcafe_%s", Arrays.copyOf(new Object[]{DateFormat.format("yyyy_MM_dd kk:mm", System.currentTimeMillis()).toString()}, 1));
                A.checkNotNullExpressionValue(s, "format(...)");
                contentValues0.put("title", s);
                contentValues0.put("date_added", System.currentTimeMillis());
                contentValues0.put("_size", file0.length());
                contentValues0.put("mime_type", Z.getMimeTypeOfImage(file0.getAbsolutePath()));
                contentValues0.put("date_modified", ((long)(System.currentTimeMillis() / 1000L)));
                contentValues0.put("_data", file0.getAbsolutePath());
                uri1 = contentResolver0.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues0);
                a.fromCallable(new e0(context0, uri1)).subscribeOn(j.io()).subscribe();
                goto label_24;
            }
            catch(Exception exception0) {
            }
            bc.a.e(exception0);
        }
        catch(Throwable throwable0) {
            f0.INSTANCE.broadcastMediaScanning(context0, uri0);
            throw throwable0;
        }
        f0.INSTANCE.broadcastMediaScanning(context0, uri0);
        return uri0;
    label_24:
        if(uri1 == null) {
            uri1 = uri0;
        }
        f0.INSTANCE.broadcastMediaScanning(context0, uri0);
        return uri1;
    }
}

