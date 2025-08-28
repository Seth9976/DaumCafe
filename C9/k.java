package C9;

import java.util.function.Consumer;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Rolecode;
import net.daum.android.cafe.model.openchat.create.OpenChatCreate;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplayInfo;
import net.daum.android.cafe.util.z;
import v7.N;

public final class k implements b {
    public final String a;
    public final RetrofitManager b;
    public final B9.b c;
    public final i d;
    public final OpenChatDisplay e;

    public k(i i0, String s, OpenChatDisplay openChatDisplay0) {
        super();
        this.b = new RetrofitManager();
        this.c = v.getOpenChatRoomApi();
        this.d = i0;
        this.a = s;
        this.e = openChatDisplay0;
    }

    @Override  // C9.b
    public void loadChatDisplay() {
        this.d.successDisplay(this.e);
    }

    @Override  // C9.b
    public void requestParticipantsList(Consumer consumer0) {
        consumer0.accept(this.e.getOpenChat().getJoinList());
    }

    @Override  // C9.b
    public void requestRoleList(Consumer consumer0) {
        consumer0.accept(this.e.getOpenChat().getRoleList());
    }

    @Override  // C9.b
    public void validateAndCreateChat(String s, String s1, String s2, int v, int v1, int v2, String s3) {
        boolean z = z.isEmpty(s);
        i i0 = this.d;
        if(z) {
            i0.invalidForm(Z0.open_chat_create_error_empty_nickname);
            return;
        }
        if(z.isEmpty(s1)) {
            i0.invalidForm(Z0.open_chat_create_error_empty_chatname);
            return;
        }
        if(z.isEmpty(s2)) {
            i0.invalidForm(Z0.open_chat_create_error_empty_description);
            return;
        }
        OpenChatDisplay openChatDisplay0 = this.e;
        if(v2 > 0) {
            OpenChatDisplayInfo openChatDisplayInfo0 = openChatDisplay0.getOpenChat();
            int v3 = openChatDisplayInfo0.getMinPassCode();
            int v4 = openChatDisplayInfo0.getMaxPassCode();
            if(!z.isNotEmpty(s3)) {
                i0.invalidForm(Z0.open_chat_create_error_invalid_secretcode, new Object[]{v3, v4});
                return;
            }
            else if(s3.length() < v3 || !s3.matches("[A-Za-z0-9]{" + v3 + "," + v4 + "}")) {
                i0.invalidForm(Z0.open_chat_create_error_invalid_secretcode, new Object[]{v3, v4});
                return;
            }
        }
        OpenChatDisplayInfo openChatDisplayInfo1 = openChatDisplay0.getOpenChat();
        int v5 = Integer.parseInt(((Rolecode)openChatDisplayInfo1.getRoleList().get(v1)).getCode());
        int v6 = (int)(((Integer)openChatDisplayInfo1.getJoinList().get(v)));
        OpenChatCreate openChatCreate0 = new OpenChatCreate();
        openChatCreate0.setNickname(s);
        openChatCreate0.setChatName(s1);
        openChatCreate0.setDescription(s2);
        openChatCreate0.setRoleCode(String.valueOf(v5));
        openChatCreate0.setMaximumMemberCount(v6);
        if(v2 != 1) {
            s3 = "";
        }
        openChatCreate0.setPassCode(s3);
        N n0 = this.c.createOpenChat(this.a, openChatCreate0);
        j j0 = new j(this, 0);
        j j1 = new j(this, 1);
        this.b.subscribe(n0, j0, j1);
    }
}

