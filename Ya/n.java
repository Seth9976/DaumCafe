package ya;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.v;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import v5.a;

public class n extends v {
    public static final String TAG = "n";

    public n() {
        super();
    }

    @Override  // androidx.fragment.app.v
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            Window window0 = dialog0.getWindow();
            if(window0 != null) {
                Context context0 = this.getContext();
                if(context0 != null) {
                    window0.setBackgroundDrawable(new ColorDrawable(context0.getColor(Q0.dim_page_50)));
                }
                window0.setLayout(-1, -1);
            }
        }
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            Window window0 = dialog0.getWindow();
            if(window0 != null) {
                window0.requestFeature(1);
            }
            dialog0.setCanceledOnTouchOutside(true);
        }
        return layoutInflater0.inflate(V0.fragment_dialog_tag_guide, viewGroup0);
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        view0.findViewById(T0.dialog_tag_guide).setOnClickListener(new a(this, 9));
    }
}

