package com.kakao.kphotopicker.loader.column;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.MediaStore.Files;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0016\u001A\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001A\u00020\u0019H\u0017R\u001E\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\f\u001A\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001E\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000BR\u0016\u0010\u0014\u001A\u00020\u00058\u0016X\u0097D¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000B¨\u0006\u001A"}, d2 = {"Lcom/kakao/kphotopicker/loader/column/AllMediaColumnImpl;", "Lcom/kakao/kphotopicker/loader/column/ColumnInterface;", "()V", "bucketProjection", "", "", "getBucketProjection", "()[Ljava/lang/String;", "[Ljava/lang/String;", "bucketSelection", "getBucketSelection", "()Ljava/lang/String;", "contentUri", "Landroid/net/Uri;", "getContentUri", "()Landroid/net/Uri;", "projection", "getProjection", "selection", "getSelection", "sortOrder", "getSortOrder", "parseMedia", "Lcom/kakao/kphotopicker/picker/MediaItem;", "cursor", "Landroid/database/Cursor;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class AllMediaColumnImpl implements ColumnInterface {
    public static final AllMediaColumnImpl INSTANCE;
    @SuppressLint({"InlinedApi"})
    private static final String[] bucketProjection;
    private static final String bucketSelection;
    private static final Uri contentUri;
    @SuppressLint({"InlinedApi"})
    private static final String[] projection;
    private static final String selection;
    @SuppressLint({"InlinedApi"})
    private static final String sortOrder;

    static {
        AllMediaColumnImpl.INSTANCE = new AllMediaColumnImpl();
        Uri uri0 = MediaStore.Files.getContentUri("external");
        A.checkNotNullExpressionValue(uri0, "getContentUri(...)");
        AllMediaColumnImpl.contentUri = uri0;
        AllMediaColumnImpl.bucketProjection = new String[]{"bucket_id", "bucket_display_name"};
        AllMediaColumnImpl.bucketSelection = "media_type=1 OR media_type=3";
        AllMediaColumnImpl.sortOrder = "date_modified DESC, _id DESC";
        AllMediaColumnImpl.projection = new String[]{"_id", "_data", "media_type", "date_modified", "datetaken", "orientation", "duration", "_size", "width", "height", "mime_type", "bucket_id"};
        AllMediaColumnImpl.selection = "media_type=1 OR media_type=3";
    }

    private AllMediaColumnImpl() {
        super();
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getBucketProjection() {
        return AllMediaColumnImpl.bucketProjection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getBucketSelection() {
        return AllMediaColumnImpl.bucketSelection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public Uri getContentUri() {
        return AllMediaColumnImpl.contentUri;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getProjection() {
        return AllMediaColumnImpl.projection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelection() {
        return AllMediaColumnImpl.selection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelectionBy(Long long0) {
        return DefaultImpls.getSelectionBy(this, long0);
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSortOrder() {
        return AllMediaColumnImpl.sortOrder;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public List parseBucket(Cursor cursor0) {
        return DefaultImpls.parseBucket(this, cursor0);
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    @SuppressLint({"InlinedApi"})
    public MediaItem parseMedia(Cursor cursor0) {
        A.checkNotNullParameter(cursor0, "cursor");
        int v = cursor0.getColumnIndex("media_type");
        ContentValues contentValues0 = new ContentValues();
        DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
        try {
            int v1 = 0;
            long v2 = 0L;
            switch(cursor0.getInt(v)) {
                case 1: {
                    Long long0 = contentValues0.getAsLong("_id");
                    String s = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(long0)).toString();
                    A.checkNotNullExpressionValue(s, "toString(...)");
                    A.checkNotNull(long0);
                    long v3 = (long)long0;
                    String s1 = contentValues0.getAsString("_data");
                    A.checkNotNullExpressionValue(s1, "getAsString(...)");
                    String s2 = contentValues0.getAsString("mime_type");
                    Long long1 = contentValues0.getAsLong("date_modified");
                    long v4 = long1 == null ? 0L : ((long)long1);
                    Long long2 = contentValues0.getAsLong("datetaken");
                    long v5 = long2 == null ? 0L : ((long)long2);
                    Integer integer0 = contentValues0.getAsInteger("orientation");
                    int v6 = integer0 == null ? 0 : ((int)integer0);
                    Long long3 = contentValues0.getAsLong("_size");
                    if(long3 != null) {
                        v2 = (long)long3;
                    }
                    Integer integer1 = contentValues0.getAsInteger("width");
                    int v7 = integer1 == null ? 0 : ((int)integer1);
                    Integer integer2 = contentValues0.getAsInteger("height");
                    if(integer2 != null) {
                        v1 = (int)integer2;
                    }
                    Long long4 = contentValues0.getAsLong("bucket_id");
                    A.checkNotNullExpressionValue(long4, "getAsLong(...)");
                    return new Photo(v3, s1, s, null, (s2 == null ? "" : s2), v4, v5, v6, v2, v7, v1, long4.longValue());
                }
                case 3: {
                    Long long5 = contentValues0.getAsLong("_id");
                    String s3 = Uri.withAppendedPath(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, String.valueOf(long5)).toString();
                    A.checkNotNullExpressionValue(s3, "toString(...)");
                    A.checkNotNull(long5);
                    long v8 = (long)long5;
                    String s4 = contentValues0.getAsString("_data");
                    A.checkNotNullExpressionValue(s4, "getAsString(...)");
                    String s5 = contentValues0.getAsString("mime_type");
                    Long long6 = contentValues0.getAsLong("date_modified");
                    long v9 = long6 == null ? 0L : ((long)long6);
                    Long long7 = contentValues0.getAsLong("datetaken");
                    long v10 = long7 == null ? 0L : ((long)long7);
                    Integer integer3 = contentValues0.getAsInteger("orientation");
                    int v11 = integer3 == null ? 0 : ((int)integer3);
                    Integer integer4 = contentValues0.getAsInteger("duration");
                    A.checkNotNullExpressionValue(integer4, "getAsInteger(...)");
                    int v12 = integer4.intValue();
                    Long long8 = contentValues0.getAsLong("_size");
                    if(long8 != null) {
                        v2 = (long)long8;
                    }
                    Integer integer5 = contentValues0.getAsInteger("width");
                    int v13 = integer5 == null ? 0 : ((int)integer5);
                    Integer integer6 = contentValues0.getAsInteger("height");
                    if(integer6 != null) {
                        v1 = (int)integer6;
                    }
                    Long long9 = contentValues0.getAsLong("bucket_id");
                    A.checkNotNullExpressionValue(long9, "getAsLong(...)");
                    return new Video(v8, s4, s3, (s5 == null ? "" : s5), v9, v10, v11, v12, v2, v13, v1, long9.longValue());
                }
                default: {
                    return null;
                }
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

