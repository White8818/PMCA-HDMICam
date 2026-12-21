package com.github.dired.pmcahdmicam;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.widget.TextView;
import com.sony.wifi.direct.DirectConfiguration;
import com.sony.wifi.direct.DirectManager;

import java.io.IOException;
import java.util.List;

public class WifiDirectActivity extends BaseActivity {
    public static final String MY_IP_ADDRESS = "192.168.122.1";

    private TextView textView;
    private WifiManager wifiManager;
    private DirectManager wifiDirectManager;
    private BroadcastReceiver wifiStateReceiver;
    private BroadcastReceiver wifiDirectStateReceiver;
    private BroadcastReceiver groupCreateSuccessReceiver;
    private BroadcastReceiver groupCreateFailureReceiver;
    private BroadcastReceiver stationConnectedReceiver;
    private BroadcastReceiver stationDisconnectedReceiver;
    private HttpServer httpServer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.log);

        textView = (TextView) findViewById(R.id.logView);

        wifiManager = (WifiManager) getSystemService(WIFI_SERVICE);
        wifiDirectManager = (DirectManager) getSystemService(DirectManager.WIFI_DIRECT_SERVICE);

        wifiStateReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                wifiStateChanged(intent.getIntExtra(WifiManager.EXTRA_WIFI_STATE, WifiManager.WIFI_STATE_UNKNOWN));
            }
        };

        wifiDirectStateReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                wifiDirectStateChanged(intent.getIntExtra(DirectManager.EXTRA_DIRECT_STATE, DirectManager.DIRECT_STATE_UNKNOWN));
            }
        };

        groupCreateSuccessReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                groupCreated((DirectConfiguration) intent.getParcelableExtra(DirectManager.EXTRA_DIRECT_CONFIG));
            }
        };

        groupCreateFailureReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                groupCreateFailed();
            }
        };

        stationConnectedReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                stationConnected(intent.getStringExtra(DirectManager.EXTRA_STA_ADDR));
            }
        };

        stationDisconnectedReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                stationDisconnected(intent.getStringExtra(DirectManager.EXTRA_STA_ADDR));
            }
        };

        httpServer = new HttpServer();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(wifiStateReceiver, new IntentFilter(WifiManager.WIFI_STATE_CHANGED_ACTION));
        registerReceiver(wifiDirectStateReceiver, new IntentFilter(DirectManager.DIRECT_STATE_CHANGED_ACTION));
        registerReceiver(groupCreateSuccessReceiver, new IntentFilter(DirectManager.GROUP_CREATE_SUCCESS_ACTION));
        registerReceiver(groupCreateFailureReceiver, new IntentFilter(DirectManager.GROUP_CREATE_FAILURE_ACTION));
        registerReceiver(stationConnectedReceiver, new IntentFilter(DirectManager.STA_CONNECTED_ACTION));
        registerReceiver(stationDisconnectedReceiver, new IntentFilter(DirectManager.STA_DISCONNECTED_ACTION));
        wifiManager.setWifiEnabled(true);
        wifiDirectManager.setDirectEnabled(true);
        try {
            httpServer.start();
        } catch (IOException e) {}
        setAutoPowerOffMode(false);
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(wifiStateReceiver);
        unregisterReceiver(wifiDirectStateReceiver);
        unregisterReceiver(groupCreateSuccessReceiver);
        unregisterReceiver(groupCreateFailureReceiver);
        unregisterReceiver(stationConnectedReceiver);
        unregisterReceiver(stationDisconnectedReceiver);
        wifiDirectManager.setDirectEnabled(false);
        wifiManager.setWifiEnabled(false);
        httpServer.stop();
        setAutoPowerOffMode(true);
    }

    protected void wifiStateChanged(int state) {
        switch (state) {
            case WifiManager.WIFI_STATE_ENABLING:
                log("正在启用 Wi-Fi");
                break;
            case WifiManager.WIFI_STATE_ENABLED:
                log("Wi-Fi 已启用");
                break;
        }
    }

    protected void wifiDirectStateChanged(int state) {
        switch (state) {
            case DirectManager.DIRECT_STATE_ENABLING:
                log("正在启用 Wi-Fi 直连");
                break;
            case DirectManager.DIRECT_STATE_ENABLED:
                wifiDirectEnabled();
                break;
        }
    }

    protected void wifiDirectEnabled() {
        log("Wi-Fi 直连已启用");
        List<DirectConfiguration> configurations = wifiDirectManager.getConfigurations();
        if (configurations.isEmpty()) {
            log("错误：未找到配置");
        } else {
            log("正在创建群组");
            wifiDirectManager.startGo(configurations.get(configurations.size() - 1).getNetworkId());
        }
    }

    protected void groupCreated(DirectConfiguration configuration) {
        log("群组已创建");
        log("SSID：" + configuration.getSsid());
        log("密码：" + configuration.getPreSharedKey());
        log("服务器地址：http://" + MY_IP_ADDRESS + ":" + HttpServer.PORT + "/");
    }

    protected void groupCreateFailed() {
        log("创建群组失败");
    }

    protected void stationConnected(String address) {
        log("客户端已连接：" + address);
    }

    protected void stationDisconnected(String address) {
        log("客户端已断开：" + address);
    }

    protected void log(String msg) {
        textView.append(msg + "\n");
    }
}
