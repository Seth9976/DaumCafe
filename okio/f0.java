package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.A;

public final class f0 extends g {
    public final Socket l;

    public f0(Socket socket0) {
        A.checkNotNullParameter(socket0, "socket");
        super();
        this.l = socket0;
    }

    @Override  // okio.g
    public final IOException a(IOException iOException0) {
        IOException iOException1 = new SocketTimeoutException("timeout");
        if(iOException0 != null) {
            iOException1.initCause(iOException0);
        }
        return iOException1;
    }

    @Override  // okio.g
    public final void b() {
        Socket socket0;
        try {
            socket0 = this.l;
            socket0.close();
        }
        catch(Exception exception0) {
            O.a.log(Level.WARNING, "Failed to close timed out socket " + socket0, exception0);
        }
        catch(AssertionError assertionError0) {
            if(!N.isAndroidGetsocknameError(assertionError0)) {
                throw assertionError0;
            }
            O.a.log(Level.WARNING, "Failed to close timed out socket " + socket0, assertionError0);
        }
    }
}

