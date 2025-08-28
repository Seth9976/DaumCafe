package ee;

import kotlin.jvm.internal.A;
import okio.ByteString;

public final class c {
    public static final b Companion = null;
    public static final ByteString PSEUDO_PREFIX = null;
    public static final ByteString RESPONSE_STATUS = null;
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final ByteString TARGET_AUTHORITY = null;
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final ByteString TARGET_METHOD = null;
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final ByteString TARGET_PATH = null;
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final ByteString TARGET_SCHEME = null;
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    public final ByteString name;
    public final ByteString value;

    static {
        c.Companion = new b(null);
        c.PSEUDO_PREFIX = ByteString.Companion.encodeUtf8(":");
        c.RESPONSE_STATUS = ByteString.Companion.encodeUtf8(":status");
        c.TARGET_METHOD = ByteString.Companion.encodeUtf8(":method");
        c.TARGET_PATH = ByteString.Companion.encodeUtf8(":path");
        c.TARGET_SCHEME = ByteString.Companion.encodeUtf8(":scheme");
        c.TARGET_AUTHORITY = ByteString.Companion.encodeUtf8(":authority");
    }

    public c(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        this(ByteString.Companion.encodeUtf8(s), ByteString.Companion.encodeUtf8(s1));
    }

    public c(ByteString byteString0, String s) {
        A.checkNotNullParameter(byteString0, "name");
        A.checkNotNullParameter(s, "value");
        this(byteString0, ByteString.Companion.encodeUtf8(s));
    }

    public c(ByteString byteString0, ByteString byteString1) {
        A.checkNotNullParameter(byteString0, "name");
        A.checkNotNullParameter(byteString1, "value");
        super();
        this.name = byteString0;
        this.value = byteString1;
        this.hpackSize = byteString1.size() + (byteString0.size() + 0x20);
    }

    public final ByteString component1() {
        return this.name;
    }

    public final ByteString component2() {
        return this.value;
    }

    public final c copy(ByteString byteString0, ByteString byteString1) {
        A.checkNotNullParameter(byteString0, "name");
        A.checkNotNullParameter(byteString1, "value");
        return new c(byteString0, byteString1);
    }

    public static c copy$default(c c0, ByteString byteString0, ByteString byteString1, int v, Object object0) {
        if((v & 1) != 0) {
            byteString0 = c0.name;
        }
        if((v & 2) != 0) {
            byteString1 = c0.value;
        }
        return c0.copy(byteString0, byteString1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        return A.areEqual(this.name, ((c)object0).name) ? A.areEqual(this.value, ((c)object0).value) : false;
    }

    @Override
    public int hashCode() {
        return this.value.hashCode() + this.name.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }
}

