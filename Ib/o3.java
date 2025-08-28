package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class o3 implements a {
    public final View b;
    public final ImageView ivContentImage;
    public final ImageView ivPlayIcon;
    public final ImageView ivProfileImage;
    public final LinearLayout llBoardInfo;
    public final LinearLayout llIsHidden;
    public final RelativeLayout rlContentImage;
    public final TextView tvBoardName;
    public final TextView tvContent;
    public final TextView tvRegdt;
    public final TextView tvUserName;
    public final RelativeLayout viewMemoContentLayoutContent;
    public final LinearLayout viewMemoContentLayoutProfile;
    public final View viewMemoContentLineBelow;
    public final TextView viewMemoContentSecretLabel;

    public o3(View view0, ImageView imageView0, ImageView imageView1, ImageView imageView2, LinearLayout linearLayout0, LinearLayout linearLayout1, RelativeLayout relativeLayout0, TextView textView0, TextView textView1, TextView textView2, TextView textView3, RelativeLayout relativeLayout1, LinearLayout linearLayout2, View view1, TextView textView4) {
        super();
        this.b = view0;
        this.ivContentImage = imageView0;
        this.ivPlayIcon = imageView1;
        this.ivProfileImage = imageView2;
        this.llBoardInfo = linearLayout0;
        this.llIsHidden = linearLayout1;
        this.rlContentImage = relativeLayout0;
        this.tvBoardName = textView0;
        this.tvContent = textView1;
        this.tvRegdt = textView2;
        this.tvUserName = textView3;
        this.viewMemoContentLayoutContent = relativeLayout1;
        this.viewMemoContentLayoutProfile = linearLayout2;
        this.viewMemoContentLineBelow = view1;
        this.viewMemoContentSecretLabel = textView4;
    }

    public static o3 bind(View view0) {
        int v = T0.iv_content_image;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.iv_play_icon;
            ImageView imageView1 = (ImageView)b.findChildViewById(view0, v);
            if(imageView1 != null) {
                v = T0.iv_profile_image;
                ImageView imageView2 = (ImageView)b.findChildViewById(view0, v);
                if(imageView2 != null) {
                    v = T0.ll_board_info;
                    LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
                    if(linearLayout0 != null) {
                        v = T0.ll_is_hidden;
                        LinearLayout linearLayout1 = (LinearLayout)b.findChildViewById(view0, v);
                        if(linearLayout1 != null) {
                            v = T0.rl_content_image;
                            RelativeLayout relativeLayout0 = (RelativeLayout)b.findChildViewById(view0, v);
                            if(relativeLayout0 != null) {
                                v = T0.tv_board_name;
                                TextView textView0 = (TextView)b.findChildViewById(view0, v);
                                if(textView0 != null) {
                                    v = T0.tv_content;
                                    TextView textView1 = (TextView)b.findChildViewById(view0, v);
                                    if(textView1 != null) {
                                        v = T0.tv_regdt;
                                        TextView textView2 = (TextView)b.findChildViewById(view0, v);
                                        if(textView2 != null) {
                                            v = T0.tv_user_name;
                                            TextView textView3 = (TextView)b.findChildViewById(view0, v);
                                            if(textView3 != null) {
                                                v = T0.view_memo_content_layout_content;
                                                RelativeLayout relativeLayout1 = (RelativeLayout)b.findChildViewById(view0, v);
                                                if(relativeLayout1 != null) {
                                                    v = T0.view_memo_content_layout_profile;
                                                    LinearLayout linearLayout2 = (LinearLayout)b.findChildViewById(view0, v);
                                                    if(linearLayout2 != null) {
                                                        v = T0.view_memo_content_line_below;
                                                        View view1 = b.findChildViewById(view0, v);
                                                        if(view1 != null) {
                                                            v = T0.view_memo_content_secret_label;
                                                            TextView textView4 = (TextView)b.findChildViewById(view0, v);
                                                            if(textView4 != null) {
                                                                return new o3(view0, imageView0, imageView1, imageView2, linearLayout0, linearLayout1, relativeLayout0, textView0, textView1, textView2, textView3, relativeLayout1, linearLayout2, view1, textView4);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.b;
    }

    public static o3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        if(viewGroup0 == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater0.inflate(V0.view_memo_content, viewGroup0);
        return o3.bind(viewGroup0);
    }
}

