package le;

import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.i;

public final class o {
    public static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    public static final int B0_FLAG_FIN = 0x80;
    public static final int B0_FLAG_RSV1 = 0x40;
    public static final int B0_FLAG_RSV2 = 0x20;
    public static final int B0_FLAG_RSV3 = 16;
    public static final int B0_MASK_OPCODE = 15;
    public static final int B1_FLAG_MASK = 0x80;
    public static final int B1_MASK_LENGTH = 0x7F;
    public static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    public static final long CLOSE_MESSAGE_MAX = 0x7BL;
    public static final int CLOSE_NO_STATUS_CODE = 1005;
    public static final o INSTANCE = null;
    public static final int OPCODE_BINARY = 2;
    public static final int OPCODE_CONTINUATION = 0;
    public static final int OPCODE_CONTROL_CLOSE = 8;
    public static final int OPCODE_CONTROL_PING = 9;
    public static final int OPCODE_CONTROL_PONG = 10;
    public static final int OPCODE_FLAG_CONTROL = 8;
    public static final int OPCODE_TEXT = 1;
    public static final long PAYLOAD_BYTE_MAX = 0x7DL;
    public static final int PAYLOAD_LONG = 0x7F;
    public static final int PAYLOAD_SHORT = 0x7E;
    public static final long PAYLOAD_SHORT_MAX = 0xFFFFL;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String acceptHeader(String s) {
        A.checkNotNullParameter(s, "key");
        return ByteString.Companion.encodeUtf8(s + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
    }

    public final String closeCodeExceptionMessage(int v) {
        if(v >= 1000 && v < 5000) {
            return (1004 > v || v >= 1007) && (0x3F7 > v || v >= 3000) ? null : "Code " + v + " is reserved and may not be used.";
        }
        return "Code must be in range [1000,5000): " + v;
    }

    public final void toggleMask(i i0, byte[] arr_b) {
        A.checkNotNullParameter(i0, "cursor");
        A.checkNotNullParameter(arr_b, "key");
        do {
            byte[] arr_b1 = i0.data;
            int v1 = i0.start;
            int v2 = i0.end;
            if(arr_b1 != null) {
                for(int v = 0; v1 < v2; v = v3 + 1) {
                    int v3 = v % arr_b.length;
                    arr_b1[v1] = (byte)(arr_b1[v1] ^ arr_b[v3]);
                    ++v1;
                }
            }
        }
        while(i0.next() != -1);
    }

    public final void validateCloseCode(int v) {
        String s = this.closeCodeExceptionMessage(v);
        if(s == null) {
            return;
        }
        A.checkNotNull(s);
        throw new IllegalArgumentException(s.toString());
    }
}

