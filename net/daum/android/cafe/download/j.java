package net.daum.android.cafe.download;

import android.app.IntentService;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class j extends IntentService {
    public static final String LOG_HEADER = "DOWNLOAD_PATH_RENAME";
    public static final int MAX_TRY_COUNT = 3;
    public static final String NEED_DOWNLOAD_PATH_MIGRATION_KEY = "SF_DOWNLOAD_PATH_MIGRATION_KEY";
    public static final String OLD_DOWNLOAD_PATH = "daumcafe/";
    public int b;

    public j() {
        super("PathRenameIntentService");
        this.b = 0;
    }

    public j(String s) {
        super(s);
        this.b = 0;
    }

    public final void a() {
        String s;
        File file0 = new File(V.getLegacyExternalRootDir(), "daumcafe/");
        File file1 = V.getLegacyExternalStorageDir();
        if(file0.exists()) {
            if(file1.exists()) {
                AppStateSender.sendLog("DOWNLOAD_PATH_RENAME", "102/" + this.b);
                DataStoreManager.putSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", 3);
                return;
            }
            File[] arr_file = file0.listFiles();
            boolean z = file0.renameTo(file1);
            ArrayList arrayList0 = new ArrayList();
            if(z && file1.exists()) {
                Class class0 = CafeDownloadManager.class;
                Log.e(class0.getSimpleName(), "Download path migration Start.");
                for(int v = 0; v < arr_file.length; ++v) {
                    File file2 = arr_file[v];
                    File file3 = new File(file2.getAbsolutePath().replace("daumcafe/", "daum_cafe/"));
                    arrayList0.add(file2.getAbsolutePath());
                    arrayList0.add(file3.getAbsolutePath());
                }
                int v1 = arrayList0.size();
                String[] arr_s = (String[])arrayList0.toArray(new String[v1]);
                MediaScannerConnection.scanFile(this.getApplicationContext(), arr_s, null, new i());  // 初始化器: Ljava/lang/Object;-><init>()V
                Log.e(class0.getSimpleName(), "Download path migration succeed.");
                StringBuilder stringBuilder0 = new StringBuilder("200");
                if(5000 < v1) {
                    s = "D";
                }
                else if(1000 < v1) {
                    s = "C";
                }
                else {
                    s = 100 >= v1 ? "A" : "B";
                }
                stringBuilder0.append(s);
                stringBuilder0.append("/");
                stringBuilder0.append(this.b);
                stringBuilder0.append("(");
                stringBuilder0.append(v1);
                stringBuilder0.append(")");
                AppStateSender.sendLog("DOWNLOAD_PATH_RENAME", stringBuilder0.toString());
                DataStoreManager.putSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", 3);
                return;
            }
            AppStateSender.sendLog("DOWNLOAD_PATH_RENAME", "103/" + this.b);
            return;
        }
        AppStateSender.sendLog("DOWNLOAD_PATH_RENAME", "101/" + this.b);
        DataStoreManager.putSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", 3);
    }

    @Override  // android.app.IntentService
    public final void onHandleIntent(Intent intent0) {
        int v = DataStoreManager.getIntSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", 0);
        try {
            this.b = v + 1;
            DataStoreManager.putSync("SF_DOWNLOAD_PATH_MIGRATION_KEY", v + 1);
            this.a();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            AppStateSender.sendLog("DOWNLOAD_PATH_RENAME", "104(" + exception0.getMessage() + ")/" + this.b);
        }
    }
}

