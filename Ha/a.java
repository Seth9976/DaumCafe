package ha;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Toast;
import java.io.UnsupportedEncodingException;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class a implements View.OnClickListener {
    public final b b;

    public a(b b0) {
        super();
        this.b = b0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        b b0 = this.b;
        String s = b0.b.getNickname();
        String s1 = b0.b.getMail();
        String s2 = b0.b.getImageUrl();
        JoinActivity joinActivity0 = b0.a;
        String s3 = joinActivity0.getJoinQuizAnswer();
        String s4 = b0.c.getAnswer1();
        String s5 = b0.c.getAnswer2();
        String s6 = b0.c.getAnswer3();
        if(z.isEmpty(s.trim())) {
            b0.b.nicknameRequestFocus();
            Toast.makeText(joinActivity0, Z0.JoinFormFragment_no_nickname, 0).show();
            return;
        }
        try {
            if(s.trim().getBytes("KSC5601").length < 4) {
                b0.b.nicknameRequestFocus();
                Toast.makeText(joinActivity0, Z0.JoinFormFragment_short_nickname, 0).show();
                return;
            }
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
        }
        if(b0.b.isExistsUserStipulation() && !b0.b.isCheckedStipulation()) {
            x0.showToast(joinActivity0, Z0.JoinFormFragment_check_agree_provision);
            return;
        }
        if(b0.c.hasQuestion1() && z.isEmpty(s4)) {
            b0.c.answer1RequestFocus();
            Toast.makeText(joinActivity0, Z0.JoinFormFragment_no_first_answer, 0).show();
            return;
        }
        if(b0.c.hasQuestion2() && z.isEmpty(s5)) {
            b0.c.answer2RequestFocus();
            Toast.makeText(joinActivity0, Z0.JoinFormFragment_no_second_answer, 0).show();
            return;
        }
        if(b0.c.hasQuestion3() && z.isEmpty(s6)) {
            b0.c.answer3RequestFocus();
            Toast.makeText(joinActivity0, Z0.JoinFormFragment_no_third_answer, 0).show();
            return;
        }
        b0.a.submitJoinForm(s, s1, s2, s3, s4, s5, s6);
    }
}

