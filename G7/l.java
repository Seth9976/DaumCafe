package g7;

import androidx.room.J;
import com.kakao.kandinsky.signature.database.SignatureDatabase;
import dagger.internal.b;
import dagger.internal.d;

public final class l implements b {
    public final h a;

    public l(h h0) {
        super();
        this.a = h0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        return (SignatureDatabase)d.checkNotNullFromProvides(((SignatureDatabase)J.databaseBuilder(this.a.a, SignatureDatabase.class, "signature-db").fallbackToDestructiveMigration().build()));
    }
}

