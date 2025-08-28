package t7;

import androidx.room.p0;
import com.kakao.kandinsky.history.HistoryDatabase;

public final class d extends p0 {
    public d(HistoryDatabase historyDatabase0) {
        super(historyDatabase0);
    }

    @Override  // androidx.room.p0
    public final String createQuery() {
        return "DELETE FROM history WHERE lastUpdatedTime < ?";
    }
}

