package net.daum.android.cafe.widget.commentwriter;

import Ab.f;
import Ab.r;
import Bd.g;
import Bd.h;
import Bd.i;
import Bd.j;
import Bd.l;
import Bd.m;
import Dd.b;
import Dd.c;
import Fd.d;
import Fd.e;
import U6.p;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.ui.widget.EmoticonKeyboardLayout;
import java.util.HashMap;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.CafeImage;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import p7.s;
import v7.N;

public class CommentWriterView extends FrameLayout implements e {
    public Context b;
    public View c;
    public TextView d;
    public ImageView e;
    public ImageView f;
    public EditText g;
    public ImageView h;
    public TextView i;
    public ProgressableView j;
    public c k;
    public b l;
    public boolean m;
    public Board n;
    public d o;
    public EmoticonKeyboardLayout p;
    public p q;
    public InputMethodManager r;
    public boolean s;
    public String t;
    public CommentInputData u;
    public final h v;
    public final i w;
    public final j x;
    public static final int y;

    public CommentWriterView(Context context0) {
        super(context0);
        this.s = false;
        this.t = "";
        this.v = new h(this);
        this.w = new i(this);
        this.x = new j(this);
        this.b(context0);
    }

    public CommentWriterView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.s = false;
        this.t = "";
        this.v = new h(this);
        this.w = new i(this);
        this.x = new j(this);
        this.b(context0);
    }

    public static void a(CommentWriterView commentWriterView0) {
        if(commentWriterView0.b != null && !((Activity)commentWriterView0.b).isFinishing()) {
            commentWriterView0.g.requestFocus();
            commentWriterView0.getInputManager().showSoftInput(commentWriterView0.g, 1);
        }
    }

    public final void b(Context context0) {
        this.b = context0 instanceof s ? ((s)context0).getBaseContext() : context0;
        LayoutInflater.from(context0).inflate(V0.view_comment_writer, this);
        this.setDuplicateParentStateEnabled(false);
        this.setBackgroundResource(S0.selector_white_selected_bgmyitem);
        p p0 = new p(k.scanForActivity(context0), new Bd.k(this));
        this.q = p0;
        p0.setLoginClickListener(new g(this, 0));
        this.q.setOnEmoticonListener(new l(this));
        this.c = this.findViewById(T0.comment_writer_divider);
        this.d = (TextView)this.findViewById(T0.comment_writer_text_state);
        this.e = (ImageView)this.findViewById(T0.comment_writer_image_secret);
        this.f = (ImageView)this.findViewById(T0.comment_writer_image_photo);
        this.g = (EditText)this.findViewById(T0.comment_writer_edit_content);
        this.h = (ImageView)this.findViewById(T0.comment_writer_image_emoticon);
        this.i = (TextView)this.findViewById(T0.comment_writer_submit_text);
        this.j = (ProgressableView)this.findViewById(T0.comment_writer_submit);
        this.d.setOnClickListener(this.v);
        this.e.setOnClickListener(this.v);
        this.f.setOnClickListener(this.v);
        this.g.setOnClickListener(this.v);
        this.h.setOnClickListener(this.v);
        this.i.setOnClickListener(this.v);
        this.g.setOnFocusChangeListener(this.x);
        this.g.addTextChangedListener(this.w);
        net.daum.android.cafe.extension.s.applyHintTextSize(this.g, "", Z0.CommentWriter_edit_hint, 14.0f);
    }

    public final void c() {
        if(this.m && this.o != null) {
            this.d(false);
            this.e.setSelected(false);
            this.g.getText().clear();
            this.o.clear();
        }
    }

    @Override  // Fd.e
    public void cancelAttachImage() {
        d d0 = this.o;
        if(d0 == null) {
            return;
        }
        d0.showIfHasAttach();
        this.showKeyboard(false);
        this.f();
    }

    @Override  // Fd.e
    public void clear() {
        this.display(false);
    }

    public final void d(boolean z) {
        this.i.setEnabled(z);
        this.i.setTypeface((z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT));
    }

    @Override  // Fd.e
    public void destroy() {
        this.clear();
        if(this.m) {
            p p0 = this.q;
            if(p0 != null) {
                p0.onDestroy();
            }
        }
    }

    @Override  // Fd.e
    public void display(boolean z) {
        this.setVisibility((z ? 0 : 8));
        b b0 = this.l;
        if(b0 != null) {
            if(z) {
                b0.onShow();
            }
            else {
                b0.onHide();
            }
        }
        if(!z) {
            this.fold();
            this.t = "";
            this.s = false;
            this.c();
        }
    }

    public final void e() {
        boolean z = this.e.isSelected();
        this.setBackgroundResource((z ? Q0.bg_my_item : Q0.bg_1_white));
        this.c.setBackgroundResource((z ? S0.shape_rectangle_solid_bgmyitem_stroke_line3_width_1dp_bottom : S0.shape_rectangle_solid_white_stroke_line3_bottom));
        this.d.setTextColor(u0.h.getColorStateList(this.b, (z ? Q0.type_red : Q0.type_1)));
        this.d.setBackgroundResource((z ? S0.comment_writer_state_bar_secret_bg : S0.comment_writer_state_bar_bg));
        this.g();
        this.f();
    }

    @Override  // Fd.e
    public void emoticonAttachLog(String s) {
        if(Pb.d.isEmoticonUrl(s)) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("id", this.u.getGrpId());
            KakaoEmoticon.pushLog(Pb.d.urlToParam(s), hashMap0);
        }
    }

    public final void f() {
        if(this.u == null) {
            return;
        }
        boolean z = z.isNotEmpty(this.t);
        this.d.setClickable(z || this.u.isEdit());
        if(z) {
            this.d.setText("@" + Html.fromHtml(this.t).toString());
            return;
        }
        boolean z1 = this.e.isSelected();
        int v = z1 ? Z0.CommentWriter_state_secret_default : Z0.CommentWriter_state_default;
        if(this.u.isEdit()) {
            v = Z0.CommentWriter_state_editing;
        }
        else if(this.s) {
            v = z1 ? Z0.CommentWriter_state_secret_writing : Z0.CommentWriter_state_writing;
        }
        this.d.setText(v);
    }

    @Override  // Fd.e
    public void fold() {
        this.hideKeyboard();
        EmoticonKeyboardLayout emoticonKeyboardLayout0 = this.p;
        if(emoticonKeyboardLayout0 != null) {
            emoticonKeyboardLayout0.setVisibility(8);
            this.h.setImageResource(S0.ico_56_emoticon_off);
        }
    }

    public final void g() {
        boolean z = z.isNotEmpty(this.g.getText().toString()) || this.o.hasAttach();
        this.d(z);
        this.s = z;
    }

    private InputMethodManager getInputManager() {
        if(this.r == null) {
            this.r = (InputMethodManager)this.b.getSystemService("input_method");
        }
        return this.r;
    }

    public final void h() {
        if(this.o == null) {
            return;
        }
        net.daum.android.cafe.extension.z.hideIfShowing(this.q);
        this.o.showIfHasAttach();
    }

    @Override  // Fd.e
    public void hideKeyboard() {
        this.getInputManager().hideSoftInputFromWindow(this.g.getWindowToken(), 0);
    }

    @Override  // Fd.e
    public boolean isContentNotEmpty() {
        return z.isNotEmpty(this.g.getText());
    }

    @Override  // Fd.e
    public boolean isSameReplyTargetComment(CommentInputData commentInputData0) {
        return this.u != null && commentInputData0 != null && this.u.getSeq() == commentInputData0.getSeq();
    }

    @Override  // Fd.e
    public boolean isShowing() {
        return this.getVisibility() == 0;
    }

    @Override  // Fd.e
    public void openBrowser(String s) {
        new net.daum.android.cafe.activity.webbrowser.i(this.b).type(WebBrowserType.Default).url(s).start();
    }

    @Override  // Fd.e
    public void removeTempFiles(String s) {
        if(z.isNotEmpty(s) && !Pb.d.isEmoticonUrl(s)) {
            N.fromCallable(new r(this, 1)).subscribeOn(G7.j.io()).subscribe(new Bd.d(0), new Bd.d(1));
        }
    }

    @Override  // Fd.e
    public void setActionListener(c c0) {
        this.k = c0;
    }

    @Override  // Fd.e
    public void setAttachImage(String s) {
        this.o.setAttachImage(new CafeImage(s));
        this.showKeyboard(false);
        this.g();
        this.f();
    }

    @Override  // Fd.e
    public void setBoard(Board board0) {
        this.n = board0;
    }

    @Override  // Fd.e
    public void setCommentWriteViewStateListener(b b0) {
        this.l = b0;
    }

    @Override  // Fd.e
    public void setDefaultState(CommentInputData commentInputData0, boolean z) {
        this.u = commentInputData0;
        if(!this.m) {
            EmoticonKeyboardLayout emoticonKeyboardLayout0 = (EmoticonKeyboardLayout)this.findViewById(T0.comment_writer_emoticon_layout);
            this.p = emoticonKeyboardLayout0;
            this.q.inflateEmoticonLayout(emoticonKeyboardLayout0);
            ViewGroup viewGroup0 = (ViewGroup)this.getParent();
            h h0 = this.v;
            if(!(viewGroup0 instanceof RelativeLayout)) {
                if(viewGroup0 instanceof ConstraintLayout && (this.o == null || !((ConstraintLayout)viewGroup0).equals(this.o.getParent()))) {
                    d d0 = new d(this.b);
                    this.o = d0;
                    d0.setId(T0.attached_layout);
                    ((ConstraintLayout)viewGroup0).addView(this.o);
                    androidx.constraintlayout.widget.r r0 = new androidx.constraintlayout.widget.r();
                    r0.clone(((ConstraintLayout)viewGroup0));
                    r0.connect(this.o.getId(), 6, 0, 6);
                    r0.connect(this.o.getId(), 7, 0, 7);
                    r0.connect(this.o.getId(), 4, this.getId(), 3);
                    r0.applyTo(((ConstraintLayout)viewGroup0));
                    this.o.setChildClickListener(h0);
                }
            }
            else if(this.o == null || !((RelativeLayout)viewGroup0).equals(this.o.getParent())) {
                this.o = new d(this.b);
                RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, -2);
                relativeLayout$LayoutParams0.addRule(2, this.getId());
                this.o.setLayoutParams(relativeLayout$LayoutParams0);
                this.o.setChildClickListener(h0);
                ((RelativeLayout)viewGroup0).addView(this.o);
            }
            this.m = true;
        }
        if(z) {
            this.t = "";
            this.s = false;
            this.c();
        }
        switch(m.a[this.u.getCommentType().ordinal()]) {
            case 1: {
                Spanned spanned0 = Html.fromHtml(this.u.getContent().replace("&num", "&amp;num"));
                if(z.isNotEmpty(spanned0)) {
                    URLSpan[] arr_uRLSpan = (URLSpan[])spanned0.getSpans(0, spanned0.length(), URLSpan.class);
                    if(arr_uRLSpan.length > 0) {
                        SpannableString spannableString0 = new SpannableString(spanned0);
                        for(int v = 0; v < arr_uRLSpan.length; ++v) {
                            spannableString0.removeSpan(arr_uRLSpan[v]);
                        }
                        spanned0 = spannableString0;
                    }
                }
                this.g.setText(spanned0);
                Editable editable0 = this.g.getText();
                if(editable0 != null) {
                    this.g.setSelection(editable0.length());
                }
                if(!this.u.isOnlyMovieAttachedComment()) {
                    String s = this.u.getAttachUrl();
                    d d1 = this.o;
                    Emoticon commentAttachment$Emoticon0 = Pb.d.isEmoticonUrl(s) ? new Emoticon(s) : new CafeImage(s);
                    d1.setAttachment(commentAttachment$Emoticon0);
                }
                this.s = true;
                break;
            }
            case 2: {
                this.t = this.u.getMentionName();
            }
        }
        this.e.setSelected(this.u.isSecretComment());
        this.e();
        this.showKeyboard(!commentInputData0.isEdit());
    }

    @Override  // Fd.e
    public void setSubmitProgress(boolean z) {
        this.j.setProgressing(z);
    }

    @Override  // Fd.e
    public void showAlertMessage(int v) {
        new xd.m(this.b).setTitle(v).setPositiveButton(Z0.ok, new f(5)).show();
    }

    @Override  // Fd.e
    public void showKeyboard(boolean z) {
        this.postDelayed(new Ab.k(this, 1), (z ? 0L : 100L));
    }

    @Override  // Fd.e
    public void showToast(int v) {
        this.post(new Bd.f(this, v, 0));
    }

    @Override  // Fd.e
    public void showToast(String s) {
        this.post(new Bd.e(0, this, s));
    }
}

