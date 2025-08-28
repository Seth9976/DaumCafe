package fa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ha.b;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.model.join.Join;

public class e extends CafeBaseFragment {
    public Join h;

    public e() {
        super();
    }

    public static e newInstance(Join join0) {
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("join", join0);
        e e0 = new e();
        e0.setArguments(bundle0);
        return e0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return layoutInflater0.inflate(V0.fragment_join_form, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.h = (Join)this.getArguments().get("join");
        new b(((JoinActivity)this.getActivity()), this.h);
    }
}

