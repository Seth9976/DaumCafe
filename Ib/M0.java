package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class m0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final LinearLayout cafeLayoutContent;
    public final ListView fragmentNotiKeywordSettingListKeyword;

    public m0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, LinearLayout linearLayout0, ListView listView0) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.cafeLayoutContent = linearLayout0;
        this.fragmentNotiKeywordSettingListKeyword = listView0;
    }

    public static m0 bind(View view0) {
        int v = T0.cafe_layout_content;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.fragment_noti_keyword_setting_list_keyword;
            ListView listView0 = (ListView)b.findChildViewById(view0, v);
            if(listView0 != null) {
                return new m0(((CafeLayout)view0), ((CafeLayout)view0), linearLayout0, listView0);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public CafeLayout getRoot() {
        return this.b;
    }

    public static m0 inflate(LayoutInflater layoutInflater0) {
        return m0.inflate(layoutInflater0, null, false);
    }

    public static m0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_noti_keyword_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return m0.bind(view0);
    }
}

