package com.example.OnlineCourse.helpers;

public class SeoHelper {
    public static String createSeoUrl(String name){


        String seoUrl=name.toLowerCase()
                .replace(" ", "-")
                .replace("ö", "o")
                .replace("ə", "e")
                .replace("ü", "u")
                .replace("ı", "i")
                .replace("ş", "s")
                .replace("ç", "c")
                .replace("ğ", "g")
                .replace("Ö", "o")
                .replace("Ə", "e")
                .replace("Ü", "u")
                .replace("I", "i")
                .replace("Ş", "s")
                .replace("Ç", "c")
                .replace("Ğ", "g")
                .replace("&", "and")
                .replaceAll("[^a-z0-9-]", "");
        return seoUrl;
    }

}
