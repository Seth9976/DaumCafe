package C9;

import Ab.f;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Rolecode;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplayInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import u0.h;
import xd.m;

public class i extends CafeBaseFragment implements c {
    public k h;
    public View i;
    public EditText j;
    public TextView k;
    public TextView l;
    public EditText m;
    public TextView n;
    public TextView o;
    public EditText p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public EditText v;
    public TextView w;
    public final io.reactivex.subjects.c x;
    public B9.c y;
    public final Bb.c z;

    public i() {
        super();
        this.x = io.reactivex.subjects.c.create();
        this.z = new Bb.c(this, 3);
    }

    @Override  // C9.c
    public void failCreate(Throwable throwable0) {
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
        if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
            x0.showToast(this.getContext(), Z0.error_toast_bad_network);
            return;
        }
        this.showErrorDialog(throwable0);
    }

    @Override  // C9.c
    public void invalidForm(int v) {
        if(v == Z0.open_chat_create_error_empty_nickname) {
            i.m(this.j, this.k, this.getString(v));
            return;
        }
        if(v == Z0.open_chat_create_error_empty_chatname) {
            i.m(this.m, this.n, this.getString(v));
            return;
        }
        if(v == Z0.open_chat_create_error_empty_description) {
            i.m(this.p, this.q, this.getString(v));
            return;
        }
        x0.showToast(this.getContext(), v);
    }

    @Override  // C9.c
    public void invalidForm(int v, Object[] arr_object) {
        if(v == Z0.open_chat_create_error_invalid_secretcode) {
            i.m(this.v, this.w, this.getString(v, arr_object));
        }
    }

    public final void l() {
        InputMethodManager inputMethodManager0 = (InputMethodManager)this.getContext().getSystemService("input_method");
        View view0 = this.getActivity().getCurrentFocus();
        if(inputMethodManager0 != null && view0 != null) {
            inputMethodManager0.hideSoftInputFromWindow(view0.getWindowToken(), 2);
        }
        this.getFragmentManager().popBackStackImmediate();
    }

    public static void m(EditText editText0, TextView textView0, String s) {
        editText0.setSelected(true);
        editText0.requestFocus();
        textView0.setText(s);
        textView0.setVisibility(0);
    }

    public final void n(TextView textView0, int v, int v1) {
        textView0.setText(Html.fromHtml(this.getString(Z0.open_chat_create_length, new Object[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), String.valueOf(v), String.valueOf(v1)})));
    }

    public static i newInstance(String s, OpenChatDisplay openChatDisplay0) {
        i i0 = new i();
        Bundle bundle0 = new Bundle();
        bundle0.putString("grpid", s);
        bundle0.putParcelable("openChatDisplay", openChatDisplay0);
        i0.setArguments(bundle0);
        return i0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 == null) {
            this.l();
            return;
        }
        this.h = new k(this, bundle1.getString("grpid"), ((OpenChatDisplay)bundle1.getParcelable("openChatDisplay")));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return this.i == null ? layoutInflater0.inflate(V0.fragment_open_chat_create, viewGroup0, false) : this.i;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            t.pageView(Section.cafe, Page.openchat_create);
            this.g = false;
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        if(this.i == null) {
            this.i = view0;
            ((CafeLayout)view0.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(this.z);
            this.j = (EditText)view0.findViewById(T0.fragment_create_input_nickname);
            this.k = (TextView)view0.findViewById(T0.fragment_create_error_nickname);
            this.l = (TextView)view0.findViewById(T0.fragment_create_length_nickname);
            this.m = (EditText)view0.findViewById(T0.fragment_create_input_chat_name);
            this.n = (TextView)view0.findViewById(T0.fragment_create_error_chat_name);
            this.o = (TextView)view0.findViewById(T0.fragment_create_length_chat_name);
            this.p = (EditText)view0.findViewById(T0.fragment_create_input_hash_tag);
            this.q = (TextView)view0.findViewById(T0.fragment_create_error_hash_tag);
            this.r = (TextView)view0.findViewById(T0.fragment_create_length_hash_tag);
            this.s = (TextView)view0.findViewById(T0.fragment_create_select_level);
            this.t = (TextView)view0.findViewById(T0.fragment_create_select_max_join_count);
            this.u = (TextView)view0.findViewById(T0.fragment_create_select_secret_code);
            this.v = (EditText)view0.findViewById(T0.fragment_create_input_secret_code);
            this.w = (TextView)view0.findViewById(T0.fragment_create_error_secret_code);
            this.s.setOnClickListener(new d(this, 0));
            this.t.setOnClickListener(new d(this, 1));
            this.u.setOnClickListener(new d(this, 2));
            TextView textView0 = (TextView)view0.findViewById(T0.fragment_create_desc_hide_list);
            SpannableString spannableString0 = new SpannableString(this.getString(Z0.open_chat_create_desc_hide_list));
            spannableString0.setSpan(new a(z0.dp2px(12)), 0, spannableString0.length(), 33);
            textView0.setText(spannableString0);
            this.x.throttleFirst(1L, TimeUnit.SECONDS).observeOn(y7.c.mainThread()).subscribe(new g(this, 0));
            view0.findViewById(T0.fragment_create_start).setOnClickListener(new d(this, 3));
            this.h.loadChatDisplay();
        }
    }

    public void setOpenChatEventListener(B9.c c0) {
        this.y = c0;
    }

    public void showErrorDialog(Throwable throwable0) {
        String s;
        m m0 = new m(this.getContext()).setPositiveButton(Z0.ok, new f(6));
        if(throwable0 instanceof NestedCafeException) {
            switch(((NestedCafeException)throwable0).getNestException().getResultCode()) {
                case "55009": {
                    s = this.getString(Z0.open_chat_create_error_room_limit_over);
                    break;
                }
                case "55020": {
                    s = this.getString(Z0.ErrorLayout_description_internal);
                    break;
                }
                case "55021": {
                    s = this.getString(Z0.open_chat_create_error_user_limit_over);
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
                    s = this.getString(Z0.ErrorLayout_description_internal);
                }
            }
        }
        else {
            s = this.getContext().getString(Z0.ErrorLayout_description_internal);
        }
        m0.setTitle(s).show();
    }

    @Override  // C9.c
    public void successCreate(String s, int v) {
        B9.c c0 = this.y;
        if(c0 != null) {
            ((B9.a)c0).createSuccess(s, v);
        }
        this.l();
    }

    @Override  // C9.c
    public void successDisplay(OpenChatDisplay openChatDisplay0) {
        OpenChatDisplayInfo openChatDisplayInfo0 = openChatDisplay0.getOpenChat();
        String s = openChatDisplay0.getMemberName();
        if(z.getGraphemeLength(s) > openChatDisplayInfo0.getMaxNickname()) {
            s = z.getBreakIteratorSubstring(s, openChatDisplayInfo0.getMaxNickname());
        }
        this.j.setText(s);
        z.setLimitEditTextByLength(this.j, openChatDisplayInfo0.getMaxNickname(), new C9.h(this, openChatDisplayInfo0, 0));
        z.setLimitEditTextByLength(this.m, openChatDisplayInfo0.getMaxChatName(), new C9.h(this, openChatDisplayInfo0, 1));
        z.setLimitEditTextByLength(this.p, openChatDisplayInfo0.getMaxDescription(), new C9.h(this, openChatDisplayInfo0, 2));
        this.n(this.l, z.getGraphemeLength(s), openChatDisplayInfo0.getMaxNickname());
        this.n(this.o, 0, openChatDisplayInfo0.getMaxChatName());
        this.n(this.r, 0, openChatDisplayInfo0.getMaxDescription());
        List list0 = openChatDisplayInfo0.getRoleList();
        if(list0 != null && !list0.isEmpty()) {
            this.s.setText(this.getString(Z0.open_chat_create_select_level, new Object[]{((Rolecode)list0.get(0)).getCustomName()}));
            this.s.setTag(0);
        }
        List list1 = openChatDisplayInfo0.getJoinList();
        if(list1 != null && !list1.isEmpty()) {
            int v = list1.indexOf(100);
            if(v <= -1) {
                v = 0;
            }
            this.t.setText(this.getString(Z0.open_chat_create_select_max_join, new Object[]{String.valueOf(list1.get(v))}));
            this.t.setTag(v);
        }
        this.u.setTag(0);
        this.v.setHint(this.getString(Z0.open_chat_create_input_select_code_hint, new Object[]{String.valueOf(openChatDisplayInfo0.getMinPassCode()), String.valueOf(openChatDisplayInfo0.getMaxPassCode())}));
        z.setLimitEditTextByLength(this.v, openChatDisplayInfo0.getMaxPassCode(), new e(this, 2));
    }
}

