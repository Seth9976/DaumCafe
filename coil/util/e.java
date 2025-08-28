package coil.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import okio.V;
import okio.x;

public abstract class e {
    public static final void createFile(x x0, V v0) {
        if(!x0.exists(v0)) {
            q.closeQuietly(x0.sink(v0));
        }
    }

    public static final void deleteContents(x x0, V v0) {
        try {
            List list0 = x0.list(v0);
        }
        catch(FileNotFoundException unused_ex) {
            return;
        }
        Throwable throwable0 = null;
        for(Object object0: list0) {
            V v1 = (V)object0;
            try {
                if(x0.metadata(v1).isDirectory()) {
                    e.deleteContents(x0, v1);
                }
                x0.delete(v1);
                continue;
            label_13:
                if(throwable0 == null) {
                    goto label_14;
                }
                continue;
            }
            catch(IOException iOException0) {
                goto label_13;
            }
        label_14:
            throwable0 = iOException0;
        }
        if(throwable0 != null) {
            throw throwable0;
        }
    }
}

