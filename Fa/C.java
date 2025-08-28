package fa;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.webbrowser.a;

public final class c implements View.OnClickListener {
    public final d b;

    public c(d d0) {
        super();
        this.b = d0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        d d0 = this.b;
        if(20023 == d0.j.getResultCode()) {
            O o0 = d0.getActivity();
            if(o0 != null) {
                a.newIntentBuilder(o0).startForResult(RequestCode.JOIN_ACTIVITY_CHECK_REALNAME.getCode());
            }
        }
        else {
            O o1 = d0.getActivity();
            if(o1 != null) {
                o1.finish();
            }
        }
    }
}

