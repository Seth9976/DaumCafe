package net.daum.android.cafe.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\r\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00032\b\u0010\u0010\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/model/ReadState;", "", "read", "", "readCommentId", "", "<init>", "(ZLjava/lang/String;)V", "getRead", "()Z", "getReadCommentId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ReadState {
    public static final int $stable;
    private final boolean read;
    private final String readCommentId;

    public ReadState(boolean z, String s) {
        super();
        this.read = z;
        this.readCommentId = s;
    }

    public final boolean component1() {
        return this.read;
    }

    public final String component2() {
        return this.readCommentId;
    }

    public final ReadState copy(boolean z, String s) {
        return new ReadState(z, s);
    }

    public static ReadState copy$default(ReadState readState0, boolean z, String s, int v, Object object0) {
        if((v & 1) != 0) {
            z = readState0.read;
        }
        if((v & 2) != 0) {
            s = readState0.readCommentId;
        }
        return readState0.copy(z, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ReadState)) {
            return false;
        }
        return this.read == ((ReadState)object0).read ? A.areEqual(this.readCommentId, ((ReadState)object0).readCommentId) : false;
    }

    public final boolean getRead() {
        return this.read;
    }

    public final String getReadCommentId() {
        return this.readCommentId;
    }

    @Override
    public int hashCode() {
        int v = Boolean.hashCode(this.read);
        return this.readCommentId == null ? v * 0x1F : v * 0x1F + this.readCommentId.hashCode();
    }

    @Override
    public String toString() {
        return "ReadState(read=" + this.read + ", readCommentId=" + this.readCommentId + ")";
    }
}

