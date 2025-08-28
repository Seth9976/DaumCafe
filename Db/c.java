package db;

import android.content.res.Resources;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Date;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.chat.BlockCafe;
import net.daum.android.cafe.model.chat.BlockUser;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.q;
import vd.a;

public final class c extends a {
    public final boolean e;
    public final Resources f;

    public c(boolean z) {
        super();
        this.f = MainApplication.getInstance().getResources();
        this.e = z;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        b b0;
        if(view0 == null) {
            view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_chat_block_list, viewGroup0, false);
            b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
            TextView textView0 = (TextView)view0.findViewById(T0.item_chat_block_button_unblock);
            b0.a = textView0;
            b0.b = (TextView)view0.findViewById(T0.item_chat_block_text_title);
            b0.c = (TextView)view0.findViewById(T0.item_chat_block_text_sub_title);
            textView0.setOnClickListener(new db.a(viewGroup0));
            view0.setTag(b0);
        }
        else {
            b0 = (b)view0.getTag();
        }
        b0.a.setTag(v);
        TextView textView1 = b0.c;
        TextView textView2 = b0.b;
        if(this.e) {
            BlockUser blockUser0 = (BlockUser)this.getItem(v);
            textView2.setText(blockUser0.getTargetNickname());
            SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
            spannableStringBuilder0.append(blockUser0.getRegdtYYYYMMDD());
            spannableStringBuilder0.append(q.get(" ・ ", this.f.getColor(Q0.gray_dot)));
            spannableStringBuilder0.append(blockUser0.getGrpname());
            textView1.setText(spannableStringBuilder0);
            return view0;
        }
        BlockCafe blockCafe0 = (BlockCafe)this.getItem(v);
        textView2.setText(Html.fromHtml(blockCafe0.getGrpname()).toString());
        textView1.setText(K.defaultMobileDate(new Date(blockCafe0.getRegdt())));
        return view0;
    }
}

