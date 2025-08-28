package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.legacy.widget.Space;
import com.kakao.emoticon.ui.widget.EmoticonView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class q1 implements a {
    public final RelativeLayout b;
    public final EmoticonView evAttachEmoticon;
    public final FrameLayout flWriterBadge;
    public final Space guidelineEnd;
    public final Space guidelineStart;
    public final Space guidelineTop10dp;
    public final Space guidelineTop14dp;
    public final Space guidelineTop4dp;
    public final RelativeLayout itemCommentAttachContainer;
    public final ImageView ivAttachImage;
    public final ImageView ivAttachImageGif;
    public final ImageView ivAttachMovie;
    public final ImageView ivAttachMoviePlay;
    public final ImageView ivAttachSticker;
    public final ImageView ivMenu;
    public final ImageView ivNew;
    public final ImageView ivProfile;
    public final ImageView ivReply;
    public final LinearLayout llDateAndNewBadge;
    public final TableLayout tlNameWrapper;
    public final TextView tvContent;
    public final TextView tvDate;
    public final TextView tvName;
    public final View vAttachImageBorder;
    public final View vAttachMovieBorder;
    public final Space vContentSpace;
    public final View vHighlight;

    public q1(RelativeLayout relativeLayout0, EmoticonView emoticonView0, FrameLayout frameLayout0, Space space0, Space space1, Space space2, Space space3, Space space4, RelativeLayout relativeLayout1, ImageView imageView0, ImageView imageView1, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, LinearLayout linearLayout0, TableLayout tableLayout0, TextView textView0, TextView textView1, TextView textView2, View view0, View view1, Space space5, View view2) {
        super();
        this.b = relativeLayout0;
        this.evAttachEmoticon = emoticonView0;
        this.flWriterBadge = frameLayout0;
        this.guidelineEnd = space0;
        this.guidelineStart = space1;
        this.guidelineTop10dp = space2;
        this.guidelineTop14dp = space3;
        this.guidelineTop4dp = space4;
        this.itemCommentAttachContainer = relativeLayout1;
        this.ivAttachImage = imageView0;
        this.ivAttachImageGif = imageView1;
        this.ivAttachMovie = imageView2;
        this.ivAttachMoviePlay = imageView3;
        this.ivAttachSticker = imageView4;
        this.ivMenu = imageView5;
        this.ivNew = imageView6;
        this.ivProfile = imageView7;
        this.ivReply = imageView8;
        this.llDateAndNewBadge = linearLayout0;
        this.tlNameWrapper = tableLayout0;
        this.tvContent = textView0;
        this.tvDate = textView1;
        this.tvName = textView2;
        this.vAttachImageBorder = view0;
        this.vAttachMovieBorder = view1;
        this.vContentSpace = space5;
        this.vHighlight = view2;
    }

    public static q1 bind(View view0) {
        int v = T0.ev_attach_emoticon;
        View view1 = b.findChildViewById(view0, v);
        if(((EmoticonView)view1) != null) {
            v = T0.fl_writer_badge;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.guideline_end;
                View view3 = b.findChildViewById(view0, v);
                if(((Space)view3) != null) {
                    v = T0.guideline_start;
                    View view4 = b.findChildViewById(view0, v);
                    if(((Space)view4) != null) {
                        v = T0.guideline_top_10dp;
                        View view5 = b.findChildViewById(view0, v);
                        if(((Space)view5) != null) {
                            v = T0.guideline_top_14dp;
                            View view6 = b.findChildViewById(view0, v);
                            if(((Space)view6) != null) {
                                v = T0.guideline_top_4dp;
                                View view7 = b.findChildViewById(view0, v);
                                if(((Space)view7) != null) {
                                    v = T0.item_comment_attach_container;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((RelativeLayout)view8) != null) {
                                        v = T0.iv_attach_image;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((ImageView)view9) != null) {
                                            v = T0.iv_attach_image_gif;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ImageView)view10) != null) {
                                                v = T0.iv_attach_movie;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((ImageView)view11) != null) {
                                                    v = T0.iv_attach_movie_play;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((ImageView)view12) != null) {
                                                        v = T0.iv_attach_sticker;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((ImageView)view13) != null) {
                                                            v = T0.iv_menu;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((ImageView)view14) != null) {
                                                                v = T0.iv_new;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((ImageView)view15) != null) {
                                                                    v = T0.iv_profile;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((ImageView)view16) != null) {
                                                                        v = T0.iv_reply;
                                                                        View view17 = b.findChildViewById(view0, v);
                                                                        if(((ImageView)view17) != null) {
                                                                            v = T0.ll_date_and_new_badge;
                                                                            View view18 = b.findChildViewById(view0, v);
                                                                            if(((LinearLayout)view18) != null) {
                                                                                v = T0.tl_name_wrapper;
                                                                                View view19 = b.findChildViewById(view0, v);
                                                                                if(((TableLayout)view19) != null) {
                                                                                    v = T0.tv_content;
                                                                                    View view20 = b.findChildViewById(view0, v);
                                                                                    if(((TextView)view20) != null) {
                                                                                        v = T0.tv_date;
                                                                                        View view21 = b.findChildViewById(view0, v);
                                                                                        if(((TextView)view21) != null) {
                                                                                            v = T0.tv_name;
                                                                                            View view22 = b.findChildViewById(view0, v);
                                                                                            if(((TextView)view22) != null) {
                                                                                                v = T0.v_attach_image_border;
                                                                                                View view23 = b.findChildViewById(view0, v);
                                                                                                if(view23 != null) {
                                                                                                    v = T0.v_attach_movie_border;
                                                                                                    View view24 = b.findChildViewById(view0, v);
                                                                                                    if(view24 != null) {
                                                                                                        v = T0.v_content_space;
                                                                                                        View view25 = b.findChildViewById(view0, v);
                                                                                                        if(((Space)view25) != null) {
                                                                                                            v = T0.v_highlight;
                                                                                                            View view26 = b.findChildViewById(view0, v);
                                                                                                            if(view26 != null) {
                                                                                                                return new q1(((RelativeLayout)view0), ((EmoticonView)view1), ((FrameLayout)view2), ((Space)view3), ((Space)view4), ((Space)view5), ((Space)view6), ((Space)view7), ((RelativeLayout)view8), ((ImageView)view9), ((ImageView)view10), ((ImageView)view11), ((ImageView)view12), ((ImageView)view13), ((ImageView)view14), ((ImageView)view15), ((ImageView)view16), ((ImageView)view17), ((LinearLayout)view18), ((TableLayout)view19), ((TextView)view20), ((TextView)view21), ((TextView)view22), view23, view24, ((Space)view25), view26);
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
        return this.getRoot();
    }

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static q1 inflate(LayoutInflater layoutInflater0) {
        return q1.inflate(layoutInflater0, null, false);
    }

    public static q1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_comment, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return q1.bind(view0);
    }
}

