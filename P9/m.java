package P9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.O;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.Message;

public final class m extends b {
    public m(ChatInfo chatInfo0, Message message0) {
        super(chatInfo0, message0);
    }

    @Override  // P9.g
    public final void a(View view0) {
        l l0 = (l)view0.getTag();
        Message message0 = this.c;
        if(this.b.getTargetLastReadMsgid() >= message0.getMsgid()) {
            l0.c.setText(Z0.chat_message_read_yes);
        }
        else {
            l0.c.setText(Z0.chat_message_read_no);
        }
        Context context0 = view0.getContext();
        this.c(context0, l0);
        view0.setContentDescription(context0.getString(Z0.chat_message_description_me, new Object[]{l0.c.getText(), message0.getChatRegdt(context0)}));
    }

    @Override  // P9.g
    public final View b(O o0, ViewGroup viewGroup0) {
        View view0 = o0.getLayoutInflater().inflate(V0.item_chat_user_text, viewGroup0, false);
        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l0.a = (TextView)view0.findViewById(T0.item_chat_user_text_content);
        l0.b = (TextView)view0.findViewById(T0.item_chat_user_text_time);
        l0.c = (TextView)view0.findViewById(T0.item_chat_user_text_readyn);
        view0.setTag(l0);
        return view0;
    }
}

