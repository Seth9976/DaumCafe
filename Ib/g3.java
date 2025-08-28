package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.emoticon.ui.widget.EmoticonView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;

public final class g3 implements a {
    public final View b;
    public final EmoticonView commentWriterAttachEmoticon;
    public final ImageView commentWriterAttachImage;
    public final ProgressableView commentWriterAttachImageProgress;
    public final ImageView commentWriterAttachRemove;
    public final LinearLayout llCommentWriterMultiPhotos;
    public final HorizontalScrollView svCommentWriterMultiAttachImage;

    public g3(View view0, EmoticonView emoticonView0, ImageView imageView0, ProgressableView progressableView0, ImageView imageView1, LinearLayout linearLayout0, HorizontalScrollView horizontalScrollView0) {
        super();
        this.b = view0;
        this.commentWriterAttachEmoticon = emoticonView0;
        this.commentWriterAttachImage = imageView0;
        this.commentWriterAttachImageProgress = progressableView0;
        this.commentWriterAttachRemove = imageView1;
        this.llCommentWriterMultiPhotos = linearLayout0;
        this.svCommentWriterMultiAttachImage = horizontalScrollView0;
    }

    public static g3 bind(View view0) {
        int v = T0.comment_writer_attach_emoticon;
        View view1 = b.findChildViewById(view0, v);
        if(((EmoticonView)view1) != null) {
            v = T0.comment_writer_attach_image;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.comment_writer_attach_image_progress;
                View view3 = b.findChildViewById(view0, v);
                if(((ProgressableView)view3) != null) {
                    v = T0.comment_writer_attach_remove;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.ll_comment_writer_multi_photos;
                        View view5 = b.findChildViewById(view0, v);
                        if(((LinearLayout)view5) != null) {
                            v = T0.sv_comment_writer_multi_attach_image;
                            View view6 = b.findChildViewById(view0, v);
                            if(((HorizontalScrollView)view6) != null) {
                                return new g3(view0, ((EmoticonView)view1), ((ImageView)view2), ((ProgressableView)view3), ((ImageView)view4), ((LinearLayout)view5), ((HorizontalScrollView)view6));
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

    public static g3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        if(viewGroup0 == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater0.inflate(V0.view_comment_writer_attach, viewGroup0);
        return g3.bind(viewGroup0);
    }
}

