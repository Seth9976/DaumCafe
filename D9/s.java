package D9;

import B9.b;
import java.util.Objects;
import net.daum.android.cafe.activity.cafe.openchat.list.OrderBy;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import v7.N;

public final class s implements m {
    public final e a;
    public final b b;
    public final String c;
    public final RetrofitManager d;
    public long e;
    public OrderBy f;
    public boolean g;

    public s(e e0, b b0, String s) {
        super();
        this.d = new RetrofitManager();
        this.e = 0L;
        this.f = OrderBy.newest;
        this.g = false;
        this.a = e0;
        this.b = b0;
        this.c = s;
    }

    @Override  // D9.m
    public void checkRoom(OpenChatRoom openChatRoom0) {
        long v = openChatRoom0.getLinkId();
        N n0 = this.b.checkAllowOpenChat(this.c, v);
        q q0 = new q(0, this, openChatRoom0);
        p p0 = new p(this, 3);
        this.d.subscribe(n0, q0, p0);
    }

    @Override  // D9.m
    public void hideChatRoom(int v, OpenChatRoom openChatRoom0) {
        N n0 = this.b.deleteOpenChat(this.c, openChatRoom0.getLinkId());
        o o0 = new o(this, v, 0);
        p p0 = new p(this, 2);
        this.d.subscribe(n0, o0, p0);
    }

    @Override  // D9.m
    public void loadChatDisplay() {
        N n0 = this.b.getOpenChatCreateInfo(this.c);
        Objects.requireNonNull(this.a);
        r r0 = new r(this.a, 0);
        r r1 = new r(this.a, 1);
        this.d.subscribe(n0, r0, r1);
    }

    @Override  // D9.m
    public void loadChatList() {
        this.e = 0L;
        this.g = false;
        OrderBy orderBy0 = this.f;
        RetrofitManager retrofitManager0 = this.d;
        String s = this.c;
        b b0 = this.b;
        if(orderBy0 == OrderBy.newest) {
            this.g = true;
            this.e = 0L;
            this.a.showMoreLoading(true);
            retrofitManager0.subscribe(b0.getOpenChatLatestList(s), new p(this, 4), new p(this, 5));
            return;
        }
        if(orderBy0 == OrderBy.recommend) {
            retrofitManager0.subscribe(b0.getOpenChatRecommendList(s), new p(this, 6), new p(this, 7));
        }
    }

    @Override  // D9.m
    public void loadLastestMoreList() {
        if(!this.g && this.f != OrderBy.recommend) {
            this.g = true;
            N n0 = this.b.getOpenChatLatestList(this.c, this.e);
            p p0 = new p(this, 0);
            p p1 = new p(this, 1);
            this.d.subscribe(n0, p0, p1);
        }
    }

    @Override  // D9.m
    public void setOrderby(int v) {
        OrderBy orderBy0;
        if(v == 0) {
            orderBy0 = OrderBy.newest;
        }
        else {
            orderBy0 = v == 1 ? OrderBy.recommend : null;
        }
        this.f = orderBy0;
    }
}

