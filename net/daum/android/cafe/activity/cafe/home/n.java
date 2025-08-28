package net.daum.android.cafe.activity.cafe.home;

import kotlin.jvm.internal.A;

public final class n {
    public static final int $stable;
    public final String a;
    public final CafeProfileRepository.CafeProfileImageType b;

    public n(String s, CafeProfileRepository.CafeProfileImageType cafeProfileRepository$CafeProfileImageType0) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(cafeProfileRepository$CafeProfileImageType0, "type");
        super();
        this.a = s;
        this.b = cafeProfileRepository$CafeProfileImageType0;
    }

    public final String component1() {
        return this.a;
    }

    public final CafeProfileRepository.CafeProfileImageType component2() {
        return this.b;
    }

    public final n copy(String s, CafeProfileRepository.CafeProfileImageType cafeProfileRepository$CafeProfileImageType0) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(cafeProfileRepository$CafeProfileImageType0, "type");
        return new n(s, cafeProfileRepository$CafeProfileImageType0);
    }

    public static n copy$default(n n0, String s, CafeProfileRepository.CafeProfileImageType cafeProfileRepository$CafeProfileImageType0, int v, Object object0) {
        if((v & 1) != 0) {
            s = n0.a;
        }
        if((v & 2) != 0) {
            cafeProfileRepository$CafeProfileImageType0 = n0.b;
        }
        return n0.copy(s, cafeProfileRepository$CafeProfileImageType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        return A.areEqual(this.a, ((n)object0).a) ? this.b == ((n)object0).b : false;
    }

    public final String getPath() {
        return this.a;
    }

    public final CafeProfileRepository.CafeProfileImageType getType() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CafeProfileUploadImage(path=" + this.a + ", type=" + this.b + ")";
    }
}

