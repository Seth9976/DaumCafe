package D9;

import Ib.V1;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import androidx.recyclerview.widget.z1;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;

public final class k extends z1 {
    public final V1 b;

    public k(V1 v10) {
        super(v10.getRoot());
        this.b = v10;
    }

    public void bind(OpenChatRoom openChatRoom0, View.OnClickListener view$OnClickListener0, View.OnLongClickListener view$OnLongClickListener0, boolean z) {
        V1 v10 = this.b;
        int v = 8;
        v10.ivCodechat.setVisibility((openChatRoom0.isLocked() ? 0 : 8));
        v10.tvTitle.setText(openChatRoom0.getTitle());
        v10.tvMemberCount.setText(String.valueOf(openChatRoom0.getMemberCount()));
        v10.tvDescription.setText(openChatRoom0.getDescription());
        v10.tvHostName.setText(openChatRoom0.getHostNickname());
        v10.tvEnterableRoleName.setText(openChatRoom0.getEnterRoleName());
        v10.flHostBadge.setVisibility((openChatRoom0.isHost() ? 0 : 8));
        String s = K.formatOpenChatRoom(this.itemView.getContext(), K.parse(openChatRoom0.getWrittenAt() * 1000L));
        v10.tvLatelyChatTime.setText(s);
        int v1 = z.isEmpty(s) ? 8 : 0;
        v10.llLatelyChatTime.setVisibility(v1);
        i i0 = new i(0, view$OnClickListener0);
        this.itemView.setOnClickListener(i0);
        b b0 = new b(view$OnLongClickListener0, 1);
        this.itemView.setOnLongClickListener(b0);
        View view0 = v10.vHighlight;
        if(z) {
            v = 0;
        }
        view0.setVisibility(v);
        if(z) {
            v10.vHighlight.animate().alpha(1.0f).setDuration(200L).setListener(new j(this));
            return;
        }
        v10.vHighlight.animate().setListener(null).cancel();
    }
}

