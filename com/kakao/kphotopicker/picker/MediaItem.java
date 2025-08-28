package com.kakao.kphotopicker.picker;

import B.e;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B/\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012J\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012R\u0014\u0010\b\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\u0005\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000BR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000BR\u0014\u0010\u0006\u001A\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/kphotopicker/picker/MediaItem;", "Landroid/os/Parcelable;", "id", "", "dateModified", "dataTaken", "orientation", "", "bucketId", "(JJJIJ)V", "getBucketId", "()J", "getDataTaken", "getDateModified", "getId", "getOrientation", "()I", "mimeType", "", "src", "Photo", "Video", "Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class MediaItem implements Parcelable {
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bm\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\f\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\f\u0012\u0006\u0010\u0010\u001A\u00020\f\u0012\u0006\u0010\u0011\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u0019J\u0010\u0010\u001D\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u0019J\u0012\u0010\u001E\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u0019J\u0010\u0010\u001F\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010\u0019J\u0010\u0010 \u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b \u0010\u001BJ\u0010\u0010!\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\u001BJ\u0010\u0010\"\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010\u001BJ\u0010\u0010%\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b%\u0010#J\u0010\u0010&\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b&\u0010#J\u0010\u0010\'\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010\u001BJ\u008A\u0001\u0010(\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\f2\b\b\u0002\u0010\u0010\u001A\u00020\f2\b\b\u0002\u0010\u0011\u001A\u00020\u0003H\u00C6\u0001\u00A2\u0006\u0004\b(\u0010)J\u0010\u0010*\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001A\u00020\fH\u00D6\u0001\u00A2\u0006\u0004\b+\u0010#J\u001A\u0010.\u001A\u00020\u00142\b\u0010-\u001A\u0004\u0018\u00010,H\u00D6\u0003\u00A2\u0006\u0004\b.\u0010/J\u0010\u00100\u001A\u00020\fH\u00D6\u0001\u00A2\u0006\u0004\b0\u0010#J \u00105\u001A\u0002042\u0006\u00102\u001A\u0002012\u0006\u00103\u001A\u00020\fH\u00D6\u0001\u00A2\u0006\u0004\b5\u00106R\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0004\u00107\u001A\u0004\b8\u0010\u001BR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00109\u001A\u0004\b:\u0010\u0019R\u0017\u0010\u0007\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00109\u001A\u0004\b;\u0010\u0019R$\u0010\b\u001A\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\b\u00109\u001A\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R\"\u0010\t\u001A\u00020\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\t\u00109\u001A\u0004\b?\u0010\u0019\"\u0004\b@\u0010>R\u001A\u0010\n\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\n\u00107\u001A\u0004\bA\u0010\u001BR\u001A\u0010\u000B\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u000B\u00107\u001A\u0004\bB\u0010\u001BR\"\u0010\r\u001A\u00020\f8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\r\u0010C\u001A\u0004\bD\u0010#\"\u0004\bE\u0010FR\u0017\u0010\u000E\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u000E\u00107\u001A\u0004\bG\u0010\u001BR\"\u0010\u000F\u001A\u00020\f8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u0010C\u001A\u0004\bH\u0010#\"\u0004\bI\u0010FR\"\u0010\u0010\u001A\u00020\f8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0010\u0010C\u001A\u0004\bJ\u0010#\"\u0004\bK\u0010FR\u001A\u0010\u0011\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0011\u00107\u001A\u0004\bL\u0010\u001B\u00A8\u0006M"}, d2 = {"Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "Lcom/kakao/kphotopicker/picker/MediaItem;", "Landroid/os/Parcelable;", "", "id", "", "data", "uri", "editedPath", "mimeType", "dateModified", "dataTaken", "", "orientation", "fileSize", "width", "height", "bucketId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIJIIJ)V", "", "isGif", "()Z", "isEdited", "output", "()Ljava/lang/String;", "component1", "()J", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()I", "component9", "component10", "component11", "component12", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIJIIJ)Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getId", "Ljava/lang/String;", "getData", "getUri", "getEditedPath", "setEditedPath", "(Ljava/lang/String;)V", "getMimeType", "setMimeType", "getDateModified", "getDataTaken", "I", "getOrientation", "setOrientation", "(I)V", "getFileSize", "getWidth", "setWidth", "getHeight", "setHeight", "getBucketId", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Photo extends MediaItem implements Parcelable {
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public static final class Creator implements Parcelable.Creator {
            public Creator() {
                super();
            }

            public final Photo createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new Photo(parcel0.readLong(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readLong(), parcel0.readLong(), parcel0.readInt(), parcel0.readLong(), parcel0.readInt(), parcel0.readInt(), parcel0.readLong());
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final Photo[] newArray(int v) {
                return new Photo[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }
        }

        public static final Parcelable.Creator CREATOR;
        private final long bucketId;
        private final String data;
        private final long dataTaken;
        private final long dateModified;
        private String editedPath;
        private final long fileSize;
        private int height;
        private final long id;
        private String mimeType;
        private int orientation;
        private final String uri;
        private int width;

        static {
            Photo.CREATOR = new Creator();
        }

        public Photo(long v, String s, String s1, String s2, String s3, long v1, long v2, int v3, long v4, int v5, int v6, long v7) {
            A.checkNotNullParameter(s, "data");
            A.checkNotNullParameter(s1, "uri");
            A.checkNotNullParameter(s3, "mimeType");
            super(v, v1, v2, v3, v7, null);
            this.id = v;
            this.data = s;
            this.uri = s1;
            this.editedPath = s2;
            this.mimeType = s3;
            this.dateModified = v1;
            this.dataTaken = v2;
            this.orientation = v3;
            this.fileSize = v4;
            this.width = v5;
            this.height = v6;
            this.bucketId = v7;
        }

        public Photo(long v, String s, String s1, String s2, String s3, long v1, long v2, int v3, long v4, int v5, int v6, long v7, int v8, s s4) {
            this(v, s, s1, ((v8 & 8) == 0 ? s2 : null), s3, v1, v2, v3, ((v8 & 0x100) == 0 ? v4 : 0L), v5, v6, v7);
        }

        public final long component1() {
            return this.id;
        }

        public final int component10() {
            return this.width;
        }

        public final int component11() {
            return this.height;
        }

        public final long component12() {
            return this.bucketId;
        }

        public final String component2() {
            return this.data;
        }

        public final String component3() {
            return this.uri;
        }

        public final String component4() {
            return this.editedPath;
        }

        public final String component5() {
            return this.mimeType;
        }

        public final long component6() {
            return this.dateModified;
        }

        public final long component7() {
            return this.dataTaken;
        }

        public final int component8() {
            return this.orientation;
        }

        public final long component9() {
            return this.fileSize;
        }

        public final Photo copy(long v, String s, String s1, String s2, String s3, long v1, long v2, int v3, long v4, int v5, int v6, long v7) {
            A.checkNotNullParameter(s, "data");
            A.checkNotNullParameter(s1, "uri");
            A.checkNotNullParameter(s3, "mimeType");
            return new Photo(v, s, s1, s2, s3, v1, v2, v3, v4, v5, v6, v7);
        }

        public static Photo copy$default(Photo mediaItem$Photo0, long v, String s, String s1, String s2, String s3, long v1, long v2, int v3, long v4, int v5, int v6, long v7, int v8, Object object0) {
            long v9 = (v8 & 1) == 0 ? v : mediaItem$Photo0.id;
            String s4 = (v8 & 2) == 0 ? s : mediaItem$Photo0.data;
            String s5 = (v8 & 4) == 0 ? s1 : mediaItem$Photo0.uri;
            String s6 = (v8 & 8) == 0 ? s2 : mediaItem$Photo0.editedPath;
            String s7 = (v8 & 16) == 0 ? s3 : mediaItem$Photo0.mimeType;
            long v10 = (v8 & 0x20) == 0 ? v1 : mediaItem$Photo0.dateModified;
            long v11 = (v8 & 0x40) == 0 ? v2 : mediaItem$Photo0.dataTaken;
            int v12 = (v8 & 0x80) == 0 ? v3 : mediaItem$Photo0.orientation;
            long v13 = (v8 & 0x100) == 0 ? v4 : mediaItem$Photo0.fileSize;
            int v14 = (v8 & 0x200) == 0 ? v5 : mediaItem$Photo0.width;
            int v15 = (v8 & 0x400) == 0 ? v6 : mediaItem$Photo0.height;
            return (v8 & 0x800) == 0 ? mediaItem$Photo0.copy(v9, s4, s5, s6, s7, v10, v11, v12, v13, v14, v15, v7) : mediaItem$Photo0.copy(v9, s4, s5, s6, s7, v10, v11, v12, v13, v14, v15, mediaItem$Photo0.bucketId);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Photo)) {
                return false;
            }
            if(this.id != ((Photo)object0).id) {
                return false;
            }
            if(!A.areEqual(this.data, ((Photo)object0).data)) {
                return false;
            }
            if(!A.areEqual(this.uri, ((Photo)object0).uri)) {
                return false;
            }
            if(!A.areEqual(this.editedPath, ((Photo)object0).editedPath)) {
                return false;
            }
            if(!A.areEqual(this.mimeType, ((Photo)object0).mimeType)) {
                return false;
            }
            if(this.dateModified != ((Photo)object0).dateModified) {
                return false;
            }
            if(this.dataTaken != ((Photo)object0).dataTaken) {
                return false;
            }
            if(this.orientation != ((Photo)object0).orientation) {
                return false;
            }
            if(this.fileSize != ((Photo)object0).fileSize) {
                return false;
            }
            if(this.width != ((Photo)object0).width) {
                return false;
            }
            return this.height == ((Photo)object0).height ? this.bucketId == ((Photo)object0).bucketId : false;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getBucketId() {
            return this.bucketId;
        }

        public final String getData() {
            return this.data;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getDataTaken() {
            return this.dataTaken;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getDateModified() {
            return this.dateModified;
        }

        public final String getEditedPath() {
            return this.editedPath;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final int getHeight() {
            return this.height;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getId() {
            return this.id;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public int getOrientation() {
            return this.orientation;
        }

        public final String getUri() {
            return this.uri;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.data), 0x1F, this.uri);
            return this.editedPath == null ? Long.hashCode(this.bucketId) + j0.c(this.height, j0.c(this.width, a.c(j0.c(this.orientation, a.c(a.c(j0.e(v * 0x1F, 0x1F, this.mimeType), 0x1F, this.dateModified), 0x1F, this.dataTaken), 0x1F), 0x1F, this.fileSize), 0x1F), 0x1F) : Long.hashCode(this.bucketId) + j0.c(this.height, j0.c(this.width, a.c(j0.c(this.orientation, a.c(a.c(j0.e((v + this.editedPath.hashCode()) * 0x1F, 0x1F, this.mimeType), 0x1F, this.dateModified), 0x1F, this.dataTaken), 0x1F), 0x1F, this.fileSize), 0x1F), 0x1F);
        }

        public final boolean isEdited() {
            return this.editedPath == null || this.editedPath.length() == 0 ? 0 : 1;
        }

        public final boolean isGif() {
            return T.contains$default(this.mimeType, "gif", false, 2, null);
        }

        public final String output() {
            if(this.isEdited()) {
                String s = this.editedPath;
                A.checkNotNull(s);
                return s;
            }
            return this.data;
        }

        public final void setEditedPath(String s) {
            this.editedPath = s;
        }

        public final void setHeight(int v) {
            this.height = v;
        }

        public final void setMimeType(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.mimeType = s;
        }

        public void setOrientation(int v) {
            this.orientation = v;
        }

        public final void setWidth(int v) {
            this.width = v;
        }

        @Override
        public String toString() {
            String s = this.editedPath;
            String s1 = this.mimeType;
            int v = this.orientation;
            int v1 = this.width;
            int v2 = this.height;
            StringBuilder stringBuilder0 = z.n("Photo(id=", this.id, ", data=", this.data);
            z.z(stringBuilder0, ", uri=", this.uri, ", editedPath=", s);
            stringBuilder0.append(", mimeType=");
            stringBuilder0.append(s1);
            stringBuilder0.append(", dateModified=");
            stringBuilder0.append(this.dateModified);
            stringBuilder0.append(", dataTaken=");
            stringBuilder0.append(this.dataTaken);
            stringBuilder0.append(", orientation=");
            stringBuilder0.append(v);
            stringBuilder0.append(", fileSize=");
            stringBuilder0.append(this.fileSize);
            stringBuilder0.append(", width=");
            stringBuilder0.append(v1);
            stringBuilder0.append(", height=");
            stringBuilder0.append(v2);
            stringBuilder0.append(", bucketId=");
            stringBuilder0.append(this.bucketId);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeLong(this.id);
            parcel0.writeString(this.data);
            parcel0.writeString(this.uri);
            parcel0.writeString(this.editedPath);
            parcel0.writeString(this.mimeType);
            parcel0.writeLong(this.dateModified);
            parcel0.writeLong(this.dataTaken);
            parcel0.writeInt(this.orientation);
            parcel0.writeLong(this.fileSize);
            parcel0.writeInt(this.width);
            parcel0.writeInt(this.height);
            parcel0.writeLong(this.bucketId);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bg\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u000B\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u000B\u0012\u0006\u0010\u0010\u001A\u00020\u000B\u0012\u0006\u0010\u0011\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001A\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u0015J\u0010\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u0015J\u0010\u0010\u001C\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001DJ\u0010\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010\u0015J\u0010\u0010 \u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b \u0010\u001DJ\u0010\u0010!\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\u001DJ\u0010\u0010\"\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010\u0015J\u0088\u0001\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u000B2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u000B2\b\b\u0002\u0010\u0010\u001A\u00020\u000B2\b\b\u0002\u0010\u0011\u001A\u00020\u0003H\u00C6\u0001\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010\u0017J\u0010\u0010&\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\u001DJ\u001A\u0010*\u001A\u00020)2\b\u0010(\u001A\u0004\u0018\u00010\'H\u00D6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b,\u0010\u001DJ \u00101\u001A\u0002002\u0006\u0010.\u001A\u00020-2\u0006\u0010/\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b1\u00102R\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0004\u00103\u001A\u0004\b4\u0010\u0015R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00105\u001A\u0004\b6\u0010\u0017R\u0017\u0010\u0007\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00105\u001A\u0004\b7\u0010\u0017R\u0017\u0010\b\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\b\u00105\u001A\u0004\b8\u0010\u0017R\u001A\u0010\t\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\t\u00103\u001A\u0004\b9\u0010\u0015R\u001A\u0010\n\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\n\u00103\u001A\u0004\b:\u0010\u0015R\"\u0010\f\u001A\u00020\u000B8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\f\u0010;\u001A\u0004\b<\u0010\u001D\"\u0004\b=\u0010>R\u0017\u0010\r\u001A\u00020\u000B8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010;\u001A\u0004\b?\u0010\u001DR\u0017\u0010\u000E\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u000E\u00103\u001A\u0004\b@\u0010\u0015R\u0017\u0010\u000F\u001A\u00020\u000B8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010;\u001A\u0004\bA\u0010\u001DR\u0017\u0010\u0010\u001A\u00020\u000B8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010;\u001A\u0004\bB\u0010\u001DR\u001A\u0010\u0011\u001A\u00020\u00038\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0011\u00103\u001A\u0004\bC\u0010\u0015\u00A8\u0006D"}, d2 = {"Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "Lcom/kakao/kphotopicker/picker/MediaItem;", "Landroid/os/Parcelable;", "", "id", "", "data", "uri", "mimeType", "dateModified", "dataTaken", "", "orientation", "duration", "fileSize", "width", "height", "bucketId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIJIIJ)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()I", "component8", "component9", "component10", "component11", "component12", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIJIIJ)Lcom/kakao/kphotopicker/picker/MediaItem$Video;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getId", "Ljava/lang/String;", "getData", "getUri", "getMimeType", "getDateModified", "getDataTaken", "I", "getOrientation", "setOrientation", "(I)V", "getDuration", "getFileSize", "getWidth", "getHeight", "getBucketId", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Video extends MediaItem implements Parcelable {
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public static final class com.kakao.kphotopicker.picker.MediaItem.Video.Creator implements Parcelable.Creator {
            public com.kakao.kphotopicker.picker.MediaItem.Video.Creator() {
                super();
            }

            public final Video createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new Video(parcel0.readLong(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readLong(), parcel0.readLong(), parcel0.readInt(), parcel0.readInt(), parcel0.readLong(), parcel0.readInt(), parcel0.readInt(), parcel0.readLong());
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final Video[] newArray(int v) {
                return new Video[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }
        }

        public static final Parcelable.Creator CREATOR;
        private final long bucketId;
        private final String data;
        private final long dataTaken;
        private final long dateModified;
        private final int duration;
        private final long fileSize;
        private final int height;
        private final long id;
        private final String mimeType;
        private int orientation;
        private final String uri;
        private final int width;

        static {
            Video.CREATOR = new com.kakao.kphotopicker.picker.MediaItem.Video.Creator();
        }

        public Video(long v, String s, String s1, String s2, long v1, long v2, int v3, int v4, long v5, int v6, int v7, long v8) {
            A.checkNotNullParameter(s, "data");
            A.checkNotNullParameter(s1, "uri");
            A.checkNotNullParameter(s2, "mimeType");
            super(v, v1, v2, v3, v8, null);
            this.id = v;
            this.data = s;
            this.uri = s1;
            this.mimeType = s2;
            this.dateModified = v1;
            this.dataTaken = v2;
            this.orientation = v3;
            this.duration = v4;
            this.fileSize = v5;
            this.width = v6;
            this.height = v7;
            this.bucketId = v8;
        }

        public final long component1() {
            return this.id;
        }

        public final int component10() {
            return this.width;
        }

        public final int component11() {
            return this.height;
        }

        public final long component12() {
            return this.bucketId;
        }

        public final String component2() {
            return this.data;
        }

        public final String component3() {
            return this.uri;
        }

        public final String component4() {
            return this.mimeType;
        }

        public final long component5() {
            return this.dateModified;
        }

        public final long component6() {
            return this.dataTaken;
        }

        public final int component7() {
            return this.orientation;
        }

        public final int component8() {
            return this.duration;
        }

        public final long component9() {
            return this.fileSize;
        }

        public final Video copy(long v, String s, String s1, String s2, long v1, long v2, int v3, int v4, long v5, int v6, int v7, long v8) {
            A.checkNotNullParameter(s, "data");
            A.checkNotNullParameter(s1, "uri");
            A.checkNotNullParameter(s2, "mimeType");
            return new Video(v, s, s1, s2, v1, v2, v3, v4, v5, v6, v7, v8);
        }

        public static Video copy$default(Video mediaItem$Video0, long v, String s, String s1, String s2, long v1, long v2, int v3, int v4, long v5, int v6, int v7, long v8, int v9, Object object0) {
            long v10 = (v9 & 1) == 0 ? v : mediaItem$Video0.id;
            String s3 = (v9 & 2) == 0 ? s : mediaItem$Video0.data;
            String s4 = (v9 & 4) == 0 ? s1 : mediaItem$Video0.uri;
            String s5 = (v9 & 8) == 0 ? s2 : mediaItem$Video0.mimeType;
            long v11 = (v9 & 16) == 0 ? v1 : mediaItem$Video0.dateModified;
            long v12 = (v9 & 0x20) == 0 ? v2 : mediaItem$Video0.dataTaken;
            int v13 = (v9 & 0x40) == 0 ? v3 : mediaItem$Video0.orientation;
            int v14 = (v9 & 0x80) == 0 ? v4 : mediaItem$Video0.duration;
            long v15 = (v9 & 0x100) == 0 ? v5 : mediaItem$Video0.fileSize;
            int v16 = (v9 & 0x200) == 0 ? v6 : mediaItem$Video0.width;
            int v17 = (v9 & 0x400) == 0 ? v7 : mediaItem$Video0.height;
            return (v9 & 0x800) == 0 ? mediaItem$Video0.copy(v10, s3, s4, s5, v11, v12, v13, v14, v15, v16, v17, v8) : mediaItem$Video0.copy(v10, s3, s4, s5, v11, v12, v13, v14, v15, v16, v17, mediaItem$Video0.bucketId);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Video)) {
                return false;
            }
            if(this.id != ((Video)object0).id) {
                return false;
            }
            if(!A.areEqual(this.data, ((Video)object0).data)) {
                return false;
            }
            if(!A.areEqual(this.uri, ((Video)object0).uri)) {
                return false;
            }
            if(!A.areEqual(this.mimeType, ((Video)object0).mimeType)) {
                return false;
            }
            if(this.dateModified != ((Video)object0).dateModified) {
                return false;
            }
            if(this.dataTaken != ((Video)object0).dataTaken) {
                return false;
            }
            if(this.orientation != ((Video)object0).orientation) {
                return false;
            }
            if(this.duration != ((Video)object0).duration) {
                return false;
            }
            if(this.fileSize != ((Video)object0).fileSize) {
                return false;
            }
            if(this.width != ((Video)object0).width) {
                return false;
            }
            return this.height == ((Video)object0).height ? this.bucketId == ((Video)object0).bucketId : false;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getBucketId() {
            return this.bucketId;
        }

        public final String getData() {
            return this.data;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getDataTaken() {
            return this.dataTaken;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getDateModified() {
            return this.dateModified;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final int getHeight() {
            return this.height;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public long getId() {
            return this.id;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        @Override  // com.kakao.kphotopicker.picker.MediaItem
        public int getOrientation() {
            return this.orientation;
        }

        public final String getUri() {
            return this.uri;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(this.bucketId) + j0.c(this.height, j0.c(this.width, a.c(j0.c(this.duration, j0.c(this.orientation, a.c(a.c(j0.e(j0.e(j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.data), 0x1F, this.uri), 0x1F, this.mimeType), 0x1F, this.dateModified), 0x1F, this.dataTaken), 0x1F), 0x1F), 0x1F, this.fileSize), 0x1F), 0x1F);
        }

        public void setOrientation(int v) {
            this.orientation = v;
        }

        @Override
        public String toString() {
            int v = this.orientation;
            StringBuilder stringBuilder0 = z.n("Video(id=", this.id, ", data=", this.data);
            z.z(stringBuilder0, ", uri=", this.uri, ", mimeType=", this.mimeType);
            stringBuilder0.append(", dateModified=");
            stringBuilder0.append(this.dateModified);
            stringBuilder0.append(", dataTaken=");
            stringBuilder0.append(this.dataTaken);
            stringBuilder0.append(", orientation=");
            stringBuilder0.append(v);
            stringBuilder0.append(", duration=");
            stringBuilder0.append(this.duration);
            stringBuilder0.append(", fileSize=");
            stringBuilder0.append(this.fileSize);
            stringBuilder0.append(", width=");
            stringBuilder0.append(this.width);
            stringBuilder0.append(", height=");
            stringBuilder0.append(this.height);
            stringBuilder0.append(", bucketId=");
            return e.n(this.bucketId, ")", stringBuilder0);
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeLong(this.id);
            parcel0.writeString(this.data);
            parcel0.writeString(this.uri);
            parcel0.writeString(this.mimeType);
            parcel0.writeLong(this.dateModified);
            parcel0.writeLong(this.dataTaken);
            parcel0.writeInt(this.orientation);
            parcel0.writeInt(this.duration);
            parcel0.writeLong(this.fileSize);
            parcel0.writeInt(this.width);
            parcel0.writeInt(this.height);
            parcel0.writeLong(this.bucketId);
        }
    }

    private final long bucketId;
    private final long dataTaken;
    private final long dateModified;
    private final long id;
    private final int orientation;

    private MediaItem(long v, long v1, long v2, int v3, long v4) {
        super();
        this.id = v;
        this.dateModified = v1;
        this.dataTaken = v2;
        this.orientation = v3;
        this.bucketId = v4;
    }

    public MediaItem(long v, long v1, long v2, int v3, long v4, s s0) {
        this(v, v1, v2, v3, v4);
    }

    public long getBucketId() {
        return this.bucketId;
    }

    public long getDataTaken() {
        return this.dataTaken;
    }

    public long getDateModified() {
        return this.dateModified;
    }

    public long getId() {
        return this.id;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public final String mimeType() {
        if(this instanceof Photo) {
            return ((Photo)this).getMimeType();
        }
        return this instanceof Video ? ((Video)this).getMimeType() : null;
    }

    public final String src() {
        if(this instanceof Photo) {
            return ((Photo)this).output();
        }
        if(this instanceof Video) {
            String s = ((Video)this).getData();
            return s == null || T.isBlank(s) ? ((Video)this).getUri() : ((Video)this).getData();
        }
        return null;
    }
}

