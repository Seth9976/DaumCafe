package net.daum.android.cafe.activity.write.article.data.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/LoadDraftResult;", "Lnet/daum/android/cafe/model/RequestResult;", "cdm", "", "addedFiles", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;)V", "getCdm", "()Ljava/lang/String;", "getAddedFiles", "()Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoadDraftResult extends RequestResult {
    public static final int $stable = 8;
    private final AddedFilesFromDraft addedFiles;
    private final String cdm;

    public LoadDraftResult(String s, AddedFilesFromDraft addedFilesFromDraft0) {
        A.checkNotNullParameter(s, "cdm");
        A.checkNotNullParameter(addedFilesFromDraft0, "addedFiles");
        super();
        this.cdm = s;
        this.addedFiles = addedFilesFromDraft0;
    }

    public final String component1() {
        return this.cdm;
    }

    public final AddedFilesFromDraft component2() {
        return this.addedFiles;
    }

    public final LoadDraftResult copy(String s, AddedFilesFromDraft addedFilesFromDraft0) {
        A.checkNotNullParameter(s, "cdm");
        A.checkNotNullParameter(addedFilesFromDraft0, "addedFiles");
        return new LoadDraftResult(s, addedFilesFromDraft0);
    }

    public static LoadDraftResult copy$default(LoadDraftResult loadDraftResult0, String s, AddedFilesFromDraft addedFilesFromDraft0, int v, Object object0) {
        if((v & 1) != 0) {
            s = loadDraftResult0.cdm;
        }
        if((v & 2) != 0) {
            addedFilesFromDraft0 = loadDraftResult0.addedFiles;
        }
        return loadDraftResult0.copy(s, addedFilesFromDraft0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LoadDraftResult)) {
            return false;
        }
        return A.areEqual(this.cdm, ((LoadDraftResult)object0).cdm) ? A.areEqual(this.addedFiles, ((LoadDraftResult)object0).addedFiles) : false;
    }

    public final AddedFilesFromDraft getAddedFiles() {
        return this.addedFiles;
    }

    public final String getCdm() {
        return this.cdm;
    }

    @Override
    public int hashCode() {
        return this.addedFiles.hashCode() + this.cdm.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "LoadDraftResult(cdm=" + this.cdm + ", addedFiles=" + this.addedFiles + ")";
    }
}

