package J6;

import com.kakao.emoticon.KakaoEmoticon;
import java.io.File;
import java.util.HashMap;

public final class g implements a {
    public static final HashMap a;

    static {
        g.a = new HashMap();
    }

    public g() {
        super();
    }

    @Override  // J6.a
    public c build(String s) {
        String s1 = new i().getSafeKey(new f(s));
        File file0 = KakaoEmoticon.getApplication().getApplicationContext().getExternalCacheDir();
        if(file0 == null) {
            return null;
        }
        if(com.kakao.emoticon.controller.c.getInstance().isNeedResetCacheDir()) {
            File file1 = new File(file0.getAbsolutePath() + "/KakaoEmoticon");
            if(!file1.exists()) {
                com.kakao.emoticon.controller.c.getInstance().setNeedResetCacheDir(false);
            }
            else if(file1.delete()) {
                com.kakao.emoticon.controller.c.getInstance().setNeedResetCacheDir(false);
            }
        }
        File file2 = new File(file0.getAbsolutePath() + "/KakaoDI", s1);
        if(!file2.mkdirs() && (!file2.exists() || !file2.isDirectory())) {
            return null;
        }
        HashMap hashMap0 = g.a;
        if(((c)hashMap0.get(s1)) == null) {
            hashMap0.put(s1, new e(file2, 0xA00000));
        }
        return (c)hashMap0.get(s1);
    }
}

