package com.vivox.service;

import android.content.Context;
import android.util.Log;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class CABundleHelper {
    public static final String TAG = "vivoxsdk";

    public static Boolean useCABundleFromAssets(Context context) {
        boolean z = false;
        String absolutePath = context.getCacheDir().getAbsolutePath();
        try {
            InputStream open = context.getAssets().open("ca-bundle.crt");
            OutputStream fileOutputStream = new FileOutputStream(absolutePath + "/ca-bundle.crt");
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            open.close();
            fileOutputStream.close();
            if (VxClientProxy.vx_set_cert_data_dir(absolutePath) == 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Throwable e) {
            Log.e(TAG, "caught exception", e);
            return false;
        }
    }
}
