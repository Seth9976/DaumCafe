package ha;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;

public final class j implements View.OnClickListener {
    public final k b;

    public j(k k0) {
        super();
        this.b = k0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        LinearLayout linearLayout0 = (LinearLayout)view0.getParent();
        for(int v = 0; v < linearLayout0.getChildCount(); ++v) {
            LinearLayout linearLayout1 = (LinearLayout)linearLayout0.getChildAt(v);
            k k0 = this.b;
            k0.getClass();
            TextView textView0 = (TextView)linearLayout1.findViewById(T0.fragment_join_form_text_select_answer_item);
            ImageView imageView0 = (ImageView)linearLayout1.findViewById(T0.fragment_join_form_image_select_answer_item);
            if(textView0 != null && imageView0 != null) {
                if(view0.equals(linearLayout1)) {
                    textView0.setTextColor(k0.d);
                    imageView0.setVisibility(0);
                }
                else {
                    textView0.setTextColor(k0.e);
                    imageView0.setVisibility(8);
                }
            }
        }
    }
}

