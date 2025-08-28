package coil.disk;

import U7.l;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\n\u0010\u0002\u001A\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/io/IOException;", "Lokio/IOException;", "it", "Lkotlin/L;", "invoke", "(Ljava/io/IOException;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DiskLruCache.newJournalWriter.faultHidingSink.1 extends Lambda implements l {
    public DiskLruCache.newJournalWriter.faultHidingSink.1(j j0) {
        j.this = j0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((IOException)object0));
        return L.INSTANCE;
    }

    public final void invoke(IOException iOException0) {
        j.access$setHasJournalErrors$p(j.this, true);
    }
}

