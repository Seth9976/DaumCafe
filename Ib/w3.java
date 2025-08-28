package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.emoticon.ui.widget.EmoticonKeyboardLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;

public final class w3 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clRoot;
    public final FrameLayout commentWriterDivider;
    public final EditText commentWriterEditContent;
    public final ImageView commentWriterImageEmoticon;
    public final ImageView commentWriterImagePhoto;
    public final ProgressableView commentWriterSubmit;
    public final TextView commentWriterSubmitText;
    public final TextView commentWriterTextState;
    public final EmoticonKeyboardLayout emoticonLayout;
    public final LinearLayout llInput;

    public w3(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, FrameLayout frameLayout0, EditText editText0, ImageView imageView0, ImageView imageView1, ProgressableView progressableView0, TextView textView0, TextView textView1, EmoticonKeyboardLayout emoticonKeyboardLayout0, LinearLayout linearLayout0) {
        super();
        this.b = constraintLayout0;
        this.clRoot = constraintLayout1;
        this.commentWriterDivider = frameLayout0;
        this.commentWriterEditContent = editText0;
        this.commentWriterImageEmoticon = imageView0;
        this.commentWriterImagePhoto = imageView1;
        this.commentWriterSubmit = progressableView0;
        this.commentWriterSubmitText = textView0;
        this.commentWriterTextState = textView1;
        this.emoticonLayout = emoticonKeyboardLayout0;
        this.llInput = linearLayout0;
    }

    public static w3 bind(View view0) {
        int v = T0.comment_writer_divider;
        View view1 = b.findChildViewById(view0, v);
        if(((FrameLayout)view1) != null) {
            v = T0.comment_writer_edit_content;
            View view2 = b.findChildViewById(view0, v);
            if(((EditText)view2) != null) {
                v = T0.comment_writer_image_emoticon;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.comment_writer_image_photo;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.comment_writer_submit;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ProgressableView)view5) != null) {
                            v = T0.comment_writer_submit_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.comment_writer_text_state;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.emoticon_layout;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((EmoticonKeyboardLayout)view8) != null) {
                                        v = T0.ll_input;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((LinearLayout)view9) != null) {
                                            return new w3(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((FrameLayout)view1), ((EditText)view2), ((ImageView)view3), ((ImageView)view4), ((ProgressableView)view5), ((TextView)view6), ((TextView)view7), ((EmoticonKeyboardLayout)view8), ((LinearLayout)view9));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static w3 inflate(LayoutInflater layoutInflater0) {
        return w3.inflate(layoutInflater0, null, false);
    }

    public static w3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_otable_comment_writer, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return w3.bind(view0);
    }
}

