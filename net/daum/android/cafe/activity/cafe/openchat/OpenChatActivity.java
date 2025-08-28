package net.daum.android.cafe.activity.cafe.openchat;

import C9.i;
import D9.e;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;

public class OpenChatActivity extends a {
    public static final String GRPID = "grpid";
    public static final String MEMBER_INFO = "memberInfo";
    public static final String OPEN_CHAT_DISPLAY = "openChatDisplay";
    public String r;
    public final B9.a s;

    public OpenChatActivity() {
        super();
        this.s = new B9.a(this);
    }

    @Override  // androidx.fragment.app.O
    public void onAttachFragment(J j0) {
        super.onAttachFragment(j0);
        if(j0 instanceof i) {
            ((i)j0).setOpenChatEventListener(this.s);
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_open_chat);
        Intent intent0 = this.getIntent();
        this.r = intent0.getStringExtra("grpid");
        Member member0 = (Member)y.requireSerializableExtraCompat(intent0, "memberInfo", Member.class);
        e e0 = e.newInstance(this.r, member0.isAdmin());
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        q00.add(T0.content_view, e0, e.TAG);
        q00.commit();
    }

    public void openCreateFragment(OpenChatDisplay openChatDisplay0) {
        i i0 = i.newInstance(this.r, openChatDisplay0);
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        q00.add(T0.content_view, i0, null);
        q00.addToBackStack("");
        q00.commit();
    }
}

