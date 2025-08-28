package ce;

import kotlin.jvm.internal.A;
import okhttp3.Protocol;

public final class o {
    public static final n Companion = null;
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_MISDIRECTED_REQUEST = 421;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;
    public final int code;
    public final String message;
    public final Protocol protocol;

    static {
        o.Companion = new n(null);
    }

    public o(Protocol protocol0, int v, String s) {
        A.checkNotNullParameter(protocol0, "protocol");
        A.checkNotNullParameter(s, "message");
        super();
        this.protocol = protocol0;
        this.code = v;
        this.message = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.protocol == Protocol.HTTP_1_0) {
            stringBuilder0.append("HTTP/1.0");
        }
        else {
            stringBuilder0.append("HTTP/1.1");
        }
        stringBuilder0.append(' ');
        stringBuilder0.append(this.code);
        stringBuilder0.append(' ');
        stringBuilder0.append(this.message);
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }
}

