package com.kakao.kphotopicker.loader.column;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.MediaStore.Video.Media;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019H\u0017R\u001E\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\f\u001A\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001E\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000BR\u0014\u0010\u0014\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000B¨\u0006\u001A"}, d2 = {"Lcom/kakao/kphotopicker/loader/column/VideoColumnImpl;", "Lcom/kakao/kphotopicker/loader/column/ColumnInterface;", "()V", "bucketProjection", "", "", "getBucketProjection", "()[Ljava/lang/String;", "[Ljava/lang/String;", "bucketSelection", "getBucketSelection", "()Ljava/lang/String;", "contentUri", "Landroid/net/Uri;", "getContentUri", "()Landroid/net/Uri;", "projection", "getProjection", "selection", "getSelection", "sortOrder", "getSortOrder", "parseMedia", "Lcom/kakao/kphotopicker/picker/MediaItem;", "cursor", "Landroid/database/Cursor;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class VideoColumnImpl implements ColumnInterface {
    public static final VideoColumnImpl INSTANCE;
    @SuppressLint({"InlinedApi"})
    private static final String[] bucketProjection;
    private static final String bucketSelection;
    private static final Uri contentUri;
    @SuppressLint({"InlinedApi"})
    private static final String[] projection;
    private static final String selection;
    private static final String sortOrder;

    static {
        VideoColumnImpl.INSTANCE = new VideoColumnImpl();
        Uri uri0 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        A.checkNotNullExpressionValue(uri0, "EXTERNAL_CONTENT_URI");
        VideoColumnImpl.contentUri = uri0;
        VideoColumnImpl.bucketProjection = new String[]{"bucket_id", "bucket_display_name"};
        VideoColumnImpl.bucketSelection = "";
        VideoColumnImpl.sortOrder = "date_modified DESC, _id DESC";
        VideoColumnImpl.projection = new String[]{"_id", "_data", "mime_type", "date_modified", "datetaken", "duration", "_size", "width", "height", "bucket_id"};
        VideoColumnImpl.selection = "";
    }

    private VideoColumnImpl() {
        super();
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getBucketProjection() {
        return VideoColumnImpl.bucketProjection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getBucketSelection() {
        return VideoColumnImpl.bucketSelection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public Uri getContentUri() {
        return VideoColumnImpl.contentUri;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getProjection() {
        return VideoColumnImpl.projection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelection() {
        return VideoColumnImpl.selection;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelectionBy(Long long0) {
        return DefaultImpls.getSelectionBy(this, long0);
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSortOrder() {
        return VideoColumnImpl.sortOrder;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public List parseBucket(Cursor cursor0) {
        return DefaultImpls.parseBucket(this, cursor0);
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    @SuppressLint({"InlinedApi"})
    public MediaItem parseMedia(Cursor cursor0) {
        A.checkNotNullParameter(cursor0, "cursor");
        ContentValues contentValues0 = new ContentValues();
        DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
        Long long0 = contentValues0.getAsLong("_id");
        A.checkNotNull(long0);
        long v = (long)long0;
        String s = contentValues0.getAsString("_data");
        A.checkNotNullExpressionValue(s, "getAsString(...)");
        String s1 = Uri.withAppendedPath(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, String.valueOf(long0)).toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        String s2 = contentValues0.getAsString("mime_type");
        if(s2 == null) {
            s2 = "";
        }
        Long long1 = contentValues0.getAsLong("date_modified");
        long v1 = 0L;
        long v2 = long1 == null ? 0L : ((long)long1);
        Long long2 = contentValues0.getAsLong("datetaken");
        long v3 = long2 == null ? 0L : ((long)long2);
        Integer integer0 = contentValues0.getAsInteger("orientation");
        int v4 = 0;
        int v5 = integer0 == null ? 0 : ((int)integer0);
        Integer integer1 = contentValues0.getAsInteger("duration");
        int v6 = integer1 == null ? 0 : ((int)integer1);
        Long long3 = contentValues0.getAsLong("_size");
        if(long3 != null) {
            v1 = (long)long3;
        }
        Integer integer2 = contentValues0.getAsInteger("width");
        int v7 = integer2 == null ? 0 : ((int)integer2);
        Integer integer3 = contentValues0.getAsInteger("height");
        if(integer3 != null) {
            v4 = (int)integer3;
        }
        Long long4 = contentValues0.getAsLong("bucket_id");
        A.checkNotNullExpressionValue(long4, "getAsLong(...)");
        return new Video(v, s, s1, s2, v2, v3, v5, v6, v1, v7, v4, long4.longValue());
    }
}

