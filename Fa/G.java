package fa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.model.join.Join;

public class g extends CafeBaseFragment {
    public TextView h;
    public EditText i;

    public g() {
        super();
    }

    public static g newInstance(Join join0) {
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("join", join0);
        g g0 = new g();
        g0.setArguments(bundle0);
        return g0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Join join0 = (Join)this.getArguments().get("join");
        this.h.setText(join0.getJoinQuiz());
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return layoutInflater0.inflate(V0.fragment_join_quiz, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.h = (TextView)view0.findViewById(T0.fragment_join_quiz_text_question);
        this.i = (EditText)view0.findViewById(T0.fragment_join_quiz_edit_answer);
        view0.findViewById(T0.fragment_join_quiz_button_submit).setOnClickListener(new f(this));
    }
}

