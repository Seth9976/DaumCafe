package net.daum.android.cafe.activity.write.article.data.dto.article;

import androidx.compose.animation.j0;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\f¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "Ljava/io/Serializable;", "files", "", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AttachFileFromDraft;", "images", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/ImageFileFromDraft;", "videos", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/MovieFileFromDraft;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFiles", "()Ljava/util/List;", "getImages", "getVideos", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AddedFilesFromDraft implements Serializable {
    public static final int $stable = 8;
    private final List files;
    private final List images;
    private final List videos;

    public AddedFilesFromDraft(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "files");
        A.checkNotNullParameter(list1, "images");
        A.checkNotNullParameter(list2, "videos");
        super();
        this.files = list0;
        this.images = list1;
        this.videos = list2;
    }

    public final List component1() {
        return this.files;
    }

    public final List component2() {
        return this.images;
    }

    public final List component3() {
        return this.videos;
    }

    public final AddedFilesFromDraft copy(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "files");
        A.checkNotNullParameter(list1, "images");
        A.checkNotNullParameter(list2, "videos");
        return new AddedFilesFromDraft(list0, list1, list2);
    }

    public static AddedFilesFromDraft copy$default(AddedFilesFromDraft addedFilesFromDraft0, List list0, List list1, List list2, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = addedFilesFromDraft0.files;
        }
        if((v & 2) != 0) {
            list1 = addedFilesFromDraft0.images;
        }
        if((v & 4) != 0) {
            list2 = addedFilesFromDraft0.videos;
        }
        return addedFilesFromDraft0.copy(list0, list1, list2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AddedFilesFromDraft)) {
            return false;
        }
        if(!A.areEqual(this.files, ((AddedFilesFromDraft)object0).files)) {
            return false;
        }
        return A.areEqual(this.images, ((AddedFilesFromDraft)object0).images) ? A.areEqual(this.videos, ((AddedFilesFromDraft)object0).videos) : false;
    }

    public final List getFiles() {
        return this.files;
    }

    public final List getImages() {
        return this.images;
    }

    public final List getVideos() {
        return this.videos;
    }

    @Override
    public int hashCode() {
        return this.videos.hashCode() + j0.i(this.images, this.files.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AddedFilesFromDraft(files=");
        stringBuilder0.append(this.files);
        stringBuilder0.append(", images=");
        stringBuilder0.append(this.images);
        stringBuilder0.append(", videos=");
        return d.d(stringBuilder0, this.videos, ")");
    }
}

