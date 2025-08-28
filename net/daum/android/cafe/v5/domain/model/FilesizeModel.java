package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/FilesizeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "original", "", "service", "<init>", "(II)V", "getOriginal", "()I", "getService", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FilesizeModel implements a {
    public static final int $stable;
    private final int original;
    private final int service;

    public FilesizeModel(int v, int v1) {
        super();
        this.original = v;
        this.service = v1;
    }

    public final int component1() {
        return this.original;
    }

    public final int component2() {
        return this.service;
    }

    public final FilesizeModel copy(int v, int v1) {
        return new FilesizeModel(v, v1);
    }

    public static FilesizeModel copy$default(FilesizeModel filesizeModel0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = filesizeModel0.original;
        }
        if((v2 & 2) != 0) {
            v1 = filesizeModel0.service;
        }
        return filesizeModel0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FilesizeModel)) {
            return false;
        }
        return this.original == ((FilesizeModel)object0).original ? this.service == ((FilesizeModel)object0).service : false;
    }

    public final int getOriginal() {
        return this.original;
    }

    public final int getService() {
        return this.service;
    }

    @Override
    public int hashCode() {
        return this.service + this.original * 0x1F;
    }

    @Override
    public String toString() {
        return "FilesizeModel(original=" + this.original + ", service=" + this.service + ")";
    }
}

