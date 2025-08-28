package net.daum.android.cafe.activity.setting;

import Hb.g;
import Kd.c;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.chat.BlockCafe;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.list.MoreListView;
import net.daum.android.cafe.widget.list.PullDownRefreshWrapper;
import v7.N;

public class p extends CafeBaseFragment {
    public static final String TAG = "p";
    public boolean h;
    public CafeLayout i;
    public c j;
    public PullDownRefreshWrapper k;
    public MoreListView l;
    public ErrorLayout m;
    public db.c n;
    public final RetrofitManager o;
    public final g p;
    public boolean q;
    public BlockCafe r;
    public int s;
    public final d t;
    public final k u;
    public final l v;

    public p() {
        super();
        this.o = new RetrofitManager();
        this.p = v.getChatApi();
        this.s = 1;
        this.t = new d(this, 2);
        this.u = new k(this);
        this.v = new l(this);
    }

    public final void l(List list0) {
        if(list0 != null && list0.size() > 0) {
            this.m.hide();
            this.k.setVisibility(0);
            this.n.addAll(list0);
            return;
        }
        this.m((this.h ? ErrorLayoutType.EMPTY_CHAT_BLOCK_USER : ErrorLayoutType.EMPTY_CHAT_BLOCK_CAFE));
    }

    public final void m(ErrorLayoutType errorLayoutType0) {
        this.m.show(errorLayoutType0);
        this.k.setVisibility(8);
    }

    public static p newInstance(boolean z) {
        p p0 = new p();
        p0.h = z;
        return p0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        this.s = 1;
        if(this.h) {
            this.j.show();
            N n0 = this.p.getBlockUserList(1);
            j j0 = new j(this, 2);
            j j1 = new j(this, 3);
            this.o.subscribe(n0, j0, j1);
            return;
        }
        this.j.show();
        N n1 = this.p.getBlockCafeList(1);
        j j2 = new j(this, 0);
        j j3 = new j(this, 1);
        this.o.subscribe(n1, j2, j3);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return layoutInflater0.inflate(V0.fragment_chat_block_list_setting, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.i = (CafeLayout)view0.findViewById(T0.cafe_layout);
        this.j = new c(this.getActivity());
        PullDownRefreshWrapper pullDownRefreshWrapper0 = (PullDownRefreshWrapper)view0.findViewById(T0.fragment_chat_block_refresh_list);
        this.k = pullDownRefreshWrapper0;
        pullDownRefreshWrapper0.setPullDownRefreshListListener(new m(this));
        this.m = (ErrorLayout)view0.findViewById(T0.fragment_chat_block_error_layout);
        ((TextView)view0.findViewById(T0.fragment_chat_block_text_help)).setText((this.h ? Z0.ChatBlockSettingFragment_chat_block_list_user_help : Z0.ChatBlockSettingFragment_chat_block_list_cafe_help));
        this.n = new db.c(this.h);
        MoreListView moreListView0 = (MoreListView)view0.findViewById(T0.fragment_chat_block_chat_list);
        this.l = moreListView0;
        moreListView0.setOnItemClickListener(this.v);
        this.l.setMoreListListener(this.u);
        this.l.setAdapter(this.n);
        this.i.setNavigationBarTitle((this.h ? this.getString(Z0.NavigationBar_string_title_chat_block_member_list_setting) : this.getString(Z0.NavigationBar_string_title_chat_block_cafe_list_setting)));
        this.i.setOnClickNavigationBarMenuListener(this.t);
    }
}

