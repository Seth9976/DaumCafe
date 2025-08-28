package V6;

import android.content.Context;
import android.content.Intent;
import com.kakao.emoticon.activity.EmoticonSettingActivity;

public final class j implements Runnable {
    public final Context b;

    public j(Context context0) {
        super();
        this.b = context0;
    }

    @Override
    public final void run() {
        try {
            Intent intent0 = new Intent(this.b, EmoticonSettingActivity.class);
            this.b.startActivity(intent0);
        }
        catch(Exception unused_ex) {
        }
    }
}

