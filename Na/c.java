package Na;

import D9.q;
import Ma.e;
import Pa.h;
import android.content.Context;
import net.daum.android.cafe.model.profile.Member;

public final class c {
    public final Context a;
    public final Kd.c b;
    public final e c;
    public final h d;
    public boolean e;

    public c(Context context0, e e0) {
        super();
        this.d = new h();
        this.a = context0;
        Kd.c c0 = Kd.c.getInstance(context0);
        this.b = c0;
        c0.afterSetContentView();
        this.c = e0;
    }

    public void changeUserInfoOpenLevel(Member member0) {
        this.b.show();
        q q0 = new q(2, this, member0);
        a a0 = new a(this, 0);
        this.d.setMemberInfoOpenModify(member0.getGrpcode(), member0.getIdopenlvl(), member0.getSaopenlvl(), member0.getLdtopenlvl(), member0.getMailrcvyn(), member0.getMsgrcvyn(), member0.getGiftreceived(), q0, a0);
    }

    public void deleteProfileImage(String s) {
        this.b.show();
        a a0 = new a(this, 4);
        a a1 = new a(this, 5);
        this.d.deleteProfileImage(s, a0, a1);
    }

    public boolean isSkipLoadProfileOnce() {
        boolean z = this.e;
        this.e = false;
        return z;
    }

    public void loadProfile(String s, String s1, boolean z) {
        this.b.show();
        a a0 = new a(this, 1);
        a a1 = new a(this, 2);
        this.d.getMember(s, s1, (z ? "Y" : "N"), a0, a1);
    }

    public void resetProfile(String s, String s1) {
        this.b.show();
        a a0 = new a(this, 8);
        a a1 = new a(this, 9);
        this.d.resetProfile(s, s1, a0, a1);
    }

    public void setFollowable(String s, String s1) {
        this.b.show();
        a a0 = new a(this, 10);
        a a1 = new a(this, 11);
        this.d.modifyPrivacy(s, s1, a0, a1);
    }

    public void setSkipLoadProfileOnce(boolean z) {
        this.e = z;
    }

    public void updateProfileImage(String s, String s1) {
        this.b.show();
        q q0 = new q(1, this, s1);
        a a0 = new a(this, 3);
        this.d.modifyProfileImage(s, s1, q0, a0);
    }

    public void updateProfileNickname(String s, String s1) {
        this.b.show();
        a a0 = new a(this, 6);
        a a1 = new a(this, 7);
        this.d.modifyNickname(s, s1, a0, a1);
    }
}

