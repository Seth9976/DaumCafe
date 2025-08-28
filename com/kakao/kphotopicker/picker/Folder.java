package com.kakao.kphotopicker.picker;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u001B\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0007HÆ\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001F\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JD\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001A\u00020\u0007HÖ\u0001J\u0006\u0010&\u001A\u00020#J\t\u0010\'\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001E\u0010\t\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u0010\n\u0002\u0010\u0017\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001C\u0010\b\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u000E\"\u0004\b\u0019\u0010\u001A¨\u0006)"}, d2 = {"Lcom/kakao/kphotopicker/picker/Folder;", "", "bucketId", "", "bucketName", "", "bucketSize", "", "thumbnailUrl", "dateModified", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/Long;)V", "getBucketId", "()J", "getBucketName", "()Ljava/lang/String;", "getBucketSize", "()I", "setBucketSize", "(I)V", "getDateModified", "()Ljava/lang/Long;", "setDateModified", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getThumbnailUrl", "setThumbnailUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/Long;)Lcom/kakao/kphotopicker/picker/Folder;", "equals", "", "other", "hashCode", "isAllItemsFolder", "toString", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Folder {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001A\u00020\u00042\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kphotopicker/picker/Folder$Companion;", "", "()V", "getAllItemsFolder", "Lcom/kakao/kphotopicker/picker/Folder;", "list", "", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Folder getAllItemsFolder(List list0) {
            A.checkNotNullParameter(list0, "list");
            int v = 0;
            for(Object object0: list0) {
                v += ((Folder)object0).getBucketSize();
            }
            Folder folder0 = (Folder)s0.firstOrNull(list0);
            String s = folder0 == null ? null : folder0.getThumbnailUrl();
            Folder folder1 = (Folder)s0.firstOrNull(list0);
            return folder1 == null ? new Folder(-1L, "", v, s, null) : new Folder(-1L, "", v, s, folder1.getDateModified());
        }
    }

    public static final Companion Companion;
    private final long bucketId;
    private final String bucketName;
    private int bucketSize;
    private Long dateModified;
    private String thumbnailUrl;

    static {
        Folder.Companion = new Companion(null);
    }

    public Folder(long v, String s, int v1, String s1, Long long0) {
        A.checkNotNullParameter(s, "bucketName");
        super();
        this.bucketId = v;
        this.bucketName = s;
        this.bucketSize = v1;
        this.thumbnailUrl = s1;
        this.dateModified = long0;
    }

    public Folder(long v, String s, int v1, String s1, Long long0, int v2, s s2) {
        if((v2 & 2) != 0) {
            s = "";
        }
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        this(v, s, v1, ((v2 & 8) == 0 ? s1 : null), ((v2 & 16) == 0 ? long0 : null));
    }

    public final long component1() {
        return this.bucketId;
    }

    public final String component2() {
        return this.bucketName;
    }

    public final int component3() {
        return this.bucketSize;
    }

    public final String component4() {
        return this.thumbnailUrl;
    }

    public final Long component5() {
        return this.dateModified;
    }

    public final Folder copy(long v, String s, int v1, String s1, Long long0) {
        A.checkNotNullParameter(s, "bucketName");
        return new Folder(v, s, v1, s1, long0);
    }

    public static Folder copy$default(Folder folder0, long v, String s, int v1, String s1, Long long0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = folder0.bucketId;
        }
        if((v2 & 2) != 0) {
            s = folder0.bucketName;
        }
        if((v2 & 4) != 0) {
            v1 = folder0.bucketSize;
        }
        if((v2 & 8) != 0) {
            s1 = folder0.thumbnailUrl;
        }
        if((v2 & 16) != 0) {
            long0 = folder0.dateModified;
        }
        return folder0.copy(v, s, v1, s1, long0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Folder)) {
            return false;
        }
        if(this.bucketId != ((Folder)object0).bucketId) {
            return false;
        }
        if(!A.areEqual(this.bucketName, ((Folder)object0).bucketName)) {
            return false;
        }
        if(this.bucketSize != ((Folder)object0).bucketSize) {
            return false;
        }
        return A.areEqual(this.thumbnailUrl, ((Folder)object0).thumbnailUrl) ? A.areEqual(this.dateModified, ((Folder)object0).dateModified) : false;
    }

    public final long getBucketId() {
        return this.bucketId;
    }

    public final String getBucketName() {
        return this.bucketName;
    }

    public final int getBucketSize() {
        return this.bucketSize;
    }

    public final Long getDateModified() {
        return this.dateModified;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.bucketSize, j0.e(Long.hashCode(this.bucketId) * 0x1F, 0x1F, this.bucketName), 0x1F);
        int v1 = 0;
        int v2 = this.thumbnailUrl == null ? 0 : this.thumbnailUrl.hashCode();
        Long long0 = this.dateModified;
        if(long0 != null) {
            v1 = long0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    public final boolean isAllItemsFolder() {
        return this.bucketId == -1L;
    }

    public final void setBucketSize(int v) {
        this.bucketSize = v;
    }

    public final void setDateModified(Long long0) {
        this.dateModified = long0;
    }

    public final void setThumbnailUrl(String s) {
        this.thumbnailUrl = s;
    }

    @Override
    public String toString() {
        int v = this.bucketSize;
        String s = this.thumbnailUrl;
        Long long0 = this.dateModified;
        StringBuilder stringBuilder0 = z.n("Folder(bucketId=", this.bucketId, ", bucketName=", this.bucketName);
        stringBuilder0.append(", bucketSize=");
        stringBuilder0.append(v);
        stringBuilder0.append(", thumbnailUrl=");
        stringBuilder0.append(s);
        stringBuilder0.append(", dateModified=");
        stringBuilder0.append(long0);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

