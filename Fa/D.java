package fa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.z0;

public class d extends CafeBaseFragment {
    public TextView h;
    public ImageView i;
    public RequestResult j;
    public TextView k;

    public d() {
        super();
    }

    public static d newInstance(RequestResult requestResult0) {
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("request_result", requestResult0);
        d d0 = new d();
        d0.setArguments(bundle0);
        return d0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        RequestResult requestResult0 = (RequestResult)this.getArguments().getSerializable("request_result");
        this.j = requestResult0;
        switch(requestResult0.getResultCode()) {
            case 20003: {
                this.h.setText(Z0.JoinErrorView_joined);
                return;
            }
            case 20006: {
                this.h.setText(Z0.MCAFE_TODAY_JOIN_OVER);
                return;
            }
            case 20008: {
                this.h.setText(Z0.JoinErrorView_wait);
                return;
            }
            case 20023: {
                int v = z0.dp2px(56);
                this.i.setImageResource(S0.ico_56_exception);
                LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.i.getLayoutParams();
                linearLayout$LayoutParams0.width = v;
                linearLayout$LayoutParams0.height = v;
                this.h.setText(Z0.JoinErrorView_check_realname);
                this.k.setText(Z0.ErrorLayout_button_check_realname);
                return;
            }
            case 20061: {
                this.h.setText(Z0.JoinErrorView_abuse_ip);
                return;
            }
            case 20062: {
                this.h.setText(Z0.MCAFE_TODAY_JOIN_IP_OVER);
                return;
            }
            case 20064: {
                this.h.setText(Z0.MCAFE_MEMBER_JOIN_NO_MAIL_ACCOUNT);
                return;
            }
            case 20068: {
                this.h.setText(Z0.MCAFE_JOIN_BLOCKED_DUE_TO_PREVIOUS_WITHDRAWAL);
                return;
            }
            default: {
                this.h.setText(requestResult0.getResultMessage());
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return layoutInflater0.inflate(V0.fragment_join_error, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.i = (ImageView)view0.findViewById(T0.fragment_join_error_image_error);
        this.h = (TextView)view0.findViewById(T0.fragment_join_error_text_message);
        TextView textView0 = (TextView)view0.findViewById(T0.fragment_join_error_button_back);
        this.k = textView0;
        textView0.setOnClickListener(new c(this));
    }
}

