package com.example.nsilva.miapp1.ui.component;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import com.example.nsilva.miapp1.ActionCallback;
import com.example.nsilva.miapp1.R;

import androidx.annotation.Nullable;

public class BaseDialog extends Dialog {
    private String title;
    private String message;
    private String action;
    private ActionCallback callback;
    private boolean cancelableFlag;
    private TextView titleTextView;
    private TextView messageTextView;
    private Button okButton;

    public BaseDialog(@Nullable Context context) {
        super(context);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.layout_base_dialog);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(getWindow().getAttributes());
        lp.width = getContext().getResources().getDisplayMetrics().widthPixels;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.gravity = Gravity.CENTER;

        getWindow().setAttributes(lp);

        getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        okButton = findViewById( R.id.btn_ok );
        titleTextView = findViewById(R.id.tv_title);
        messageTextView = findViewById(R.id.tv_descripcion);

        titleTextView.setText( this.title );
        messageTextView.setText( this.message );
        okButton.setText(this.action);
        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                if (callback != null) {
                    callback.onAction();
                }
            }
        });

        setCancelable(cancelableFlag);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setCallback(ActionCallback callback) {
        this.callback = callback;
    }

    public void setCancelableFlag(boolean cancelableFlag) {
        this.cancelableFlag = cancelableFlag;
    }

    public static class Builder {
        private String title;
        private String message;
        private String action;
        private ActionCallback callback;
        private Context context;
        private boolean cancelable;

        public Builder(Context context) {
            this.context = context;
            cancelable = true;
        }

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        public Builder setAction(String action) {
            this.action = action;
            return this;
        }

        public Builder setCallback(ActionCallback callback) {
            this.callback = callback;
            return this;
        }

        public Builder setCancelable(boolean cancelable) {
            this.cancelable = cancelable;
            return this;
        }

        public BaseDialog build() {
            BaseDialog baseDialog = new BaseDialog(context);
            baseDialog.setTitle(title);
            baseDialog.setMessage(message);
            baseDialog.setAction(action);
            baseDialog.setCallback(callback);
            baseDialog.setCancelableFlag(cancelable);
            return baseDialog;
        }
    }
}
