package ya;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.v;
import com.nex3z.flowlayout.FlowLayout;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.util.z0;
import v5.a;

public class m extends v {
    public static final String TAG = "m";
    public TagBookmark[] b;
    public boolean c;
    public FlowLayout d;

    public m() {
        super();
    }

    public static l builder() {
        return new l();
    }

    public final TextView g(LayoutInflater layoutInflater0, TagBookmark tagBookmark0) {
        TextView textView0 = (TextView)layoutInflater0.inflate(V0.item_tag, null);
        textView0.setText(tagBookmark0.getTagString());
        textView0.setId(tagBookmark0.getId());
        textView0.setOnClickListener(new j(10, this, tagBookmark0));
        return textView0;
    }

    @Override  // androidx.fragment.app.v
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = new ViewGroup.MarginLayoutParams(-2, -2);
        LayoutInflater layoutInflater0 = LayoutInflater.from(this.getActivity());
        viewGroup$MarginLayoutParams0.setMargins(z0.dp2px(4), z0.dp2px(5), z0.dp2px(4), z0.dp2px(5));
        TagBookmark[] arr_tagBookmark = this.b;
        for(int v = 0; v < arr_tagBookmark.length; ++v) {
            TextView textView0 = this.g(layoutInflater0, arr_tagBookmark[v]);
            textView0.setLayoutParams(viewGroup$MarginLayoutParams0);
            this.d.addView(textView0);
        }
        if(this.c) {
            TextView textView1 = this.g(layoutInflater0, TagBookmark.getNoTagInstance(this.getContext()));
            textView1.setBackgroundResource(S0.item_no_tag_bg);
            textView1.setLayoutParams(viewGroup$MarginLayoutParams0);
            this.d.addView(textView1);
        }
        Window window0 = this.getDialog().getWindow();
        window0.setBackgroundDrawable(new ColorDrawable(0));
        window0.setLayout(-1, -1);
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            this.b = (TagBookmark[])bundle1.getSerializable("TAG_BOOKMARK_ARRAY");
            this.c = bundle1.getBoolean("IS_NEED_TO_TAG");
        }
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        this.getDialog().getWindow().requestFeature(1);
        this.getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.getDialog().setCanceledOnTouchOutside(true);
        return layoutInflater0.inflate(V0.fragment_dialog_tag_select, viewGroup0);
    }

    @Override  // androidx.fragment.app.J
    public void onResume() {
        super.onResume();
        this.getDialog().getWindow().setGravity(17);
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.d = (FlowLayout)view0.findViewById(T0.dialog_tag_select_tagview_tags);
        view0.findViewById(T0.dialog_tag_select_view_close).setOnClickListener(new a(this, 8));
    }
}

