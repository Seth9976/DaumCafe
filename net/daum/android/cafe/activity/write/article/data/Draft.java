package net.daum.android.cafe.activity.write.article.data;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\bHÆ\u0003J1\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/Draft;", "Ljava/io/Serializable;", "id", "", "title", "", "cdm", "addedFiles", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCdm", "getAddedFiles", "()Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Draft implements Serializable {
    public static final int $stable = 8;
    private final AddedFilesFromDraft addedFiles;
    private final String cdm;
    private final long id;
    private String title;

    public Draft(long v, String s, String s1, AddedFilesFromDraft addedFilesFromDraft0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "cdm");
        A.checkNotNullParameter(addedFilesFromDraft0, "addedFiles");
        super();
        this.id = v;
        this.title = s;
        this.cdm = s1;
        this.addedFiles = addedFilesFromDraft0;
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.cdm;
    }

    public final AddedFilesFromDraft component4() {
        return this.addedFiles;
    }

    public final Draft copy(long v, String s, String s1, AddedFilesFromDraft addedFilesFromDraft0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "cdm");
        A.checkNotNullParameter(addedFilesFromDraft0, "addedFiles");
        return new Draft(v, s, s1, addedFilesFromDraft0);
    }

    public static Draft copy$default(Draft draft0, long v, String s, String s1, AddedFilesFromDraft addedFilesFromDraft0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = draft0.id;
        }
        if((v1 & 2) != 0) {
            s = draft0.title;
        }
        if((v1 & 4) != 0) {
            s1 = draft0.cdm;
        }
        if((v1 & 8) != 0) {
            addedFilesFromDraft0 = draft0.addedFiles;
        }
        return draft0.copy(v, s, s1, addedFilesFromDraft0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Draft)) {
            return false;
        }
        if(this.id != ((Draft)object0).id) {
            return false;
        }
        if(!A.areEqual(this.title, ((Draft)object0).title)) {
            return false;
        }
        return A.areEqual(this.cdm, ((Draft)object0).cdm) ? A.areEqual(this.addedFiles, ((Draft)object0).addedFiles) : false;
    }

    public final AddedFilesFromDraft getAddedFiles() {
        return this.addedFiles;
    }

    public final String getCdm() {
        return this.cdm;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.addedFiles.hashCode() + j0.e(j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.title), 0x1F, this.cdm);
    }

    public final void setTitle(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.title = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("Draft(id=", this.id, ", title=", this.title);
        stringBuilder0.append(", cdm=");
        stringBuilder0.append(this.cdm);
        stringBuilder0.append(", addedFiles=");
        stringBuilder0.append(this.addedFiles);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

