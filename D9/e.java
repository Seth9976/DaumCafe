package D9;

import Ab.f;
import Bb.c;
import Bd.g;
import G1.p;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URISyntaxException;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.openchat.OpenChatActivity;
import net.daum.android.cafe.activity.cafe.openchat.list.OrderBy;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import xd.m;

public class e extends CafeBaseFragment implements n {
    public static final String GRP_ID = "grpid";
    public static final String MARKET_DETAILS_ID_COM_KAKAO_TALK = "market://details?id=com.kakao.talk";
    public static final String TAG = "e";
    public s h;
    public CafeLayout i;
    public ErrorLayout j;
    public RecyclerView k;
    public final l l;
    public p m;
    public TextView n;
    public TextView o;
    public ArrayList p;
    public String q;
    public String r;
    public boolean s;
    public OpenChatRoom t;
    public final c u;

    public e() {
        super();
        this.l = new l();
        this.p = null;
        this.r = "";
        this.s = false;
        this.u = new c(this, 4);
    }

    @Override  // D9.n
    public void addItems(ArrayList arrayList0) {
        this.l.e.addAll(arrayList0);
        this.l.notifyItemRangeInserted(this.l.e.size(), arrayList0.size());
    }

    @Override  // D9.n
    public void chatDisplaySuccess(OpenChatDisplay openChatDisplay0) {
        ((OpenChatActivity)this.getActivity()).openCreateFragment(openChatDisplay0);
    }

    @Override  // D9.n
    public void checkRoomFromCreate(String s, int v) {
        this.l.setCreatedRoomLinkId(((long)v));
        this.h.setOrderby(0);
        this.h.loadChatList();
    }

