package d6;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

public final class k {
    public static final byte a;
    public static final byte b;

    static {
        k.a = 0x70;
        k.b = 15;
    }

    public k() {
        super();
    }

    public String createRandomFid() {
        UUID uUID0 = UUID.randomUUID();
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[17]);
        byteBuffer0.putLong(uUID0.getMostSignificantBits());
        byteBuffer0.putLong(uUID0.getLeastSignificantBits());
        byte[] arr_b = byteBuffer0.array();
        byte b = arr_b[0];
        arr_b[16] = b;
        arr_b[0] = (byte)(b & k.b | k.a);
        return new String(Base64.encode(arr_b, 11), Charset.defaultCharset()).substring(0, 22);
    }
}

