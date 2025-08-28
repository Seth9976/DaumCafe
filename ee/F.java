package ee;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import okio.ByteString;

public final class f {
    public static final f INSTANCE;
    public static final c[] a;
    public static final Map b;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        c[] arr_c = {new c(c.TARGET_AUTHORITY, ""), new c(c.TARGET_METHOD, "GET"), new c(c.TARGET_METHOD, "POST"), new c(c.TARGET_PATH, "/"), new c(c.TARGET_PATH, "/index.html"), new c(c.TARGET_SCHEME, "http"), new c(c.TARGET_SCHEME, "https"), new c(c.RESPONSE_STATUS, "200"), new c(c.RESPONSE_STATUS, "204"), new c(c.RESPONSE_STATUS, "206"), new c(c.RESPONSE_STATUS, "304"), new c(c.RESPONSE_STATUS, "400"), new c(c.RESPONSE_STATUS, "404"), new c(c.RESPONSE_STATUS, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f.a = arr_c;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(61);
        for(int v = 0; v < 61; ++v) {
            if(!linkedHashMap0.containsKey(arr_c[v].name)) {
                linkedHashMap0.put(arr_c[v].name, v);
            }
        }
        Map map0 = Collections.unmodifiableMap(linkedHashMap0);
        A.checkNotNullExpressionValue(map0, "unmodifiableMap(result)");
        f.b = map0;
    }

    public final ByteString checkLowercase(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "name");
        int v = byteString0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = byteString0.getByte(v1);
            if(65 <= v2 && v2 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString0.utf8());
            }
        }
        return byteString0;
    }

    public final Map getNAME_TO_FIRST_INDEX() {
        return f.b;
    }

    public final c[] getSTATIC_HEADER_TABLE() {
        return f.a;
    }
}

