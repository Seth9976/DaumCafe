package ya;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.model.bookmark.Bookmark;

public class d extends CafeBaseFragment {
    public static final String RESULT_KEY_BOOKMARK = "bookmark";
    public static final String TAG = "d";
    public k h;
    public Bookmark i;
    public List j;
    public final a k;
    public final c l;

    public d() {
        super();
        this.j = new ArrayList();
        this.k = new a(this);
        this.l = new c(this);
    }

    public static void l(d d0, boolean z) {
        d0.h.hideKeyboard();
        if(z) {
            Intent intent0 = new Intent();
            intent0.putExtra("bookmark", d0.i);
            d0.getActivity().setResult(-1, intent0);
        }
        else {
            d0.getActivity().setResult(0);
        }
        d0.f();
    }

    public static d newInstance(Bundle bundle0) {
        d d0 = new d();
        d0.setArguments(bundle0);
        return d0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            if(bundle1.containsKey("ADDED_TAGS")) {
                this.setAllTags(bundle1.getParcelableArrayList("ADDED_TAGS"));
            }
            if(bundle1.containsKey("TAG_BOOKMARK")) {
                this.setBookmark(((Bookmark)bundle1.getSerializable("TAG_BOOKMARK")));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return layoutInflater0.inflate(V0.fragment_tag_edit, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        view0.setOnTouchListener(new Fd.c(7));
        view0.setFocusableInTouchMode(true);
        view0.requestFocus();
        view0.setOnKeyListener(this.k);
        k k0 = new k(this.getContext(), view0, this.l);
        this.h = k0;
        k0.setOnKeyListener(this.k);
        this.h.addBookmarkTags(this.i.getTags());
        this.h.addAllBookmarkTags(this.j);
    }

    public void setAllTags(List list0) {
        this.j = list0;
    }

    public void setBookmark(Bookmark bookmark0) {
        this.i = bookmark0;
    }
}

