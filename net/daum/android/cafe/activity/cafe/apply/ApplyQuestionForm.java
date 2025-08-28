package net.daum.android.cafe.activity.cafe.apply;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import g9.L;
import g9.M;
import g9.O;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.apply.event.d;
import net.daum.android.cafe.activity.cafe.apply.event.e;
import net.daum.android.cafe.model.apply.ApplyQuestion.QuestionType;
import net.daum.android.cafe.model.apply.ApplyQuestion;
import net.daum.android.cafe.util.z0;

public class ApplyQuestionForm extends LinearLayout {
    public final LinearLayout b;
    public boolean c;
    public ArrayList d;
    public ArrayList e;
    public e f;
    public d g;

    public ApplyQuestionForm(Context context0) {
        super(context0);
        this.g = null;
    }

    public ApplyQuestionForm(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.g = null;
        LayoutInflater.from(context0).inflate(V0.view_apply_question_form, this);
        this.b = (LinearLayout)this.findViewById(T0.view_apply_question_form_layout);
    }

    public ArrayList getAnswerData() {
        int v = this.e.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((ApplyQuestion)this.d.get(v1)).setAnswer(((M)this.e.get(v1)).getAnswer());
        }
        return this.d;
    }

    public boolean isModified() {
        if(this.e != null && !this.e.isEmpty()) {
            int v = this.e.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(!((M)this.e.get(v1)).getAnswer().equals(((ApplyQuestion)this.d.get(v1)).getAnswer())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isValidate() {
        for(Object object0: this.e) {
            if(!((M)object0).isValidate()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public void onPickImage(String s, int v) {
        for(int v1 = 0; v1 < this.b.getChildCount(); ++v1) {
            View view0 = this.b.getChildAt(v1);
            if(view0 instanceof L && ((L)view0).getQuestionId() == v) {
                ((L)view0).onPickImage(s);
            }
        }
    }

    public void setGalleryPhotoEventListener(d d0) {
        this.g = d0;
    }

    public void setPickPhotoEventListener(e e0) {
        this.f = e0;
    }

    public void setQuestionData(ArrayList arrayList0, boolean z) {
        this.d = arrayList0;
        this.c = z;
        this.b.removeAllViews();
        this.e = new ArrayList();
        int v = this.d.size();
        int v1 = 0;
        while(v1 < v) {
            ApplyQuestion applyQuestion0 = (ApplyQuestion)this.d.get(v1);
            QuestionType applyQuestion$QuestionType0 = QuestionType.text;
            O o0 = applyQuestion0.getType() == applyQuestion$QuestionType0 ? new O(this.getContext()) : new L(this.getContext(), this.f, this.g);
            o0.setQuestion(applyQuestion0, this.c);
            int v2 = z0.dp2px((applyQuestion0.getType() == applyQuestion$QuestionType0 ? 15 : 33));
            if(!this.c) {
                v2 = z0.dp2px(25);
            }
            ++v1;
            if(v1 == v) {
                v2 = 0;
            }
            o0.getView().setPadding(0, 0, 0, v2);
            View view0 = o0.getView();
            this.b.addView(view0);
            this.e.add(o0);
        }
    }
}

