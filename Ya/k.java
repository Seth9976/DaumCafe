package ya;

import D6.h;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.nex3z.flowlayout.FlowLayout;
import java.util.Iterator;
import java.util.List;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myhome.EditMyTagActivity;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import v5.a;

public final class k {
    public final EditText a;
    public final ImageButton b;
    public final FlowLayout c;
    public final TextView d;
    public final FlowLayout e;
    public final TextView f;
    public final Context g;
    public final j h;
    public List i;
    public List j;

    public k(Context context0, View view0, j j0) {
        super();
        e e0 = new e(this);
        a a0 = new a(this, 7);
        f f0 = new f(this);
        this.g = context0;
        this.h = j0;
        CafeLayout cafeLayout0 = (CafeLayout)((EditMyTagActivity)context0).findViewById(T0.cafe_layout);
        EditText editText0 = (EditText)view0.findViewById(T0.fragment_edit_tag_input);
        this.a = editText0;
        ImageButton imageButton0 = (ImageButton)view0.findViewById(T0.fragment_edit_tag_button_add);
        this.b = imageButton0;
        this.c = (FlowLayout)view0.findViewById(T0.fragment_edit_tag_tagview_added_tag);
        this.d = (TextView)view0.findViewById(T0.fragment_edit_tag_text_empty_add_tag);
        this.e = (FlowLayout)view0.findViewById(T0.fragment_edit_tag_tagview_all_tag);
        this.f = (TextView)view0.findViewById(T0.fragment_edit_tag_text_empty_all_tag);
        cafeLayout0.setOnClickNavigationBarMenuListener(e0);
        imageButton0.setOnClickListener(a0);
        editText0.addTextChangedListener(f0);
        editText0.setFocusable(true);
        editText0.setOnFocusChangeListener(new g(this));
    }

