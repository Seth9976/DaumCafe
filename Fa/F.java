package fa;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class f implements View.OnClickListener {
    public final g b;

    public f(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        g g0 = this.b;
        String s = g0.i.getEditableText().toString();
        if(z.isEmpty(s)) {
            x0.showToast(g0.getContext(), Z0.JoinQuizFragment_empty_answer);
            return;
        }
        O o0 = g0.getActivity();
        if(o0 instanceof JoinActivity) {
            ((JoinActivity)o0).submitJoinQuizAnswer(s);
        }
    }
}

