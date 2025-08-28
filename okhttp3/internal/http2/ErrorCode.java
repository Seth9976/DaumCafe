package okhttp3.internal.http2;

import ee.a;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001A\u0004\b\u0007\u0010\bj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http2/ErrorCode;", "", "", "httpCode", "<init>", "(Ljava/lang/String;II)V", "I", "getHttpCode", "()I", "Companion", "ee/a", "NO_ERROR", "PROTOCOL_ERROR", "INTERNAL_ERROR", "FLOW_CONTROL_ERROR", "SETTINGS_TIMEOUT", "STREAM_CLOSED", "FRAME_SIZE_ERROR", "REFUSED_STREAM", "CANCEL", "COMPRESSION_ERROR", "CONNECT_ERROR", "ENHANCE_YOUR_CALM", "INADEQUATE_SECURITY", "HTTP_1_1_REQUIRED", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ErrorCode extends Enum {
    private static final ErrorCode[] $VALUES;
    public static final enum ErrorCode CANCEL;
    public static final enum ErrorCode COMPRESSION_ERROR;
    public static final enum ErrorCode CONNECT_ERROR;
    public static final a Companion;
    public static final enum ErrorCode ENHANCE_YOUR_CALM;
    public static final enum ErrorCode FLOW_CONTROL_ERROR;
    public static final enum ErrorCode FRAME_SIZE_ERROR;
    public static final enum ErrorCode HTTP_1_1_REQUIRED;
    public static final enum ErrorCode INADEQUATE_SECURITY;
    public static final enum ErrorCode INTERNAL_ERROR;
    public static final enum ErrorCode NO_ERROR;
    public static final enum ErrorCode PROTOCOL_ERROR;
    public static final enum ErrorCode REFUSED_STREAM;
    public static final enum ErrorCode SETTINGS_TIMEOUT;
    public static final enum ErrorCode STREAM_CLOSED;
    private final int httpCode;

    private static final ErrorCode[] $values() [...] // Inlined contents

    static {
        ErrorCode.NO_ERROR = new ErrorCode("NO_ERROR", 0, 0);
        ErrorCode.PROTOCOL_ERROR = new ErrorCode("PROTOCOL_ERROR", 1, 1);
        ErrorCode.INTERNAL_ERROR = new ErrorCode("INTERNAL_ERROR", 2, 2);
        ErrorCode.FLOW_CONTROL_ERROR = new ErrorCode("FLOW_CONTROL_ERROR", 3, 3);
        ErrorCode.SETTINGS_TIMEOUT = new ErrorCode("SETTINGS_TIMEOUT", 4, 4);
        ErrorCode.STREAM_CLOSED = new ErrorCode("STREAM_CLOSED", 5, 5);
        ErrorCode.FRAME_SIZE_ERROR = new ErrorCode("FRAME_SIZE_ERROR", 6, 6);
        ErrorCode.REFUSED_STREAM = new ErrorCode("REFUSED_STREAM", 7, 7);
        ErrorCode.CANCEL = new ErrorCode("CANCEL", 8, 8);
        ErrorCode.COMPRESSION_ERROR = new ErrorCode("COMPRESSION_ERROR", 9, 9);
        ErrorCode.CONNECT_ERROR = new ErrorCode("CONNECT_ERROR", 10, 10);
        ErrorCode.ENHANCE_YOUR_CALM = new ErrorCode("ENHANCE_YOUR_CALM", 11, 11);
        ErrorCode.INADEQUATE_SECURITY = new ErrorCode("INADEQUATE_SECURITY", 12, 12);
        ErrorCode.HTTP_1_1_REQUIRED = new ErrorCode("HTTP_1_1_REQUIRED", 13, 13);
        ErrorCode.$VALUES = new ErrorCode[]{ErrorCode.NO_ERROR, ErrorCode.PROTOCOL_ERROR, ErrorCode.INTERNAL_ERROR, ErrorCode.FLOW_CONTROL_ERROR, ErrorCode.SETTINGS_TIMEOUT, ErrorCode.STREAM_CLOSED, ErrorCode.FRAME_SIZE_ERROR, ErrorCode.REFUSED_STREAM, ErrorCode.CANCEL, ErrorCode.COMPRESSION_ERROR, ErrorCode.CONNECT_ERROR, ErrorCode.ENHANCE_YOUR_CALM, ErrorCode.INADEQUATE_SECURITY, ErrorCode.HTTP_1_1_REQUIRED};
        ErrorCode.Companion = new a(null);
    }

    private ErrorCode(String s, int v, int v1) {
        super(s, v);
        this.httpCode = v1;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public static ErrorCode valueOf(String s) {
        return (ErrorCode)Enum.valueOf(ErrorCode.class, s);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[])ErrorCode.$VALUES.clone();
    }
}

