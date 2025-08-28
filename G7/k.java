package g7;

import I7.a;
import com.kakao.kandinsky.signature.database.SignatureDao;
import com.kakao.kandinsky.signature.database.SignatureDatabase;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import kotlin.jvm.internal.A;

public final class k implements b {
    public final h a;
    public final a b;

    public k(h h0, e e0) {
        super();
        this.a = h0;
        this.b = e0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        SignatureDatabase signatureDatabase0 = (SignatureDatabase)this.b.get();
        this.a.getClass();
        A.checkNotNullParameter(signatureDatabase0, "database");
        return (SignatureDao)d.checkNotNullFromProvides(signatureDatabase0.signatureDao());
    }
}

