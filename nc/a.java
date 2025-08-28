package nc;

import java.time.LocalDate;
import java.util.function.Consumer;
import net.daum.android.cafe.model.schedule.calendar.DateViewState;

public final class a implements Consumer {
    public final b b;

    public a(b b0) {
        super();
        this.b = b0;
    }

    public void accept(Integer integer0) {
        b b0 = this.b;
        int v = ((int)integer0) - b0.b.getWeekOffset();
        if(v < 0) {
            return;
        }
        DateViewState dateViewState0 = b0.b.getDateViewState(v);
        b0.b.setSelect(v);
        b0.notifyDataSetChanged();
        LocalDate localDate0 = b0.b.getDate().withDayOfMonth(dateViewState0.getDate());
        b0.c.accept(localDate0);
    }

    @Override
    public void accept(Object object0) {
        this.accept(((Integer)object0));
    }
}

