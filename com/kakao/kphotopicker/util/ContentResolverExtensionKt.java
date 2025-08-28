package com.kakao.kphotopicker.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;

@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u001C\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003H\u0002\u001A\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n\u001A\u001E\u0010\u000B\u001A\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\f\u001A\u00020\u00032\u0006\u0010\u0002\u001A\u00020\u0003H\u0002¨\u0006\r"}, d2 = {"getMediaItemFromPath", "Lcom/kakao/kphotopicker/picker/MediaItem;", "type", "", "path", "getKeMediaItem", "Landroid/content/ContentResolver;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "getKeMediaItemFromCursor", "docId", "kphotopicker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ContentResolverExtensionKt {
    public static final MediaItem getKeMediaItem(ContentResolver contentResolver0, Context context0, Uri uri0) {
        A.checkNotNullParameter(contentResolver0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "uri");
        String s = contentResolver0.getType(uri0);
        if(s == null) {
            s = "";
        }
        String s1 = ((String[])T.split$default(s, new String[]{"/"}, false, 0, 6, null).toArray(new String[0]))[0];
        if(T.isBlank(s1)) {
            return null;
        }
        if(DocumentsContract.isDocumentUri(context0, uri0)) {
            String s2 = DocumentsContract.getDocumentId(uri0);
            A.checkNotNull(s2);
            return N.startsWith$default(s2, "raw:", false, 2, null) ? ContentResolverExtensionKt.getMediaItemFromPath(s1, N.replaceFirst$default(s2, "raw:", "", false, 4, null)) : ContentResolverExtensionKt.getKeMediaItemFromCursor(contentResolver0, s2, s1);
        }
        return ContentResolverExtensionKt.getMediaItemFromPath(s1, RealPathUtil.INSTANCE.getPath(context0, uri0));
    }

    private static final MediaItem getKeMediaItemFromCursor(ContentResolver contentResolver0, String s, String s1) {
        MediaItem mediaItem1;
        MediaItem mediaItem0;
        Long long4;
        int v7;
        int v6;
        int v5;
        int v4;
        long v3;
        long v2;
        long v1;
        String s4;
        String s3;
        Long long0;
        String s2;
        Uri uri1;
        int v = 0;
        String[] arr_s = (String[])new Regex(":").split(s, 0).toArray(new String[0]);
        Uri uri0 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        if(A.areEqual(s1, "image")) {
            uri1 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        else {
            A.areEqual(s1, "video");
            uri1 = uri0;
        }
        Cursor cursor0 = contentResolver0.query(uri1, new String[]{"_id", "_data", "mime_type", "date_modified", "datetaken", "_size", "width", "height", "bucket_id"}, "_id=?", new String[]{arr_s[1]}, null);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    ContentValues contentValues0 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
                    s2 = contentValues0.getAsString("_data");
                    if(s2 == null) {
                        goto label_86;
                    }
                    A.checkNotNull(s2);
                    long0 = contentValues0.getAsLong("_id");
                    s3 = Uri.withAppendedPath(uri0, String.valueOf(long0)).toString();
                    A.checkNotNullExpressionValue(s3, "toString(...)");
                    s4 = contentValues0.getAsString("mime_type");
                    if(s4 == null) {
                        s4 = "";
                    }
                    else {
                        A.checkNotNull(s4);
                    }
                    Long long1 = contentValues0.getAsLong("date_modified");
                    v1 = 0L;
                    if(long1 == null) {
                        v2 = 0L;
                    }
                    else {
                        A.checkNotNull(long1);
                        v2 = (long)long1;
                    }
                    Long long2 = contentValues0.getAsLong("datetaken");
                    if(long2 == null) {
                        v3 = 0L;
                    }
                    else {
                        A.checkNotNull(long2);
                        v3 = (long)long2;
                    }
                    Integer integer0 = contentValues0.getAsInteger("orientation");
                    if(integer0 == null) {
                        v4 = 0;
                    }
                    else {
                        A.checkNotNull(integer0);
                        v4 = (int)integer0;
                    }
                    Integer integer1 = contentValues0.getAsInteger("duration");
                    if(integer1 == null) {
                        v5 = 0;
                    }
                    else {
                        A.checkNotNull(integer1);
                        v5 = (int)integer1;
                    }
                    Long long3 = contentValues0.getAsLong("_size");
                    if(long3 != null) {
                        A.checkNotNull(long3);
                        v1 = (long)long3;
                    }
                    Integer integer2 = contentValues0.getAsInteger("width");
                    if(integer2 == null) {
                        v6 = 0;
                    }
                    else {
                        A.checkNotNull(integer2);
                        v6 = (int)integer2;
                    }
                    Integer integer3 = contentValues0.getAsInteger("height");
                    if(integer3 != null) {
                        A.checkNotNull(integer3);
                        v = (int)integer3;
                    }
                    v7 = v;
                    long4 = contentValues0.getAsLong("bucket_id");
                    if(A.areEqual(s1, "video")) {
                        A.checkNotNull(long0);
                        long v8 = (long)long0;
                        if(v6 <= 0) {
                            v6 = 0x500;
                        }
                        if(v7 <= 0) {
                            v7 = 720;
                        }
                        A.checkNotNull(long4);
                        mediaItem0 = new Video(v8, s2, s3, s4, v2, v3, v4, v5, v1, v6, v7, ((long)long4));
                        goto label_74;
                    }
                    goto label_76;
                }
                goto label_88;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
        label_74:
            c.closeFinally(cursor0, null);
            return mediaItem0;
            try {
            label_76:
                if(A.areEqual(s1, "image")) {
                    A.checkNotNull(long0);
                    A.checkNotNull(long4);
                    mediaItem1 = new Photo(((long)long0), s2, s3, null, s4, v2, v3, v4, v1, v6, v7, ((long)long4));
                    goto label_84;
                }
                goto label_88;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
        label_84:
            c.closeFinally(cursor0, null);
            return mediaItem1;
        label_86:
            c.closeFinally(cursor0, null);
            return null;
        label_88:
            c.closeFinally(cursor0, null);
            return null;
        }
        return null;
    }

    private static final MediaItem getMediaItemFromPath(String s, String s1) {
        if(s1 != null && s1.length() != 0) {
            if(A.areEqual(s, "video")) {
                return new Video(0L, "", s1, "", 0L, 0L, 0, 0, 0L, 0x500, 720, 0L);
            }
            if(A.areEqual(s, "image")) {
                return new Photo(0L, s1, "", null, "", 0L, 0L, 0, 0L, 0, 0, 0L);
            }
        }
        return null;
    }
}

