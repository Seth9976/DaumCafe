package coil.network;

import kotlin.Metadata;
import okhttp3.D0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcoil/network/HttpException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lokhttp3/D0;", "response", "<init>", "(Lokhttp3/D0;)V", "Lokhttp3/D0;", "getResponse", "()Lokhttp3/D0;", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HttpException extends RuntimeException {
    private final D0 response;

    public HttpException(D0 d00) {
        super("HTTP " + d00.code() + ": " + d00.message());
        this.response = d00;
    }

    public final D0 getResponse() {
        return this.response;
    }
}

