package ha;

import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.model.join.Join;

public final class b {
    public final JoinActivity a;
    public final h b;
    public final k c;

    public b(JoinActivity joinActivity0, Join join0) {
        super();
        this.a = joinActivity0;
        joinActivity0.findViewById(T0.fragment_join_form_button_submit).setOnClickListener(new a(this));
        this.b = new h(joinActivity0, join0);
        this.c = new k(joinActivity0, join0);
    }
}

