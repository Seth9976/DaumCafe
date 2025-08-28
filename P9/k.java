package P9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.O;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.Message;

public final class k extends g {
    public k(ChatInfo chatInfo0, Message message0) {
        super(chatInfo0, message0);
    }

    @Override  // P9.g
    public final void a(View view0) {
        TextView textView0 = ((j)view0.getTag()).a;
        Context context0 = view0.getContext();
        textView0.setText(this.c.getRegdtYYYYMMDD(context0));
    }

    @Override  // P9.g
    public final View b(O o0, ViewGroup viewGroup0) {
        View view0 = o0.getLayoutInflater().inflate(V0.item_chat_time_line, viewGroup0, false);
        j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.a = (TextView)view0.findViewById(T0.item_chat_time_line_text);
        view0.setTag(j0);
        return view0;
    }
}

