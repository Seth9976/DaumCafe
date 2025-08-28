package ha;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.model.join.Join;
import net.daum.android.cafe.model.join.JoinQuestion;
import net.daum.android.cafe.widget.ClearableEditText;

public final class k {
    public final JoinActivity a;
    public final View b;
    public final LinearLayout c;
    public final int d;
    public final int e;
    public final Join f;

    public k(JoinActivity joinActivity0, Join join0) {
        super();
        this.a = joinActivity0;
        this.f = join0;
        this.b = joinActivity0.findViewById(T0.fragment_join_form_divider_question);
        this.c = (LinearLayout)joinActivity0.findViewById(T0.fragment_join_form_layout_question);
        this.d = joinActivity0.getResources().getColor(Q0.type_red);
        this.e = joinActivity0.getResources().getColor(Q0.type_1);
        List list0 = join0.getJoinQuestion();
        for(Object object0: list0) {
            JoinQuestion joinQuestion0 = (JoinQuestion)object0;
            int v = V0.item_join_form_question;
            LinearLayout linearLayout0 = (LinearLayout)this.a.getLayoutInflater().inflate(v, null);
            ((TextView)linearLayout0.findViewById(T0.item_join_form_text_question)).setText(joinQuestion0.getQuestion());
            ClearableEditText clearableEditText0 = (ClearableEditText)linearLayout0.findViewById(T0.item_join_form_clear_edit_write_answer);
            EditText editText0 = (EditText)linearLayout0.findViewById(T0.item_join_form_edit_write_answer);
            LinearLayout linearLayout1 = (LinearLayout)linearLayout0.findViewById(T0.item_join_form_layout_select_answer);
            if(joinQuestion0.getExampleAnswer().isEmpty()) {
                clearableEditText0.setVisibility(0);
                editText0.setVisibility(0);
                linearLayout1.setVisibility(8);
                editText0.addTextChangedListener(new i(editText0));
            }
            else {
                clearableEditText0.setVisibility(8);
                editText0.setVisibility(8);
                linearLayout1.setVisibility(0);
                List list1 = joinQuestion0.getExampleAnswer();
                for(int v1 = 0; v1 < list1.size(); ++v1) {
                    int v2 = V0.item_join_form_question_answer_item;
                    LinearLayout linearLayout2 = (LinearLayout)this.a.getLayoutInflater().inflate(v2, null);
                    TextView textView0 = (TextView)linearLayout2.findViewById(T0.fragment_join_form_text_select_answer_item);
                    ImageView imageView0 = (ImageView)linearLayout2.findViewById(T0.fragment_join_form_image_select_answer_item);
                    textView0.setText(((CharSequence)list1.get(v1)));
                    if(v1 == 0) {
                        textView0.setTextColor(this.d);
                        imageView0.setVisibility(0);
                    }
                    else {
                        int v3 = V0.item_join_form_question_answer_item_seperator;
                        linearLayout1.addView(((LinearLayout)this.a.getLayoutInflater().inflate(v3, null)));
                        textView0.setTextColor(this.e);
                        imageView0.setVisibility(8);
                    }
                    linearLayout2.setOnClickListener(new j(this));
                    linearLayout1.addView(linearLayout2);
                }
            }
            this.c.addView(linearLayout0);
        }
        if(list0.size() > 0) {
            this.b.setVisibility(0);
            this.c.setVisibility(0);
            int v4 = V0.item_join_form_question_caution;
            LinearLayout linearLayout3 = (LinearLayout)this.a.getLayoutInflater().inflate(v4, null);
            this.c.addView(linearLayout3);
            return;
        }
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }

    public final void a(int v) {
        if(!this.c(v - 1)) {
            return;
        }
        if(((JoinQuestion)this.f.getJoinQuestion().get(v - 1)).getExampleAnswer().isEmpty()) {
            ((EditText)((LinearLayout)this.c.getChildAt(v - 1)).findViewById(T0.item_join_form_edit_write_answer)).requestFocus();
        }
    }

    public void answer1RequestFocus() {
        this.a(1);
    }

    public void answer2RequestFocus() {
        this.a(2);
    }

    public void answer3RequestFocus() {
        this.a(3);
    }

    public final String b(int v) {
        if(!this.c(v - 1)) {
            return "";
        }
        if(((JoinQuestion)this.f.getJoinQuestion().get(v - 1)).getExampleAnswer().isEmpty()) {
            return ((EditText)((LinearLayout)this.c.getChildAt(v - 1)).findViewById(T0.item_join_form_edit_write_answer)).getEditableText().toString();
        }
        LinearLayout linearLayout0 = (LinearLayout)((LinearLayout)this.c.getChildAt(v - 1)).findViewById(T0.item_join_form_layout_select_answer);
        for(int v1 = 0; v1 < linearLayout0.getChildCount(); ++v1) {
            TextView textView0 = (TextView)((LinearLayout)linearLayout0.getChildAt(v1)).findViewById(T0.fragment_join_form_text_select_answer_item);
            if(textView0 != null) {
                int v2 = textView0.getTextColors().getDefaultColor();
                if(this.d == v2) {
                    return textView0.getText().toString();
                }
            }
        }
        return "";
    }

    public final boolean c(int v) {
        return this.f.getJoinQuestion().size() > v;
    }

    public String getAnswer1() {
        return this.b(1);
    }

    public String getAnswer2() {
        return this.b(2);
    }

    public String getAnswer3() {
        return this.b(3);
    }

    public boolean hasQuestion1() {
        return this.c(0);
    }

    public boolean hasQuestion2() {
        return this.c(1);
    }

    public boolean hasQuestion3() {
        return this.c(2);
    }
}

