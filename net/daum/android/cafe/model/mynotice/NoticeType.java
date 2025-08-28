package net.daum.android.cafe.model.mynotice;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001A\u00020\u0003J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeType;", "", "type", "", "atype", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getAtype", "concat", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeType {
    public static final int $stable;
    private final String atype;
    private final String type;

    public NoticeType() {
        this(null, null, 3, null);
    }

    public NoticeType(String s, String s1) {
        super();
        this.type = s;
        this.atype = s1;
    }

    public NoticeType(String s, String s1, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        this(s, s1);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.atype;
    }

    public final String concat() {
        return this.atype + this.type;
    }

    public final NoticeType copy(String s, String s1) {
        return new NoticeType(s, s1);
    }

    public static NoticeType copy$default(NoticeType noticeType0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = noticeType0.type;
        }
        if((v & 2) != 0) {
            s1 = noticeType0.atype;
        }
        return noticeType0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticeType)) {
            return false;
        }
        return A.areEqual(this.type, ((NoticeType)object0).type) ? A.areEqual(this.atype, ((NoticeType)object0).atype) : false;
    }

    public final String getAtype() {
        return this.atype;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.type == null ? 0 : this.type.hashCode();
        String s = this.atype;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "NoticeType(type=" + this.type + ", atype=" + this.atype + ")";
    }
}

