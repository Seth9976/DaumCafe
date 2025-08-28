package com.kakao.adfit.f;

import com.kakao.adfit.n.f;
import java.util.UUID;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class i {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final i a() {
            return i.c;
        }

        public final i a(String s) {
            String s1;
            A.checkNotNullParameter(s, "uuid");
            if(s.length() == 0x20) {
                s1 = new StringBuilder(s).insert(8, "-").insert(13, "-").insert(18, "-").insert(23, "-").toString();
                A.checkNotNullExpressionValue(s1, "StringBuilder(id)\n      …              .toString()");
            }
            else {
                s1 = s;
            }
            try {
                if(s1.length() == 36) {
                    UUID uUID0 = UUID.fromString(s1);
                    A.checkNotNullExpressionValue(uUID0, "fromString(id)");
                    return new i(uUID0, null);
                }
            }
            catch(Exception unused_ex) {
            }
            f.e(("String representation of MatrixId has either 32 (UUID no dashes) or 36 characters long (completed UUID). [UUID = " + s + ']'));
            return null;
        }

        public final i b() {
            UUID uUID0 = UUID.randomUUID();
            A.checkNotNullExpressionValue(uUID0, "randomUUID()");
            return new i(uUID0, null);
        }
    }

    private final UUID a;
    public static final a b;
    private static final i c;

    static {
        i.b = new a(null);
        i.c = new i(new UUID(0L, 0L));
    }

    private i(UUID uUID0) {
        super();
        this.a = uUID0;
    }

    public i(UUID uUID0, s s0) {
        this(uUID0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof i && this.a.compareTo(((i)object0).a) == 0;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        String s = this.a.toString();
        A.checkNotNullExpressionValue(s, "uuid.toString()");
        return N.replace$default(s, "-", "", false, 4, null);
    }
}

