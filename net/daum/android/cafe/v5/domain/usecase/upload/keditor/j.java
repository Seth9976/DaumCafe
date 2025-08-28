package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success;

public final class j extends l {
    public static final int $stable;
    public final Success a;
    public final String b;

    public j(Success fileUploadStatusModel$Success0, String s) {
        A.checkNotNullParameter(fileUploadStatusModel$Success0, "status");
        A.checkNotNullParameter(s, "originalFileName");
        super(null);
        this.a = fileUploadStatusModel$Success0;
        this.b = s;
    }

    public final Success component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final j copy(Success fileUploadStatusModel$Success0, String s) {
        A.checkNotNullParameter(fileUploadStatusModel$Success0, "status");
        A.checkNotNullParameter(s, "originalFileName");
        return new j(fileUploadStatusModel$Success0, s);
    }

    public static j copy$default(j j0, Success fileUploadStatusModel$Success0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            fileUploadStatusModel$Success0 = j0.a;
        }
        if((v & 2) != 0) {
            s = j0.b;
        }
        return j0.copy(fileUploadStatusModel$Success0, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.a, ((j)object0).a) ? A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final String getOriginalFileName() {
        return this.b;
    }

    public final Success getStatus() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "SingleItemUploaded(status=" + this.a + ", originalFileName=" + this.b + ")";
    }
}

