package t7;

import C1.n;
import androidx.room.util.p;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.L;

public final class j implements Callable {
    public final List a;
    public final l b;

    public j(l l0, List list0) {
        this.b = l0;
        this.a = list0;
        super();
    }

    @Override
    public final Object call() {
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("DELETE FROM history WHERE uri in (");
        p.appendPlaceholders(stringBuilder0, this.a.size());
        stringBuilder0.append(")");
        n n0 = this.b.a.compileStatement(stringBuilder0.toString());
        int v = 1;
        for(Object object0: this.a) {
            n0.bindString(v, ((String)object0));
            ++v;
        }
        this.b.a.beginTransaction();
        try {
            n0.executeUpdateDelete();
            this.b.a.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.b.a.endTransaction();
            throw throwable0;
        }
        this.b.a.endTransaction();
        return L.INSTANCE;
    }
}

