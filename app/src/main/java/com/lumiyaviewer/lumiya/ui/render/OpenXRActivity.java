package com.lumiyaviewer.lumiya.ui.render;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.lumiyaviewer.lumiya.Debug;
import com.lumiyaviewer.lumiya.slproto.users.ChatterID;
import com.lumiyaviewer.lumiya.ui.common.ActivityUtils;
import com.lumiyaviewer.lumiya.xr.OpenXRBridge;

/* JADX INFO: loaded from: classes.dex */
public class OpenXRActivity extends Activity {
    private TextView statusText;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i = (int) (getResources().getDisplayMetrics().density * 24.0f);
        linearLayout.setPadding(i, i, i, i);
        TextView textView = new TextView(this);
        this.statusText = textView;
        textView.setGravity(17);
        this.statusText.setText("Checking for an XR runtime...");
        linearLayout.addView(this.statusText);
        Button button = new Button(this);
        button.setText("Back");
        button.setOnClickListener(new View.OnClickListener() { // from class: com.lumiyaviewer.lumiya.ui.render.OpenXRActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OpenXRActivity.this.finish();
            }
        });
        linearLayout.addView(button);
        setContentView(linearLayout);
        Debug.Printf("XR: OpenXRActivity started, agent %s", ActivityUtils.getActiveAgentID(getIntent()));
        new Thread(new Runnable() { // from class: com.lumiyaviewer.lumiya.ui.render.OpenXRActivity.2
            @Override // java.lang.Runnable
            public void run() {
                OpenXRActivity.this.probeRuntime();
            }
        }, "openxr-probe").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void probeRuntime() {
        String str;
        if (!OpenXRBridge.loadLibraries()) {
            if (OpenXRBridge.isLoaderLoaded()) {
                str = "OpenXR bridge library failed to load; XR is unavailable on this device.";
            } else {
                str = "OpenXR loader library is missing; XR is unavailable on this device.";
            }
            showStatus(str);
            return;
        }
        int iNativeInitLoader = OpenXRBridge.nativeInitLoader(this);
        if (iNativeInitLoader != 0) {
            Debug.Printf("XR: xrInitializeLoaderKHR failed, XrResult %d", Integer.valueOf(iNativeInitLoader));
            showStatus("No XR runtime found on this device (loader init result " + iNativeInitLoader + ").");
            return;
        }
        int iNativeProbeRuntime = OpenXRBridge.nativeProbeRuntime();
        if (iNativeProbeRuntime != 0) {
            Debug.Printf("XR: runtime probe failed, XrResult %d", Integer.valueOf(iNativeProbeRuntime));
            showStatus("No XR runtime answered on this device (probe result " + iNativeProbeRuntime + ").");
        } else {
            String strNativeRuntimeName = OpenXRBridge.nativeRuntimeName();
            Debug.Printf("XR: runtime present: %s", strNativeRuntimeName);
            showStatus("XR runtime found" + (strNativeRuntimeName != null ? ": " + strNativeRuntimeName : "") + ".\nStereo world rendering arrives with the XR session phase; this build carries the OpenXR foundation only.");
        }
    }

    private void showStatus(final String str) {
        runOnUiThread(new Runnable() { // from class: com.lumiyaviewer.lumiya.ui.render.OpenXRActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (OpenXRActivity.this.statusText != null) {
                    OpenXRActivity.this.statusText.setText(str);
                }
            }
        });
    }

    public void startDictation(ChatterID chatterID) {
        Debug.Printf("XR: dictation requested for %s; XR interface not present yet", chatterID);
        Toast.makeText(this, "Speech dictation arrives with the XR interface", 1).show();
    }
}
