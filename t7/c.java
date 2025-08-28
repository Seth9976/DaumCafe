package t7;

import androidx.room.n;
import com.kakao.kandinsky.history.HistoryDatabase;

public final class c extends n {
    public c(HistoryDatabase historyDatabase0) {
        super(historyDatabase0);
    }

    @Override  // androidx.room.n
    public final void bind(C1.n n0, Object object0) {
        n0.bindLong(1, ((m)object0).a);
        n0.bindString(2, ((m)object0).b);
        n0.bindLong(3, ((long)((m)object0).c));
        n0.bindLong(4, ((m)object0).d);
        n0.bindString(5, ((m)object0).e);
    }

    @Override  // androidx.room.p0
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `history` (`id`,`uri`,`step`,`lastUpdatedTime`,`json`) VALUES (?,?,?,?,?)";
    }
}

