package com.example.fscannerz;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ManScan extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // TODO: This method is called when the BroadcastReceiver is receiving
        // an Intent broadcast.
        String ScanResult = intent.getStringExtra("data");//Read the scan result from the Intent

        //---------------------------------------------
        //Modify the scan result as needed.
        //---------------------------------------------

        //Return the Modified scan result string
        Bundle bundle = new Bundle();
        String final_result = ScanResult;

        // Yeni koşul: Eğer 38 karakterli ise 21 karakterinden sonraki 9 haneyi al
        if (ScanResult.length() == 38) {
            final_result = ScanResult.substring(18, 27);
        }
        // Koşul 1: (21) formatında veri varsa (pipe ile ayrılmış yapı)
        else if (ScanResult.contains("(21)")) {
            Pattern pattern = Pattern.compile("\\(21\\)([^|]+)");
            Matcher matcher = pattern.matcher(ScanResult);
            if (matcher.find()) {
                final_result = matcher.group(1); // (21) içindeki değeri al
            }
            // Eşleşme yoksa veriyi olduğu gibi döndür
        }

        // Koşul 3: 701328085140,0050,0 formatı
        else if (ScanResult.matches("^\\d{9}\\d+,\\d+,\\d+$")) {
            final_result = ScanResult.substring(0, 9); // İlk 9 karakteri al
        }
        
        //koşul 4:  /'yi - ile değiştir
        else if (ScanResult.length() < 13 && ScanResult.contains("/")) {
            final_result = ScanResult.replace("/", "-");
        }

        // Hiçbir koşula uymazsa olduğu gibi döndür
        else {
            final_result = ScanResult;
        }

        // Her tarama sonucuna otomatik TAB ekle (metin kutularında ilerleme için)
        final_result = final_result + "\t";

        //return edited data
        bundle.putString("data", final_result);

        setResultExtras(bundle);
    }
}