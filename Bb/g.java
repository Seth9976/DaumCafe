package Bb;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.G;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;

public class g extends CafeBaseFragment {
    public static final String TAG = "g";
    public WriteArticleSettingInfo h;
    public j i;
    public final f j;

    public g() {
        super();
        this.j = new f(this);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final G h() {
        return this.j;
    }

    public static g newInstance(WriteArticleSettingInfo writeArticleSettingInfo0) {
        g g0 = new g();
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("WRITE_ARTICLE_SETTING_INFO", writeArticleSettingInfo0);
        g0.setArguments(bundle0);
        return g0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        this.h = (WriteArticleSettingInfo)this.getArguments().getSerializable("WRITE_ARTICLE_SETTING_INFO");
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = layoutInflater0.inflate(V0.fragment_write_article_setting, viewGroup0, false);
        this.i = new j(this.getActivity(), view0);
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        if(this.isRemoving()) {
            this.i.completeWriteArticleSetting();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            t.pageView(Section.cafe, Page.write_setting);
            this.g = false;
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.i.doAfterViews(this.h);
    }
}

