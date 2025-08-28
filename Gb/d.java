package gb;

import android.content.Intent;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.login.LoginFacade;

public final class d implements View.OnClickListener {
    public final f b;

    public d(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        f f0 = this.b;
        if(v == T0.error_layout_button_retry) {
            f0.i.loadData();
            return;
        }
        if(v == T0.error_layout_button_back) {
            f0.j();
            return;
        }
        if(v == T0.error_layout_button_login) {
            O o0 = f0.getActivity();
            c c0 = new c(this, 0);
            c c1 = new c(this, 1);
            LoginFacade.INSTANCE.startLogin(o0, c0, c1);
            return;
        }
        if(v == T0.error_layout_button_search) {
            Intent intent0 = SearchActivity.newIntent(f0.getContext());
            intent0.setFlags(0x24000000);
            f0.startActivity(intent0);
        }
    }
}

