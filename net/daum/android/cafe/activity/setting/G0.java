package net.daum.android.cafe.activity.setting;

import androidx.fragment.app.O;
import com.kakao.keditor.widget.extention.a;
import eb.b;

public final class g0 implements b {
    public final h0 a;

    public g0(h0 h00) {
        super();
        this.a = h00;
    }

    @Override  // eb.b
    public void onReceiveNewMessage() {
        h0 h00 = this.a;
        O o0 = h00.getActivity();
        if(o0 != null) {
            o0.runOnUiThread(new a(15, h00, this));
        }
    }
}