    public final void a() {
        int v;
        boolean z = true;
        if(this.i.size() < 5 && this.a.isFocused()) {
            this.c(true);
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = new ViewGroup.MarginLayoutParams(-2, -2);
        LayoutInflater layoutInflater0 = LayoutInflater.from(this.g);
        viewGroup$MarginLayoutParams0.setMargins(z0.dp2px(4), z0.dp2px(5), z0.dp2px(4), z0.dp2px(5));
        FlowLayout flowLayout0 = this.c;
        flowLayout0.removeAllViews();
        Iterator iterator0 = this.i.iterator();
        while(true) {
            v = 0;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            ((TagBookmark)object0).setIsAdded(true);
            TextView textView0 = (TextView)layoutInflater0.inflate(V0.item_tag_deletable, null);
            textView0.setText(((TagBookmark)object0).getTagString());
            textView0.setId(((TagBookmark)object0).getId());
            textView0.setLayoutParams(viewGroup$MarginLayoutParams0);
            textView0.setClickable(true);
            textView0.setOnTouchListener(new h(3, this, textView0));
            flowLayout0.addView(textView0);
        }
        boolean z1 = this.i.size() > 0;
        if(this.i.size() >= 5) {
            z = false;
        }
        this.setEnableTagInput(z);
        flowLayout0.setVisibility((z1 ? 0 : 8));
        if(z1) {
            v = 8;
        }
        this.d.setVisibility(v);
    }

    public void addAllBookmarkTags(List list0) {
        this.j = list0;
        if(list0.size() > 0) {
            this.b();
            return;
        }
        this.e.setVisibility(8);
        this.f.setVisibility(0);
    }

    public void addBookmarkTags(List list0) {
        this.i = list0;
        this.a();
    }

    public void addTag() {
        String s = this.a.getText().toString().trim();
        if(z.isEmpty(s)) {
            x0.showToast(this.g, Z0.bookmark_toast_need_input_tag_string);
            return;
        }
        TagBookmark tagBookmark0 = TagBookmark.getNewInstance(s);
        ((c)this.h).addBookmarkTag(tagBookmark0);
        this.clearInputEditTag();
        this.clearFocusInEditText();
        this.b();
    }

    public final void b() {
        TextView textView0;
        if(this.i.size() < 5 && this.a.isFocused()) {
            this.c(true);
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = new ViewGroup.MarginLayoutParams(-2, -2);
        LayoutInflater layoutInflater0 = LayoutInflater.from(this.g);
        viewGroup$MarginLayoutParams0.setMargins(z0.dp2px(4), z0.dp2px(5), z0.dp2px(4), z0.dp2px(5));
        FlowLayout flowLayout0 = this.e;
        flowLayout0.removeAllViews();
        for(Object object0: this.j) {
            TagBookmark tagBookmark0 = (TagBookmark)object0;
            String s = tagBookmark0.getTagString();
            if(s != null) {
                for(Object object1: this.i) {
                    if(!((TagBookmark)object1).getTagString().equals(s)) {
                        continue;
                    }
                    tagBookmark0.setIsAdded(true);
                    textView0 = (TextView)layoutInflater0.inflate(V0.item_tag_selected, null);
                    textView0.setEnabled(true);
                    goto label_29;
                }
            }
            tagBookmark0.setIsAdded(false);
            if(this.i.size() < 5) {
                textView0 = (TextView)layoutInflater0.inflate(V0.item_tag, null);
                textView0.setEnabled(true);
            }
            else {
                TextView textView1 = (TextView)layoutInflater0.inflate(V0.item_tag_disabled, null);
                textView1.setEnabled(false);
                textView0 = textView1;
            }
        label_29:
            textView0.setText(tagBookmark0.getTagString());
            textView0.setId(tagBookmark0.getId());
            textView0.setLayoutParams(viewGroup$MarginLayoutParams0);
            textView0.setOnClickListener(new ya.h(this));
            flowLayout0.addView(textView0);
        }
    }

    public final void c(boolean z) {
        EditText editText0 = this.a;
        ImageButton imageButton0 = this.b;
        if(z) {
            imageButton0.setEnabled(true);
            imageButton0.setImageResource(S0.ico_36_plus_w);
            imageButton0.setBackgroundResource(S0.ripple_item_btnred);
            editText0.setBackgroundResource(S0.shape_rectangle_solid_white_stroke_linered_bottom_left_top);
            return;
        }
        imageButton0.setEnabled(false);
        imageButton0.setImageResource(S0.ico_36_plus_b);
        imageButton0.setBackgroundResource(S0.shape_rectangle_solid_bg2_stroke_line1);
        editText0.setBackgroundResource(S0.shape_rectangle_solid_white_stroke_line1_bottom_left_top);
    }

    public void clearFocusInEditText() {
        this.hideKeyboard();
        this.c(false);
        this.a.clearFocus();
    }

    public void clearInputEditTag() {
        this.a.setText("");
    }

    public void hideKeyboard() {
        this.a.clearFocus();
        ((InputMethodManager)this.g.getSystemService("input_method")).hideSoftInputFromWindow(this.a.getWindowToken(), 0);
    }

    public void renderTagBookmark() {
        this.a();
        this.b();
    }

    public void setEnableTagInput(boolean z) {
        Resources resources0 = this.g.getResources();
        ImageButton imageButton0 = this.b;
        EditText editText0 = this.a;
        if(z) {
            editText0.setTextColor(resources0.getColor(Q0.input_focused_black));
            editText0.setHint(Z0.bookmark_hint_add_tag);
            editText0.setBackgroundResource(S0.shape_rectangle_solid_white_stroke_line1_bottom_left_top);
            editText0.setEnabled(true);
            imageButton0.setBackgroundResource(S0.shape_rectangle_solid_bg2_stroke_line1);
            imageButton0.setImageResource(S0.ico_36_plus_b);
            imageButton0.setEnabled(true);
            return;
        }
        this.clearInputEditTag();
        this.clearFocusInEditText();
        editText0.setTextColor(resources0.getColor(Q0.type_5_disable));
        editText0.setHint(Z0.bookmark_toast_full_added);
        editText0.setBackgroundResource(S0.shape_rectangle_solid_bg2_stroke_line1_bottom_left_top);
        editText0.setEnabled(false);
        imageButton0.setBackgroundResource(S0.shape_rectangle_solid_bg2_stroke_line1);
        imageButton0.setImageResource(S0.ico_36_plus_b_dim);
        imageButton0.setEnabled(false);
    }

    public void setOnKeyListener(View.OnKeyListener view$OnKeyListener0) {
        this.a.setOnKeyListener(view$OnKeyListener0);
    }
}

