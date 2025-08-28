package com.kakao.kandinsky.launcher;

import android.content.Context;
import android.content.Intent;
import com.kakao.kandinsky.KandinskyActivity;
import j.b;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\n\u001A\u00020\t2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ!\u0010\u000F\u001A\u00020\u00032\u0006\u0010\r\u001A\u00020\f2\b\u0010\u000E\u001A\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyContract;", "Lj/b;", "Lcom/kakao/kandinsky/launcher/KandinskyInput;", "Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Lcom/kakao/kandinsky/launcher/KandinskyInput;)Landroid/content/Intent;", "", "resultCode", "intent", "parseResult", "(ILandroid/content/Intent;)Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KandinskyContract extends b {
    public static final int $stable;

    public KandinskyContract() {
        super();
    }

    public Intent createIntent(Context context0, KandinskyInput kandinskyInput0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(kandinskyInput0, "input");
        Intent intent0 = new Intent(context0, KandinskyActivity.class);
        kotlinx.serialization.json.b.Default.getSerializersModule();
        intent0.putExtra("INPUT", kotlinx.serialization.json.b.Default.encodeToString(KandinskyInput.Companion.serializer(), kandinskyInput0));
        return intent0;
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((KandinskyInput)object0));
    }

    public KandinskyOutput parseResult(int v, Intent intent0) {
        if(v == -1) {
            try {
                if(intent0 != null) {
                    String s = intent0.getStringExtra("EDITED_ITEMS");
                    if(s != null) {
                        kotlinx.serialization.json.b.Default.getSerializersModule();
                        KandinskyOutput kandinskyOutput0 = (KandinskyOutput)kotlinx.serialization.json.b.Default.decodeFromString(KandinskyOutput.Companion.serializer(), s);
                        return kandinskyOutput0 == null ? new KandinskyOutput(null, 1, null) : kandinskyOutput0;
                    }
                }
                return new KandinskyOutput(null, 1, null);
            }
            catch(Exception unused_ex) {
                return new KandinskyOutput(null, 1, null);
            }
        }
        return new KandinskyOutput(null, 1, null);
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }
}

