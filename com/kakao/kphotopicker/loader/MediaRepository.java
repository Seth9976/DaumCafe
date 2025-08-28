package com.kakao.kphotopicker.loader;

import B.e;
import U7.p;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import com.kakao.kphotopicker.loader.column.ColumnInterface;
import com.kakao.kphotopicker.picker.Folder;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001B\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0001\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u00A2\u0006\u0004\b\b\u0010\tJ\'\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0014\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001B\u0010\u001A\u001A\u0004\u0018\u00010\u000F2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001D\u001A\u00020\u00062\u0006\u0010\u001C\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u001D\u0010\u001EJ#\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00060\u001F2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00060\u001FH\u0002\u00A2\u0006\u0004\b!\u0010\"J\u001A\u0010#\u001A\u00020\u00062\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0096\u0001\u00A2\u0006\u0004\b#\u0010$J\u001E\u0010&\u001A\b\u0012\u0004\u0012\u00020%0\u00052\u0006\u0010\u0010\u001A\u00020\u000FH\u0097\u0001\u00A2\u0006\u0004\b&\u0010\'J\u001A\u0010(\u001A\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001A\u00020\u000FH\u0097\u0001\u00A2\u0006\u0004\b(\u0010)J\u0015\u0010*\u001A\b\u0012\u0004\u0012\u00020%0\u0005H\u0007\u00A2\u0006\u0004\b*\u0010+J#\u0010.\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00050-2\b\u0010,\u001A\u0004\u0018\u00010%\u00A2\u0006\u0004\b.\u0010/J\u0017\u00102\u001A\u0004\u0018\u00010\u00172\u0006\u00101\u001A\u000200\u00A2\u0006\u0004\b2\u00103J\u0019\u00105\u001A\u0004\u0018\u00010\u00172\u0006\u00104\u001A\u000200H\u0007\u00A2\u0006\u0004\b5\u00103R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0004\u001A\u00020\u00018\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u00107R\u001A\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u00109\u001A\u00020\u00118\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001A\u00020\u00118\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010<\u001A\u0004\u0018\u00010\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b<\u0010=R\u001A\u0010@\u001A\b\u0012\u0004\u0012\u00020\u00060\u001F8\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\b>\u0010?R\u0014\u0010C\u001A\u00020\u00068\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\bA\u0010BR\u0014\u0010F\u001A\u0002008\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\bD\u0010ER\u001A\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00060\u001F8\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\bG\u0010?R\u0014\u0010\u001C\u001A\u00020\u00068\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\bH\u0010BR\u0014\u0010J\u001A\u00020\u00068\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\bI\u0010B\u00A8\u0006K"}, d2 = {"Lcom/kakao/kphotopicker/loader/MediaRepository;", "Lcom/kakao/kphotopicker/loader/column/ColumnInterface;", "Landroid/content/ContentResolver;", "contentResolver", "columnInterface", "", "", "excludeMimeTypes", "<init>", "(Landroid/content/ContentResolver;Lcom/kakao/kphotopicker/loader/column/ColumnInterface;Ljava/util/List;)V", "", "bucketId", "Lkotlin/Pair;", "getBucketFirstItem", "(Ljava/lang/Long;)Lkotlin/Pair;", "Landroid/database/Cursor;", "cursor", "", "getPageSize", "(Landroid/database/Cursor;)I", "start", "limit", "", "Lcom/kakao/kphotopicker/picker/MediaItem;", "getScopeList", "(Landroid/database/Cursor;II)Ljava/util/List;", "queryMediasBy", "(Ljava/lang/Long;)Landroid/database/Cursor;", "selection", "getSelectionWithFilter", "(Ljava/lang/String;)Ljava/lang/String;", "", "projection", "getProjectionForFilter", "([Ljava/lang/String;)[Ljava/lang/String;", "getSelectionBy", "(Ljava/lang/Long;)Ljava/lang/String;", "Lcom/kakao/kphotopicker/picker/Folder;", "parseBucket", "(Landroid/database/Cursor;)Ljava/util/List;", "parseMedia", "(Landroid/database/Cursor;)Lcom/kakao/kphotopicker/picker/MediaItem;", "getFolders", "()Ljava/util/List;", "folder", "Lkotlinx/coroutines/flow/h;", "getMediaListFlow", "(Lcom/kakao/kphotopicker/picker/Folder;)Lkotlinx/coroutines/flow/h;", "Landroid/net/Uri;", "uri", "loadCameraVideo", "(Landroid/net/Uri;)Lcom/kakao/kphotopicker/picker/MediaItem;", "photoUri", "loadCameraPhoto", "Landroid/content/ContentResolver;", "Lcom/kakao/kphotopicker/loader/column/ColumnInterface;", "Ljava/util/List;", "firstPageSize", "I", "nextPageSize", "mimeTypeFilterQuery", "Ljava/lang/String;", "getBucketProjection", "()[Ljava/lang/String;", "bucketProjection", "getBucketSelection", "()Ljava/lang/String;", "bucketSelection", "getContentUri", "()Landroid/net/Uri;", "contentUri", "getProjection", "getSelection", "getSortOrder", "sortOrder", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaRepository implements ColumnInterface {
    private final ColumnInterface columnInterface;
    private final ContentResolver contentResolver;
    private final List excludeMimeTypes;
    private final int firstPageSize;
    private final String mimeTypeFilterQuery;
    private final int nextPageSize;

    public MediaRepository(ContentResolver contentResolver0, ColumnInterface columnInterface0, List list0) {
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        String s;
        A.checkNotNullParameter(columnInterface0, "columnInterface");
        A.checkNotNullParameter(list0, "excludeMimeTypes");
        super();
        this.contentResolver = contentResolver0;
        this.columnInterface = columnInterface0;
        this.excludeMimeTypes = list0;
        this.firstPageSize = 300;
        this.nextPageSize = 5000;
        if(list0.isEmpty()) {
            s = null;
        }
        else {
            int v = list0.size();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                arrayList0.add("?");
            }
            s = e.o("NOT mime_type COLLATE NOCASE IN (", s0.joinToString$default(arrayList0, ", ", null, null, 0, null, null, 62, null), ")");
        }
        this.mimeTypeFilterQuery = s;
    }

    private final Pair getBucketFirstItem(Long long0) {
        Pair pair0;
        Uri uri0 = this.getContentUri().buildUpon().encodedQuery("limit=1").build();
        String s = this.getSelectionWithFilter(this.getSelectionBy(long0));
        String[] arr_s = this.getProjection();
        Object[] arr_object = this.excludeMimeTypes.toArray(new String[0]);
        String s1 = this.getSortOrder();
        Cursor cursor0 = this.contentResolver.query(uri0, arr_s, s, ((String[])arr_object), s1);
        if(cursor0 != null) {
            try {
                long v = 0L;
                cursor0.moveToFirst();
                int v1 = cursor0.getColumnIndex("_id");
                Long long1 = cursor0.isNull(v1) ? null : cursor0.getLong(v1);
                long v2 = long1 == null ? 0L : ((long)long1);
                int v3 = cursor0.getColumnIndex("date_modified");
                Long long2 = cursor0.isNull(v3) ? null : cursor0.getLong(v3);
                if(long2 != null) {
                    v = (long)long2;
                }
                pair0 = t.to(Uri.withAppendedPath(this.getContentUri(), String.valueOf(v2)).toString(), v);
                goto label_26;
            }
            catch(Exception unused_ex) {
            }
            catch(Throwable throwable0) {
                throw throwable0;
            }
            pair0 = null;
            goto label_26;
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                c.closeFinally(cursor0, throwable0);
                throw throwable1;
            }
        label_26:
            c.closeFinally(cursor0, null);
            return pair0;
        }
        return null;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getBucketProjection() {
        return this.columnInterface.getBucketProjection();
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getBucketSelection() {
        return this.columnInterface.getBucketSelection();
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public Uri getContentUri() {
        return this.columnInterface.getContentUri();
    }

    @SuppressLint({"InlinedApi"})
    public final List getFolders() {
        List list0;
        String[] arr_s = this.getProjectionForFilter(this.getBucketProjection());
        String s = this.getSelectionWithFilter(this.getBucketSelection());
        Uri uri0 = this.getContentUri();
        Object[] arr_object = this.excludeMimeTypes.toArray(new String[0]);
        Cursor cursor0 = this.contentResolver.query(uri0, arr_s, s, ((String[])arr_object), "bucket_display_name");
        if(cursor0 == null) {
            list0 = h0.emptyList();
        }
        else {
            try {
                try {
                    list0 = cursor0.moveToFirst() ? this.parseBucket(cursor0) : h0.emptyList();
                }
                catch(Exception unused_ex) {
                    list0 = h0.emptyList();
                }
                goto label_19;
            }
            catch(Throwable throwable0) {
            }
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                c.closeFinally(cursor0, throwable0);
                throw throwable1;
            }
        label_19:
            c.closeFinally(cursor0, null);
            if(list0 == null) {
                list0 = h0.emptyList();
            }
        }
        for(Object object0: list0) {
            Pair pair0 = this.getBucketFirstItem(((Folder)object0).getBucketId());
            ((Folder)object0).setThumbnailUrl((pair0 == null ? null : ((String)pair0.getFirst())));
            ((Folder)object0).setDateModified((pair0 == null ? null : ((Long)pair0.getSecond())));
        }
        return list0;
    }

    public final h getMediaListFlow(Folder folder0) {
        return j.flow(new p(this, null) {
            final Folder $folder;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            {
                this.$folder = folder0;
                MediaRepository.this = mediaRepository0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.kakao.kphotopicker.loader.MediaRepository.getMediaListFlow.1(this.$folder, MediaRepository.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((com.kakao.kphotopicker.loader.MediaRepository.getMediaListFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                List list0;
                Closeable closeable1;
                Closeable closeable0;
                MediaRepository mediaRepository0;
                Closeable closeable2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        Long long0 = this.$folder == null || this.$folder.isAllItemsFolder() ? null : O7.a.boxLong(this.$folder.getBucketId());
                        list0 = new ArrayList();
                        closeable2 = MediaRepository.this.queryMediasBy(long0);
                        if(closeable2 == null) {
                            return L.INSTANCE;
                        }
                        try {
                            mediaRepository0 = MediaRepository.this;
                            if(((Cursor)closeable2).moveToFirst()) {
                                this.L$0 = i0;
                                this.L$1 = list0;
                                this.L$2 = closeable2;
                                this.L$3 = closeable2;
                                this.L$4 = mediaRepository0;
                                this.label = 1;
                                if(i0.emit(list0, this) == object1) {
                                    return object1;
                                }
                                goto label_48;
                            }
                            break;
                        }
                        catch(Throwable throwable1) {
                            closeable0 = closeable2;
                            throwable0 = throwable1;
                            throw throwable0;
                        }
                    label_48:
                        closeable0 = closeable2;
                        closeable1 = closeable0;
                        try {
                            do {
                            label_50:
                                com.kakao.kphotopicker.loader.MediaRepository.getMediaListFlow.1.1.1 mediaRepository$getMediaListFlow$1$1$10 = new p(((Cursor)closeable1), list0, null) {
                                    final Cursor $cursor;
                                    final List $medias;
                                    int label;

                                    {
                                        MediaRepository.this = mediaRepository0;
                                        this.$cursor = cursor0;
                                        this.$medias = list0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new com.kakao.kphotopicker.loader.MediaRepository.getMediaListFlow.1.1.1(MediaRepository.this, this.$cursor, this.$medias, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((com.kakao.kphotopicker.loader.MediaRepository.getMediaListFlow.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        int v = MediaRepository.this.getPageSize(this.$cursor);
                                        List list0 = MediaRepository.this.getScopeList(this.$cursor, this.$medias.size(), v);
                                        return O7.a.boxBoolean(this.$medias.addAll(list0));
                                    }
                                };
                                this.L$0 = i0;
                                this.L$1 = list0;
                                this.L$2 = closeable1;
                                this.L$3 = closeable0;
                                this.L$4 = mediaRepository0;
                                this.label = 2;
                                if(kotlinx.coroutines.j.withContext(j0.getIO(), mediaRepository$getMediaListFlow$1$1$10, this) == object1) {
                                    return object1;
                                }
                            label_59:
                                this.L$0 = i0;
                                this.L$1 = list0;
                                this.L$2 = closeable1;
                                this.L$3 = closeable0;
                                this.L$4 = mediaRepository0;
                                this.label = 3;
                                if(i0.emit(list0, this) == object1) {
                                    return object1;
                                }
                            label_67:
                            }
                            while(((Cursor)closeable1).moveToNext());
                            closeable2 = closeable0;
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                        try {
                            throw throwable0;
                        }
                        catch(Throwable throwable2) {
                            c.closeFinally(closeable0, throwable0);
                            throw throwable2;
                        }
                        closeable2 = closeable0;
                        break;
                    }
                    case 1: {
                        mediaRepository0 = (MediaRepository)this.L$4;
                        closeable0 = (Closeable)this.L$3;
                        closeable1 = (Cursor)this.L$2;
                        list0 = (List)this.L$1;
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_50;
                    }
                    case 2: {
                        mediaRepository0 = (MediaRepository)this.L$4;
                        closeable0 = (Closeable)this.L$3;
                        closeable1 = (Cursor)this.L$2;
                        list0 = (List)this.L$1;
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_59;
                    }
                    case 3: {
                        mediaRepository0 = (MediaRepository)this.L$4;
                        closeable0 = (Closeable)this.L$3;
                        closeable1 = (Cursor)this.L$2;
                        list0 = (List)this.L$1;
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_67;
                    }
                    case 4: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                c.closeFinally(closeable2, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 4;
                return i0.emit(list0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    private final int getPageSize(Cursor cursor0) {
        return cursor0.getPosition() == 0 ? this.firstPageSize : this.nextPageSize;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String[] getProjection() {
        return this.columnInterface.getProjection();
    }

    private final String[] getProjectionForFilter(String[] arr_s) {
        return this.mimeTypeFilterQuery == null || b0.contains(arr_s, "mime_type") ? arr_s : ((String[])G.plus(arr_s, "mime_type"));
    }

    private final List getScopeList(Cursor cursor0, int v, int v1) {
        Object object0;
        List list0 = new ArrayList();
        if(cursor0.moveToPosition(v)) {
            while(true) {
                try {
                label_2:
                    object0 = Result.constructor-impl(this.columnInterface.parseMedia(cursor0));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                if(Result.isFailure-impl(object0)) {
                    object0 = null;
                }
                if(((MediaItem)object0) != null) {
                    list0.add(((MediaItem)object0));
                }
                if(cursor0.getPosition() < v + v1 - 1 && cursor0.moveToNext()) {
                    goto label_2;
                }
                break;
            }
        }
        return list0;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelection() {
        return this.columnInterface.getSelection();
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSelectionBy(Long long0) {
        return this.columnInterface.getSelectionBy(long0);
    }

    private final String getSelectionWithFilter(String s) {
        if(this.mimeTypeFilterQuery != null) {
            return T.isBlank(s) ? this.mimeTypeFilterQuery : "(" + s + ") AND " + this.mimeTypeFilterQuery;
        }
        return s;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public String getSortOrder() {
        return this.columnInterface.getSortOrder();
    }

    @SuppressLint({"InlinedApi"})
    public final MediaItem loadCameraPhoto(Uri uri0) {
        MediaItem mediaItem0;
        int v6;
        int v5;
        long v2;
        long v1;
        A.checkNotNullParameter(uri0, "photoUri");
        Uri uri1 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String s = this.getSortOrder();
        Cursor cursor0 = this.contentResolver.query(uri0, new String[]{"_id", "_data", "mime_type", "date_modified", "datetaken", "_size", "orientation", "bucket_id"}, "", null, s);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    ContentValues contentValues0 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
                    Long long0 = contentValues0.getAsLong("_id");
                    String s1 = Uri.withAppendedPath(uri1, String.valueOf(long0)).toString();
                    A.checkNotNullExpressionValue(s1, "toString(...)");
                    A.checkNotNull(long0);
                    long v = (long)long0;
                    String s2 = contentValues0.getAsString("_data");
                    A.checkNotNullExpressionValue(s2, "getAsString(...)");
                    String s3 = contentValues0.getAsString("mime_type");
                    if(s3 == null) {
                        s3 = "";
                    }
                    else {
                        A.checkNotNull(s3);
                    }
                    Long long1 = contentValues0.getAsLong("date_modified");
                    if(long1 == null) {
                        v1 = 0L;
                    }
                    else {
                        A.checkNotNull(long1);
                        v1 = (long)long1;
                    }
                    Long long2 = contentValues0.getAsLong("datetaken");
                    if(long2 == null) {
                        v2 = 0L;
                    }
                    else {
                        A.checkNotNull(long2);
                        v2 = (long)long2;
                    }
                    Integer integer0 = contentValues0.getAsInteger("orientation");
                    int v3 = integer0 == null ? 0 : ((int)integer0);
                    Long long3 = contentValues0.getAsLong("_size");
                    long v4 = long3 == null ? 0L : ((long)long3);
                    Integer integer1 = contentValues0.getAsInteger("width");
                    if(integer1 == null) {
                        v5 = 0;
                    }
                    else {
                        A.checkNotNull(integer1);
                        v5 = (int)integer1;
                    }
                    Integer integer2 = contentValues0.getAsInteger("height");
                    if(integer2 == null) {
                        v6 = 0;
                    }
                    else {
                        A.checkNotNull(integer2);
                        v6 = (int)integer2;
                    }
                    Long long4 = contentValues0.getAsLong("bucket_id");
                    A.checkNotNullExpressionValue(long4, "getAsLong(...)");
                    mediaItem0 = new Photo(v, s2, s1, null, s3, v1, v2, v3, v4, v5, v6, long4.longValue());
                    goto label_55;
                }
                goto label_57;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
        label_55:
            c.closeFinally(cursor0, null);
            return mediaItem0;
        label_57:
            c.closeFinally(cursor0, null);
            return null;
        }
        return null;
    }

    public final MediaItem loadCameraVideo(Uri uri0) {
        MediaItem mediaItem0;
        int v7;
        int v6;
        long v5;
        int v4;
        long v1;
        A.checkNotNullParameter(uri0, "uri");
        String s = this.getSortOrder();
        Cursor cursor0 = this.contentResolver.query(uri0, new String[]{"_id", "_data", "mime_type", "date_modified", "datetaken", "duration", "_size", "width", "height", "bucket_id"}, "", null, s);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    ContentValues contentValues0 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursor0, contentValues0);
                    Uri uri1 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    Long long0 = contentValues0.getAsLong("_id");
                    String s1 = Uri.withAppendedPath(uri1, String.valueOf(long0)).toString();
                    A.checkNotNullExpressionValue(s1, "toString(...)");
                    A.checkNotNull(long0);
                    long v = (long)long0;
                    String s2 = contentValues0.getAsString("_data");
                    A.checkNotNullExpressionValue(s2, "getAsString(...)");
                    String s3 = contentValues0.getAsString("mime_type");
                    if(s3 == null) {
                        s3 = "";
                    }
                    else {
                        A.checkNotNull(s3);
                    }
                    Long long1 = contentValues0.getAsLong("date_modified");
                    if(long1 == null) {
                        v1 = 0L;
                    }
                    else {
                        A.checkNotNull(long1);
                        v1 = (long)long1;
                    }
                    Long long2 = contentValues0.getAsLong("datetaken");
                    long v2 = long2 == null ? 0L : ((long)long2);
                    Integer integer0 = contentValues0.getAsInteger("orientation");
                    int v3 = integer0 == null ? 0 : ((int)integer0);
                    Integer integer1 = contentValues0.getAsInteger("duration");
                    if(integer1 == null) {
                        v4 = 0;
                    }
                    else {
                        A.checkNotNull(integer1);
                        v4 = (int)integer1;
                    }
                    Long long3 = contentValues0.getAsLong("_size");
                    if(long3 == null) {
                        v5 = 0L;
                    }
                    else {
                        A.checkNotNull(long3);
                        v5 = (long)long3;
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
                    if(integer3 == null) {
                        v7 = 0;
                    }
                    else {
                        A.checkNotNull(integer3);
                        v7 = (int)integer3;
                    }
                    Long long4 = contentValues0.getAsLong("bucket_id");
                    A.checkNotNullExpressionValue(long4, "getAsLong(...)");
                    mediaItem0 = new Video(v, s2, s1, s3, v1, v2, v3, v4, v5, v6, v7, long4.longValue());
                    goto label_61;
                }
                goto label_63;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
        label_61:
            c.closeFinally(cursor0, null);
            return mediaItem0;
        label_63:
            c.closeFinally(cursor0, null);
            return null;
        }
        return null;
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public List parseBucket(Cursor cursor0) {
        A.checkNotNullParameter(cursor0, "cursor");
        return this.columnInterface.parseBucket(cursor0);
    }

    @Override  // com.kakao.kphotopicker.loader.column.ColumnInterface
    public MediaItem parseMedia(Cursor cursor0) {
        A.checkNotNullParameter(cursor0, "cursor");
        return this.columnInterface.parseMedia(cursor0);
    }

    private final Cursor queryMediasBy(Long long0) {
        Uri uri0 = this.columnInterface.getContentUri();
        String s = this.getSelectionWithFilter(this.columnInterface.getSelectionBy(long0));
        String[] arr_s = this.columnInterface.getProjection();
        Object[] arr_object = this.excludeMimeTypes.toArray(new String[0]);
        String s1 = this.columnInterface.getSortOrder();
        return this.contentResolver.query(uri0, arr_s, s, ((String[])arr_object), s1);
    }
}

