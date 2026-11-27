package com.example.nsilva.miapp1.ui;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.ZKUSBManager.ZKUSBManager;
import com.example.nsilva.miapp1.ZKUSBManager.ZKUSBManagerListener;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;
import com.example.nsilva.miapp1.utils.PermissionUtils;
import com.zkteco.android.biometric.FingerprintExceptionListener;
import com.zkteco.android.biometric.core.device.ParameterHelper;
import com.zkteco.android.biometric.core.device.TransportType;
import com.zkteco.android.biometric.core.utils.LogHelper;
import com.zkteco.android.biometric.core.utils.ToolUtils;
import com.zkteco.android.biometric.module.fingerprintreader.FingerprintCaptureListener;
import com.zkteco.android.biometric.module.fingerprintreader.FingerprintSensor;
import com.zkteco.android.biometric.module.fingerprintreader.FingprintFactory;
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService;
import com.zkteco.android.biometric.module.fingerprintreader.exception.FingerprintException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RegistroHuella extends BaseActivity {

    EditText etDni;
    private static final int ZKTECO_VID =   0x1b55;
    private static final int LIVE20R_PID =   0x0120;
    private static final int LIVE10R_PID =   0x0124;
    private static final String TAG = "RegistroHuella";
    private final int REQUEST_PERMISSION_CODE = 9;
    private ZKUSBManager zkusbManager = null;
    private FingerprintSensor fingerprintSensor = null;
    private TextView textView = null;
    private ImageView imageView = null;
    private int usb_vid = ZKTECO_VID;
    private int usb_pid = 0;
    private boolean bStarted = false;
    private int deviceIndex = 0;
    private boolean isReseted = false;
    private int enroll_index = 0;
    private boolean bHuellaObtenida = false;
    private String dPhoto = "";

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_huella);

        etDni = findViewById(R.id.etDni);
        textView = findViewById(R.id.txtResult);
        imageView = findViewById(R.id.imageFP);

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");

        checkStoragePermission();
        zkusbManager = new ZKUSBManager(this.getApplicationContext(), zkusbManagerListener);
        zkusbManager.registerUSBPermissionReceiver();

    }

    private ZKUSBManagerListener zkusbManagerListener = new ZKUSBManagerListener() {
        @Override
        public void onCheckPermission(int result) {
            afterGetUsbPermission();
        }

        @Override
        public void onUSBArrived(UsbDevice device) {
            if (bStarted)
            {
                closeDevice();
                tryGetUSBPermission();
            }
        }

        @Override
        public void onUSBRemoved(UsbDevice device) {
            //LogHelper.d("Usb removido!");
        }
    };

    private void createFingerprintSensor()
    {
        if (null != fingerprintSensor)
        {
            FingprintFactory.destroy(fingerprintSensor);
            fingerprintSensor = null;
        }
        // Define output log level
        LogHelper.setLevel(Log.VERBOSE);
        LogHelper.setNDKLogLevel(Log.ASSERT);
        // Start fingerprint sensor
        Map deviceParams = new HashMap();
        //set vid
        deviceParams.put(ParameterHelper.PARAM_KEY_VID, usb_vid);
        //set pid
        deviceParams.put(ParameterHelper.PARAM_KEY_PID, usb_pid);
        fingerprintSensor = FingprintFactory.createFingerprintSensor(getApplicationContext(), TransportType.USB, deviceParams);
    }

    private void openDevice()
    {
        createFingerprintSensor();
        enroll_index = 0;
        isReseted = false;
        try {
            fingerprintSensor.open( deviceIndex );
            {
                // device parameter
                LogHelper.d("sdk version" + fingerprintSensor.getSDK_Version());
                LogHelper.d("firmware version" + fingerprintSensor.getFirmwareVersion());
                LogHelper.d("serial:" + fingerprintSensor.getStrSerialNumber());
                LogHelper.d("width=" + fingerprintSensor.getImageWidth() + ", height=" + fingerprintSensor.getImageHeight());
            }

            fingerprintSensor.setFingerprintCaptureListener(deviceIndex, fingerprintCaptureListener);
            fingerprintSensor.SetFingerprintExceptionListener(fingerprintExceptionListener);
            fingerprintSensor.startCapture(deviceIndex);
            bStarted = true;
            textView.setText("Conexión exitosa!");
            textView.setTextColor( getResources().getColor( R.color.colorPrimary ) );

        } catch (FingerprintException e) {
            e.printStackTrace();
            // intenta reiniciar el sensor
            try {
                fingerprintSensor.openAndReboot(deviceIndex);
            } catch (FingerprintException ex) {
                ex.printStackTrace();
            }
            textView.setText("La conexión falló!");
            textView.setTextColor(Color.RED );
        }
    }

    private FingerprintCaptureListener fingerprintCaptureListener = new FingerprintCaptureListener() {
        @Override
        public void captureOK(byte[] fpImage) {
            final Bitmap bitmap = ToolUtils.renderCroppedGreyScaleBitmap(fpImage, fingerprintSensor.getImageWidth(), fingerprintSensor.getImageHeight());
            runOnUiThread(() -> imageView.setImageBitmap( bitmap ));
        }

        @Override
        public void captureError(FingerprintException e) {
            // nothing to do
        }

        @Override
        public void extractOK(byte[] fpTemplate) {
            doGetHuella( fpTemplate );
        }

        @Override
        public void extractError(int i) {
            //setResult("extractError");
            // nothing to do
        }
    };

    private FingerprintExceptionListener fingerprintExceptionListener = new FingerprintExceptionListener() {
        @Override
        public void onDeviceException() {
            if (!isReseted) {
                try {
                    fingerprintSensor.openAndReboot(deviceIndex);
                } catch (FingerprintException e) {
                    e.printStackTrace();
                }
                isReseted = true;
            }
        }
    };

    private void closeDevice()
    {
        if (bStarted)
        {
            try {
                fingerprintSensor.stopCapture(deviceIndex);
                fingerprintSensor.close(deviceIndex);
            } catch (FingerprintException e) {
                e.printStackTrace();
            }
            bStarted = false;
        }
    }

    void doGetHuella(byte[] template){
        dPhoto = "";
        enroll_index = 0;
        byte[] bufids = new byte[256];
        int ret = ZKFingerService.identify(template, bufids, 70, 1);
        //dPhoto = Base64.encodeToString( template, 0, ret, Base64.NO_WRAP );
        dPhoto = Base64.encodeToString( template , Base64.DEFAULT );
        enroll_index++;
        setResult("Huella digital obtenida!");
        textView.setTextColor( getResources().getColor( R.color.colorPrimary ) );
        bHuellaObtenida = true;
    }

    private void setResult(String result)
    {
        final String mStrText = result;
        runOnUiThread(() -> textView.setText(mStrText));
    }

    private boolean enumSensor()
    {
        UsbManager usbManager = (UsbManager)this.getSystemService(Context.USB_SERVICE);
        for (UsbDevice device : usbManager.getDeviceList().values()) {
            int device_vid = device.getVendorId();
            int device_pid = device.getProductId();
            if (device_vid == ZKTECO_VID && (device_pid == LIVE20R_PID || device_pid == LIVE10R_PID))
            {
                usb_pid = device_pid;
                return true;
            }
        }
        return false;
    }

    private void tryGetUSBPermission() {
        zkusbManager.initUSBPermission(usb_vid, usb_pid);
    }

    private void afterGetUsbPermission()
    {
        openDevice();
    }

    /**
     * storage permission
     */
    private void checkStoragePermission() {
        String[] permission = new String[]{
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
        };
        ArrayList<String> deniedPermissions = PermissionUtils.checkPermissions(this, permission);
        if (deniedPermissions.isEmpty()) {
            //permission all granted
            Log.i(TAG, "[checkStoragePermission]: all granted");
        } else {
            int size = deniedPermissions.size();
            String[] deniedPermissionArray = deniedPermissions.toArray(new String[size]);
            PermissionUtils.requestPermission(this, deniedPermissionArray, REQUEST_PERMISSION_CODE);
        }
    }

    public void onBnStart(View view)
    {
        if (bStarted)
        {
            textView.setText("Dispositivo ya conectado!");
            textView.setTextColor( getResources().getColor( R.color.colorPrimary ) );
            return;
        }
        if (!enumSensor())
        {
            textView.setText("Dispositivo no encontrado!");
            textView.setTextColor( Color.RED );
            return;
        }
        tryGetUSBPermission();
    }

    public void onBnStop(View view)
    {
        if (!bStarted)
        {
            textView.setText("Dispositivo no conectado!");
            textView.setTextColor( Color.RED );
            return;
        }
        closeDevice();
        textView.setText("Dispositivo cerrado!");
        textView.setTextColor( Color.RED );
    }

    private void cleanDatos()
    {
        try {
            ZKFingerService.clear();
            bHuellaObtenida = false;
            enroll_index = 0;
            etDni.setText( "" );
            imageView.setImageBitmap( null );
            setResult("Escanear la huella digital!");
            textView.setTextColor( getResources().getColor( R.color.colorPrimary ) );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onBnNew(View view)
    {
        new AlertDialog.Builder(this)
                .setTitle("¿Desea limpiar los datos?")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("Si", (dialog, which) -> cleanDatos())
                .setNegativeButton("No", (dialog, which) -> {

                })
                .show();
    }

    public void onBnRegisterHuella(View view)
    {
        if ( bHuellaObtenida ) {
            if( !validateDocumento() ){
                return;
            }
            final AlertDialog.Builder dialog = new AlertDialog.Builder( this );
            dialog.setTitle("Aviso")
                    .setMessage("Desea Registar la Huella del cliente doc: " + etDni.getText().toString() )
                    .setPositiveButton("Aceptar", (paramDialogInterface, paramInt) -> setEnviar() )
                    .setNegativeButton("Cancelar", (paramDialogInterface, paramInt) -> {
                        return;
                    });
            dialog.show();
        } else {
            //textView.setText("Por favor, comience la captura primero");
            showPopupValidate("Por favor, comience la captura primero.");
        }
    }

    public void setEnviar(){
        // pausar
        //closeDevice();
        //
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 131;
        CC.sCodUsu = G.sUser.trim();
        CC.cDoc = etDni.getText().toString();
        CC.nImg = dPhoto;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( RegistroHuella.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    cleanDatos();
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });


    }

    public boolean validateDocumento() {
        if ( etDni.getText().toString().length() == 0 ) {
            showPopupValidate("Debes ingresar el documento." );
            etDni.requestFocus();
            return false;
        }
        else if ( etDni.getText().toString().length() < 8) {
            showPopupValidate("El documento debe tener 8 dígitos." );
            etDni.requestFocus();
            return false;
        }
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
