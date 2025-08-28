package lc;

import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import mc.f;

public final class k implements f {
    public final l a;

    public k(l l0) {
        super();
        this.a = l0;
    }

    @Override  // mc.f
    public void onDateClick(LocalDate localDate0) {
        int v = this.a.p.getCurrentItem();
        this.a.t.scrollToDate(localDate0, v);
        ((kc.f)this.a.s).lastSelectedDate(localDate0, v);
    }

    @Override  // mc.f
    public void updateAppBarHeight(int v, int v1) {
        l l0 = this.a;
        CollapsingToolbarLayout collapsingToolbarLayout0 = l0.d;
        if(collapsingToolbarLayout0 != null) {
            collapsingToolbarLayout0.getLayoutParams().height = v + v1;
        }
        if(l0.u) {
            l0.c.setExpanded(false, false);
        }
    }

    @Override  // mc.f
    public void updateCurrentMonth(LocalDate localDate0) {
        this.a.getClass();
        String s = localDate0.format(DateTimeFormatter.ofPattern("yyyy. MM.", Locale.getDefault()));
        this.a.l.setText(s);
        ((kc.f)this.a.s).updateMonth(localDate0);
    }
}

