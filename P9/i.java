package P9;

import Qb.m;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.O;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.Message;
import net.daum.android.cafe.util.z;

public final class i extends b {
    public i(ChatInfo chatInfo0, Message message0) {
        super(chatInfo0, message0);
    }

    @Override  // P9.g
    public final void a(View view0) {
        h h0 = (h)view0.getTag();
        ChatInfo chatInfo0 = this.b;
        String s = chatInfo0.getTargetImgurl();
        if(z.isNotEmpty(s)) {
            m.loadBitmap(h0.c, s, Qb.z.Companion.getProfileCircleIcon());
        }
        else {
            h0.c.setImageResource(S0.profile_70x70);
        }
        h0.c.setOnClickListener(this);
        this.c(view0.getContext(), h0);
        Context context0 = view0.getContext();
        h0.c.setContentDescription(context0.getString(Z0.chat_message_description_profile_button, new Object[]{chatInfo0.getHtmlTargetNickname()}));
        view0.setContentDescription(context0.getString(Z0.chat_message_description_target_text, new Object[]{chatInfo0.getHtmlTargetNickname(), this.c.getChatRegdt(context0)}));
    }

    @Override  // P9.g
    public final View b(O o0, ViewGroup viewGroup0) {
        View view0 = o0.getLayoutInflater().inflate(V0.item_chat_target_text, viewGroup0, false);
        h h0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h0.c = (ImageView)view0.findViewById(T0.item_chat_target_text_profile);
        h0.a = (TextView)view0.findViewById(T0.item_chat_target_text_content);
        h0.b = (TextView)view0.findViewById(T0.item_chat_target_text_time);
        view0.setTag(h0);
        return view0;
    }
}

