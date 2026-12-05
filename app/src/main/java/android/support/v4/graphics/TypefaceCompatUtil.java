package android.support.v4.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TypefaceCompatUtil {
    private static final String CACHE_FILE_PREFIX = ".font";
    private static final String TAG = "TypefaceCompatUtil";

    private TypefaceCompatUtil() {
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
        }
    }

    @RequiresApi(19)
    public static ByteBuffer copyToDirectBuffer(Context context, Resources resources, int i) {
        File tempFile = getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (copyToFile(tempFile, resources, i)) {
                return mmap(tempFile);
            }
            return null;
        } finally {
            tempFile.delete();
        }
    }

    public static boolean copyToFile(File file, Resources resources, int i) {
        InputStream inputStreamOpenRawResource = null;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
            return copyToFile(file, inputStreamOpenRawResource);
        } finally {
            closeQuietly(inputStreamOpenRawResource);
        }
    }

    public static boolean copyToFile(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            closeQuietly(fileOutputStream);
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException e) {
                    e = e;
                    Log.e(TAG, "Error copying resource contents to temp file: " + e.getMessage());
                    closeQuietly(fileOutputStream);
                    return false;
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                closeQuietly(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeQuietly(null);
            throw th;
        }
    }

    public static File getTempFile(Context context) {
        String str = CACHE_FILE_PREFIX + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(context.getCacheDir(), str + i);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException e) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x003b, blocks: (B:3:0x0005, B:30:0x004b, B:32:0x004f, B:35:0x0054, B:19:0x003a, B:52:0x0072, B:54:0x0076, B:57:0x007b), top: B:74:0x0005, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[Catch: Throwable -> 0x0032, all -> 0x0046, TRY_ENTER, TryCatch #4 {all -> 0x0046, blocks: (B:5:0x000d, B:12:0x002e, B:22:0x003d, B:25:0x0042, B:42:0x0060, B:44:0x0063, B:46:0x0067, B:49:0x006c), top: B:69:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0063 A[Catch: Throwable -> 0x0032, all -> 0x0046, TRY_LEAVE, TryCatch #4 {all -> 0x0046, blocks: (B:5:0x000d, B:12:0x002e, B:22:0x003d, B:25:0x0042, B:42:0x0060, B:44:0x0063, B:46:0x0067, B:49:0x006c), top: B:69:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0072 A[Catch: IOException -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x003b, blocks: (B:3:0x0005, B:30:0x004b, B:32:0x004f, B:35:0x0054, B:19:0x003a, B:52:0x0072, B:54:0x0076, B:57:0x007b), top: B:74:0x0005, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @RequiresApi(19)
    public static ByteBuffer mmap(Context context, CancellationSignal cancellationSignal, Uri uri) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", cancellationSignal);
            Throwable th4 = null;
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    Throwable th5 = null;
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                        if (fileInputStream != null) {
                            if (0 == 0) {
                                fileInputStream.close();
                            } else {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                            }
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            if (0 == 0) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } else {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Throwable th7) {
                                    th4.addSuppressed(th7);
                                }
                            }
                        }
                        return map;
                    } catch (Throwable th8) {
                        th = th8;
                        th3 = null;
                        if (fileInputStream == null) {
                            throw th;
                        }
                        if (th3 == null) {
                            fileInputStream.close();
                            throw th;
                        }
                        fileInputStream.close();
                        throw th;
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        th = th9;
                        th2 = th10;
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            throw th2;
                        }
                        if (th == null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th2;
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th2;
                        } catch (Throwable th11) {
                            th.addSuppressed(th11);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th12) {
                th2 = th12;
                th = null;
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    throw th2;
                }
                if (th == null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th2;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                throw th2;
            }
        } catch (IOException e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0033 A[Catch: IOException -> 0x0020, TRY_ENTER, TryCatch #3 {IOException -> 0x0020, blocks: (B:3:0x0001, B:9:0x001c, B:13:0x0022, B:16:0x0027, B:23:0x0033, B:25:0x0036, B:27:0x003a, B:30:0x003f), top: B:36:0x0001, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0036 A[Catch: IOException -> 0x0020, TRY_LEAVE, TryCatch #3 {IOException -> 0x0020, blocks: (B:3:0x0001, B:9:0x001c, B:13:0x0022, B:16:0x0027, B:23:0x0033, B:25:0x0036, B:27:0x003a, B:30:0x003f), top: B:36:0x0001, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @RequiresApi(19)
    private static ByteBuffer mmap(File file) throws Throwable {
        Throwable th;
        Throwable th2;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            Throwable th3 = null;
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                if (fileInputStream != null) {
                    if (0 == 0) {
                        fileInputStream.close();
                    } else {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                }
                return map;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    th = th5;
                    th2 = th6;
                    if (fileInputStream == null) {
                        throw th2;
                    }
                    if (th == null) {
                        fileInputStream.close();
                        throw th2;
                    }
                    fileInputStream.close();
                    throw th2;
                }
            }
        } catch (IOException e) {
            return null;
        }
    }
}
