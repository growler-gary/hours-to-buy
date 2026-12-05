package island.singh.hourstobuy;

import android.content.Context;
import android.content.SharedPreferences;

final class Store {
    static final String NAME = "hourstobuy";
    static final String RATE = "after_tax_hourly";
    static final String LAST = "last_result";

    private Store() {}

    static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    static double rate(Context context) {
        return Double.longBitsToDouble(prefs(context).getLong(RATE, Double.doubleToLongBits(0)));
    }

    static void saveRate(Context context, double hourly) {
        prefs(context).edit().putLong(RATE, Double.doubleToLongBits(hourly)).apply();
    }

    static String lastResult(Context context) {
        return prefs(context).getString(LAST, "");
    }

    static void saveResult(Context context, String label) {
        prefs(context).edit().putString(LAST, label).apply();
    }
}
