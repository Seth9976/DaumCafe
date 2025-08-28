package gb;

import Hb.e;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.repository.c;
import net.daum.android.cafe.util.setting.SettingManager;
import v7.N;

public final class k implements g {
    public final l a;
    public final RetrofitManager b;
    public final e c;
    public final c d;

    public k(l l0, e e0) {
        super();
        this.d = new c();
        this.c = e0;
        this.a = l0;
        this.b = new RetrofitManager();
    }

    @Override  // gb.g
    public void initLoad() {
        if(SettingManager.isPushSetting() && SettingManager.isPushHotply()) {
            this.loadData();
            return;
        }
        int v = Z0.HotplyNotiSettingFragment_hotply_alert_not_allow_push;
        j j0 = new j(this);
        this.a.showAlert(v, j0);
    }

    @Override  // gb.g
    public void loadData() {
        N n0 = this.c.getHotplyListSingle();
        h h0 = new h(this, 0);
        h h1 = new h(this, 1);
        this.b.subscribe(n0, h0, h1);
    }

    @Override  // gb.g
    public void onUnsubscribePressed(String s, String s1) {
        this.a.showConfirmUnsubscribe(s, s1);
    }

    @Override  // gb.g
    public void retryRequestBoards() {
    }

    @Override  // gb.g
    public void selectCount(int v, int v1) {
        this.a.showCountChangeDialog(v, v1);
    }

    @Override  // gb.g
    public void setAddable(boolean z) {
        this.a.setAddEnable(z);
    }

    @Override  // gb.g
    public void subscribe(Cafe cafe0, Board board0) {
        this.a.showPregress();
    }

    @Override  // gb.g
    public void unSubscribe(String s, String s1) {
        this.a.showPregress();
        h h0 = new h(this, 2);
        h h1 = new h(this, 3);
        this.d.delete(s, s1, h0, h1);
    }

    @Override  // gb.g
    public void updateCount(int v, Integer integer0) {
        v7.j j0 = this.c.updateHotplyCount(v, ((int)integer0));
        i i0 = new i(this);
        this.b.subscribe(j0, i0);
    }
}

