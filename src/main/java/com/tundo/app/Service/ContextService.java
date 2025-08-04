package com.tundo.app.Service;

import com.tundo.app.Config.ContextConfig;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
public class ContextService {

    private final ContextConfig config;

    public ContextService(ContextConfig config) {
        this.config = config;
    }

    public String getKCBContext() {
        if (!config.isEnabled()) return "";

        StringBuilder builder = new StringBuilder("KCB Product Info:\n\n");
        int perSourceLimit = config.getMaxLength() / config.getSources().size();

        for (String url : config.getSources()) {
            try {
                Document doc = Jsoup.connect(url).get();
                String text = doc.body().text();
                String summary = truncateByParagraph(text, perSourceLimit);

                builder.append("🔗 ").append(url).append("\n")
                        .append(summary).append("\n\n");

            } catch (Exception e) {
                builder.append("⚠️ Failed to fetch from ").append(url).append("\n\n");
            }
        }

        return builder.toString();
    }

    private String truncateByParagraph(String input, int maxChars) {
        String[] parts = input.split("\n");
        StringBuilder result = new StringBuilder();
        int total = 0;
        for (String p : parts) {
            if (total + p.length() > maxChars) break;
            result.append(p).append("\n");
            total += p.length();
        }
        return result.toString();
    }
}



