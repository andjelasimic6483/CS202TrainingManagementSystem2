package com.example.cs202trainingmanagementsystem2.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for fetching fitness tips from the internet using Jsoup.
 */
public class FitnessTipsService {

    private static final String URL = "https://www.medicalnewstoday.com/articles/fitness-tips";

    /**
     * Fetches a list of fitness tips from the web.
     * @return list of fitness tip strings
     */
    public static List<String> fetchFitnessTips() {
        List<String> tips = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(URL)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(8000)
                    .get();

            Elements headings = doc.select("h2, h3, li");
            for (Element el : headings) {
                String text = el.text().trim();
                if (!text.isEmpty() && text.length() > 15 && text.length() < 200) {
                    tips.add("💪 " + text);
                }
                if (tips.size() >= 10) break;
            }
        } catch (IOException e) {
            System.err.println("Jsoup error: " + e.getMessage());
        }

        if (tips.isEmpty()) {
            tips.add("💪 Aim for at least 150 minutes of moderate exercise per week.");
            tips.add("💪 Strength training 2-3 times per week builds lean muscle.");
            tips.add("💪 Rest days are essential for muscle recovery.");
            tips.add("💪 Drink at least 8 glasses of water daily.");
            tips.add("💪 Prioritize protein intake after workouts.");
            tips.add("💪 Sleep 7-9 hours for optimal performance.");
            tips.add("💪 Warm up before and cool down after every session.");
            tips.add("💪 Track your workouts to measure progress.");
            tips.add("💪 Consistency beats intensity in the long run.");
            tips.add("💪 Mix cardio and strength for best results.");
        }
        return tips;
    }
}