package g7;

import androidx.room.J;
import com.kakao.kandinsky.history.HistoryDatabase;
import dagger.internal.b;
import dagger.internal.d;

public final class j implements b {
    public final h a;

    public j(h h0) {
        super();
        this.a = h0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        return (HistoryDatabase)d.checkNotNullFromProvides(((HistoryDatabase)J.databaseBuilder(this.a.a, HistoryDatabase.class, "history-db").fallbackToDestructiveMigration().build()));
    }
}

