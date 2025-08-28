package nc;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.List;

public final class d {
    public RecyclerView a;
    public b b;

    public d() {
        super();
    }

    public RecyclerView getView() {
        return this.a;
    }

    public int getViewHeight(Context context0) {
        return this.b == null ? 0 : this.b.getViewHeight(context0);
    }

    public void selectTargetDate(LocalDate localDate0) {
        this.b.selectTargetDate(localDate0);
    }

    public void setViews(RecyclerView recyclerView0, b b0) {
        this.a = recyclerView0;
        this.b = b0;
        recyclerView0.setAdapter(b0);
    }

    public void updateCalendarData(List list0, int v) {
        this.b.updateCalendarData(list0, v);
    }

    public void updateEmptyCalendar() {
        this.b.updateEmptyCalendar();
    }
}

