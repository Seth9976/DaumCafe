package nc;

import java.time.LocalDate;
import java.util.function.Consumer;
import lc.k;

public final class e implements Consumer {
    public final f b;

    public e(f f0) {
        super();
        this.b = f0;
    }

    @Override
    public void accept(Object object0) {
        this.accept(((LocalDate)object0));
    }

    public void accept(LocalDate localDate0) {
        mc.f f0 = this.b.d;
        if(f0 != null) {
            ((k)f0).onDateClick(localDate0);
        }
    }
}

