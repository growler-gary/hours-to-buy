package island.singh.hourstobuy;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText price = findViewById(R.id.price);
        TextView result = findViewById(R.id.result);
        Button check = findViewById(R.id.check);

        String last = Store.lastResult(this);
        if (!last.isEmpty()) {
            result.setText(last);
        }

        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double amount = Hours.parse(price.getText().toString());
                if (amount == null || amount < 0) {
                    result.setText("Enter a price");
                    return;
                }
                String label = Hours.label(amount, Hours.hourly());
                result.setText(label);
                Store.saveResult(MainActivity.this, label);
                pushWidget();
            }
        });
    }

    private void pushWidget() {
        AppWidgetManager manager = AppWidgetManager.getInstance(this);
        ComponentName name = new ComponentName(this, HoursWidget.class);
        int[] ids = manager.getAppWidgetIds(name);
        if (ids.length == 0) {
            return;
        }
        Intent update = new Intent(this, HoursWidget.class);
        update.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
        update.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
        sendBroadcast(update);
    }
}