    @Override  // D9.n
    public void launchOpenChat(String s) {
        try {
            Intent intent0 = Intent.parseUri(s, 1);
            this.getContext().startActivity(intent0);
        }
        catch(URISyntaxException unused_ex) {
            x0.showToast(this.getContext(), "오픈채팅으로 연결 할 수 없습니다. 잠시후 다시 시도해 주세요.");
        }
        catch(ActivityNotFoundException unused_ex) {
            new m(this.getContext()).setTitle(Z0.open_chat_list_not_installed_kakaotalk).setNegativeButton(Z0.cancel, new f(8)).setPositiveButton(Z0.ok, new a(this, 0)).show();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    public static e newInstance(String s, boolean z) {
        e e0 = new e();
        Bundle bundle0 = new Bundle();
        bundle0.putString("grpid", s);
        bundle0.putBoolean("isAdmin", z);
        e0.setArguments(bundle0);
        return e0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = layoutInflater0.inflate(V0.fragment_open_chat_list, viewGroup0, false);
        if(this.getArguments() != null) {
            if(this.getArguments().containsKey("grpid")) {
                this.q = this.getArguments().getString("grpid");
            }
            if(this.getArguments().containsKey("isAdmin")) {
                this.s = this.getArguments().getBoolean("isAdmin");
            }
        }
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            t.pageView(Section.cafe, Page.openchat_list);
            this.g = false;
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        this.h = new s(this, v.getOpenChatRoomApi(), this.q);
        this.i = (CafeLayout)view0.findViewById(T0.cafe_layout);
        this.m = (p)view0.findViewById(T0.fragment_open_chat_layout_refresh_list);
        this.j = (ErrorLayout)view0.findViewById(T0.fragment_open_chat_error_layout);
        this.k = (RecyclerView)view0.findViewById(T0.fragment_open_chat_list);
        this.n = (TextView)view0.findViewById(T0.view_openchat_header_text_article_count);
        this.j.setOnButtonClickListener(new D9.c(this, 1));
        this.m.setOnRefreshListener(new g(this, 1));
        b b0 = new b(this, 0);
        this.l.setOnLongClickListener(b0);
        D9.c c0 = new D9.c(this, 0);
        this.l.setOnClickListener(c0);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.getContext());
        this.k.setLayoutManager(linearLayoutManager0);
        this.k.addOnScrollListener(new d(this, linearLayoutManager0));
        this.k.setAdapter(this.l);
        ArrayList arrayList0 = new ArrayList();
        this.p = arrayList0;
        arrayList0.add(this.getResources().getString(OrderBy.newest.getResId()));
        this.p.add(this.getResources().getString(OrderBy.recommend.getResId()));
        TextView textView0 = (TextView)view0.findViewById(T0.view_openchat_header_button_headings);
        this.o = textView0;
        textView0.setTag(0);
        view0.findViewById(T0.view_openchat_header_button_heading_wrapper).setOnClickListener(new D9.c(this, 3));
        this.i.setOnClickNavigationBarMenuListener(this.u);
        view0.findViewById(T0.fragment_open_chat_create).setOnClickListener(new D9.c(this, 2));
        this.h.loadChatList();
        new m(this.requireContext()).setMessage(this.getString(Z0.openchat_end_alert_message)).setPositiveButton(this.getString(Z0.BoardFragment_notice_on), new a(this, 2)).setNegativeButton(this.getString(Z0.ok), new f(11)).setCancelable(false).show();
    }

    @Override  // D9.n
    public void removeItem(int v) {
        this.l.e.remove(v);
        this.l.notifyItemRemoved(v);
    }

    @Override  // D9.n
    public void setList(ArrayList arrayList0, int v) {
        this.j.setVisibility(8);
        this.n.setText(String.valueOf(v));
        this.m.setRefreshing(false);
        this.k.scrollToPosition(0);
        this.l.setData(arrayList0);
    }

    @Override  // D9.n
    public void setRoleNameForCreate(String s) {
        this.r = s;
    }

    @Override  // D9.n
    public void showError(ErrorLayoutType errorLayoutType0) {
        this.m.setRefreshing(false);
        this.j.setVisibility(0);
        this.j.show(errorLayoutType0);
    }

    @Override  // D9.n
    public void showErrorDialog(Throwable throwable0) {
        String s;
        m m0 = new m(this.getContext()).setPositiveButton(Z0.ok, new f(10));
        if(throwable0 instanceof NestedCafeException) {
            switch(((NestedCafeException)throwable0).getNestException().getResultCode()) {
                case "55001": {
                    s = this.getContext().getString(Z0.open_chat_list_need_login);
                    break;
                }
                case "55003": {
                    s = this.getContext().getString(Z0.open_chat_list_need_kakaotalk_id);
                    t.click(Section.cafe, Page.openchat_list, Layer.notalkid_alert);
                    break;
                }
                case "55004": {
                    int v = Z0.open_chat_list_can_not_open_grade;
                    s = z.getTemplateMessage(this.getContext(), v, new String[]{this.t.getEnterRoleName()}).toString();
                    break;
                }
                case "55005": {
                    s = this.getContext().getString(Z0.open_chat_list_not_available_excluding_chatroom_grade);
                    break;
                }
                case "55006": {
                    s = "";
                    break;
                }
                case "55008": {
                    s = this.getString(Z0.open_chat_create_error_allow_role_name, new Object[]{this.r});
                    break;
                }
                case "55009": {
                    s = this.getString(Z0.open_chat_create_error_room_limit_over);
                    break;
                }
                case "55020": {
                    s = this.getContext().getString(Z0.ErrorLayout_description_internal);
                    break;
                }
                case "55027": {
                    s = this.getString(Z0.open_chat_create_error_mbanned_openchat_penalty);
                    break;
                }
                case "55028": {
                    s = this.getString(Z0.open_chat_create_error_mbanned_openchat_forbidden_word);
                    break;
                }
                default: {
                    s = this.getContext().getString(Z0.ErrorLayout_description_internal);
                }
            }
        }
        else {
            s = this.getContext().getString(Z0.ErrorLayout_description_internal);
        }
        m0.setTitle(s).show();
    }

    @Override  // D9.n
    public void showMoreLoading(boolean z) {
        this.l.d = z;
        this.l.notifyItemChanged(this.l.e.size());
    }
}

