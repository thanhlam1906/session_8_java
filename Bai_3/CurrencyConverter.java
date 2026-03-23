package Bai_3;

import java.text.DecimalFormat;

public class CurrencyConverter {
    private static double rate = 0.0;
    public static void setRate(double r){
        if(r <= 0){
            throw new IllegalArgumentException("Tỉ giá phải lớn hơn 0");
        }
        rate = r;
    }
    public static double getRate(){
        return rate;
    }

    public static double toUSD(int vnd){
        if(vnd <= 0 ){
            System.out.print("Số tiền VND không được âm");
        }
        return vnd / rate;
    }
    public static String formatUSD(double usd){
        DecimalFormat df = new DecimalFormat("#,###.00");
        return df.format(usd) + " USD";
    }

    public static void main(String[] args) {
        CurrencyConverter.setRate(25000);
        int vnd = 1000000;
        double usd = CurrencyConverter.toUSD(vnd);
        System.out.print("Kết quả: " + CurrencyConverter.formatUSD(usd));
    }
}
